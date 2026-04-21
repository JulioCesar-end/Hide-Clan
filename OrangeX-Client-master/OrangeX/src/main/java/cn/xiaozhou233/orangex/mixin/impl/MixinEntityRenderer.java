package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventRender3D;
import cn.xiaozhou233.orangex.manager.TargetManager;
import cn.xiaozhou233.orangex.module.impl.player.Target;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Local;
import cn.yapeteam.ymixin.annotations.Mixin;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

import java.util.List;

@Mixin(EntityRenderer.class)
public class MixinEntityRenderer {

    @Inject(
            method = "renderWorldPass", desc = "(IFJ)V",
            target = @cn.yapeteam.ymixin.annotations.Target(
                    value = "INVOKESTATIC",
                    target = "net/minecraft/client/renderer/GlStateManager.disableFog()V",
                    shift = cn.yapeteam.ymixin.annotations.Target.Shift.AFTER
            )
    )
    private void render(@Local(source = "partialTicks", index = 2) float partialTicks) {
        OrangeX.getInstance().getEventBus().post(new EventRender3D(partialTicks));
    }

    @Inject(
            method = "getMouseOver",
            desc = "(F)V",
            target = @cn.yapeteam.ymixin.annotations.Target(value = "RETURN")
    )
    private void onGetMouseOver() {
        Minecraft mc = Minecraft.getMinecraft();
        
        if (mc == null || mc.theWorld == null || mc.playerController == null) {
            return;
        }
        
        TargetManager targetManager = OrangeX.getInstance().getTargetManager();
        ClanHider clanHider = (ClanHider) OrangeX.getInstance().getModuleManager().getModule("ClanHider");
        Target targetModule = (Target) OrangeX.getInstance().getModuleManager().getModule("Target");
        
        // ClanHider/Target: Refaz o raycast ignorando jogadores escondidos
        boolean shouldFilter = (clanHider != null && clanHider.isEnabled() && clanHider.shouldIgnoreAttack()) ||
                              (targetModule != null && targetModule.isEnabled() && targetModule.shouldIgnoreAttack());
        
        if (shouldFilter) {
            Entity renderViewEntity = mc.getRenderViewEntity();
            if (renderViewEntity != null) {
                double range = mc.playerController.extendedReach() ? 6.0 : 3.0;
                Vec3 eyePos = renderViewEntity.getPositionEyes(1.0f);
                Vec3 lookVec = renderViewEntity.getLook(1.0f);
                Vec3 reachVec = eyePos.addVector(lookVec.xCoord * range, lookVec.yCoord * range, lookVec.zCoord * range);
                
                List entityList = mc.theWorld.getEntitiesWithinAABBExcludingEntity(
                    renderViewEntity,
                    renderViewEntity.getEntityBoundingBox()
                        .addCoord(lookVec.xCoord * range, lookVec.yCoord * range, lookVec.zCoord * range)
                        .expand(1.0, 1.0, 1.0)
                );
                
                Entity targetEntity = null;
                double closestDistance = range;
                
                for (Object obj : entityList) {
                    Entity entity = (Entity) obj;
                    
                    // PULA jogadores escondidos - permite atravessar
                    if (entity instanceof EntityPlayer) {
                        boolean isHidden = false;
                        
                        if (clanHider != null && clanHider.isEnabled() && 
                            clanHider.shouldIgnoreAttack() && clanHider.isHidden(entity.getName())) {
                            isHidden = true;
                        }
                        
                        if (targetModule != null && targetModule.isEnabled() && 
                            targetModule.shouldIgnoreAttack() && targetModule.isHidden(entity.getName())) {
                            isHidden = true;
                        }
                        
                        if (isHidden) {
                            continue; // PULA - permite atravessar
                        }
                    }
                    
                    if (!(entity instanceof EntityLivingBase)) {
                        continue;
                    }
                    
                    float collisionSize = entity.getCollisionBorderSize();
                    AxisAlignedBB axisalignedbb = entity.getEntityBoundingBox()
                        .expand((double) collisionSize, (double) collisionSize, (double) collisionSize);
                    MovingObjectPosition movingobjectposition = axisalignedbb.calculateIntercept(eyePos, reachVec);
                    
                    if (axisalignedbb.isVecInside(eyePos)) {
                        if (0.0 < closestDistance || closestDistance == 0.0) {
                            targetEntity = entity;
                            closestDistance = 0.0;
                        }
                        continue;
                    }
                    
                    if (movingobjectposition != null) {
                        double distance = eyePos.distanceTo(movingobjectposition.hitVec);
                        if (distance < closestDistance || closestDistance == 0.0) {
                            targetEntity = entity;
                            closestDistance = distance;
                        }
                    }
                }
                
                // SOBRESCREVE o resultado do Minecraft
                if (targetEntity != null) {
                    mc.objectMouseOver = new MovingObjectPosition(targetEntity);
                    mc.pointedEntity = targetEntity;
                }
            }
        }
        
        // Target: Força o mouse over para o target específico (APENAS SE O MÓDULO ESTIVER ATIVO)
        if (targetModule != null && targetModule.isEnabled() && targetManager.hasTargets()) {
            double range = mc.playerController.extendedReach() ? 6.0 : 3.0;
            EntityLivingBase target = targetManager.getTargetEntity(range);
            if (target != null) {
                mc.objectMouseOver = new MovingObjectPosition((Entity) target);
                mc.pointedEntity = target;
            }
        }
    }
}
