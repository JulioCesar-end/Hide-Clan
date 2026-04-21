package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventRender3D;
import cn.xiaozhou233.orangex.manager.TargetManager;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Local;
import cn.yapeteam.ymixin.annotations.Mixin;
import cn.yapeteam.ymixin.annotations.Target;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

@Mixin(value=EntityRenderer.class)
public class MixinEntityRenderer {
    @Inject(method="renderWorldPass", desc="(IFJ)V", target=@Target(value="INVOKESTATIC", target="net/minecraft/client/renderer/GlStateManager.disableFog()V", shift=Target.Shift.AFTER))
    private void render(@Local(source="partialTicks", index=2) float partialTicks) {
        OrangeX.getInstance().getEventBus().post(new EventRender3D(partialTicks));
    }

    @Inject(method="getMouseOver", desc="(F)V", target=@Target(value="RETURN"))
    private void onGetMouseOver() {
        double range;
        EntityLivingBase target;
        Entity renderViewEntity;
        Minecraft mc = Minecraft.getMinecraft();
        TargetManager targetManager = OrangeX.getInstance().getTargetManager();
        ClanHider clanHider = (ClanHider)OrangeX.getInstance().getModuleManager().getModule("CH");
        if (clanHider != null && clanHider.isEnabled() && clanHider.shouldIgnoreAttack() && (renderViewEntity = mc.getRenderViewEntity()) != null && mc.theWorld != null) {
            double range2 = mc.playerController.extendedReach() ? 6.0 : 3.0;
            Vec3 eyePos = renderViewEntity.getPositionEyes(1.0f);
            Vec3 lookVec = renderViewEntity.getLook(1.0f);
            Vec3 reachVec = eyePos.addVector(lookVec.xCoord * range2, lookVec.yCoord * range2, lookVec.zCoord * range2);
            List entityList = mc.theWorld.getEntitiesWithinAABBExcludingEntity(renderViewEntity, renderViewEntity.getEntityBoundingBox().addCoord(lookVec.xCoord * range2, lookVec.yCoord * range2, lookVec.zCoord * range2).expand(1.0, 1.0, 1.0));
            Entity targetEntity = null;
            double closestDistance = range2;
            for (Entity entity : entityList) {
                double distance;
                if (entity instanceof EntityPlayer && clanHider.isHidden(entity.getName()) || !(entity instanceof EntityLivingBase)) continue;
                float collisionSize = entity.getCollisionBorderSize();
                AxisAlignedBB axisalignedbb = entity.getEntityBoundingBox().expand((double)collisionSize, (double)collisionSize, (double)collisionSize);
                MovingObjectPosition movingobjectposition = axisalignedbb.calculateIntercept(eyePos, reachVec);
                if (axisalignedbb.isVecInside(eyePos)) {
                    if (!(0.0 < closestDistance) && closestDistance != 0.0) continue;
                    targetEntity = entity;
                    closestDistance = 0.0;
                    continue;
                }
                if (movingobjectposition == null || !((distance = eyePos.distanceTo(movingobjectposition.hitVec)) < closestDistance) && closestDistance != 0.0) continue;
                targetEntity = entity;
                closestDistance = distance;
            }
            if (targetEntity != null) {
                mc.objectMouseOver = new MovingObjectPosition(targetEntity);
                mc.pointedEntity = targetEntity;
            }
        }
        if (targetManager.hasTarget() && (target = targetManager.getTargetEntity(range = mc.playerController.extendedReach() ? 6.0 : 3.0)) != null) {
            mc.objectMouseOver = new MovingObjectPosition((Entity)target);
            mc.pointedEntity = target;
        }
    }
}
