package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.module.impl.player.Target;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Mixin;
import cn.yapeteam.ymixin.annotations.Overwrite;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

@Mixin(value = RenderManager.class)
public class MixinRenderManager {
    
    @Overwrite(
        method = "shouldRender",
        desc = "(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/renderer/culling/ICamera;DDD)Z"
    )
    public boolean shouldRender(Entity entityIn, net.minecraft.client.renderer.culling.ICamera camera, double camX, double camY, double camZ) {
        if (entityIn instanceof EntityPlayer) {
            // ClanHider check
            ClanHider clanHider = (ClanHider) OrangeX.getInstance().getModuleManager().getModule("ClanHider");
            if (clanHider != null && clanHider.isEnabled() && 
                clanHider.shouldRenderInvisible() && clanHider.isHidden(entityIn.getName())) {
                return false; // Não renderiza a entidade (inclui hitbox)
            }
            
            // Target check
            Target target = (Target) OrangeX.getInstance().getModuleManager().getModule("Target");
            if (target != null && target.isEnabled() && 
                target.shouldRenderInvisible() && target.isHidden(entityIn.getName())) {
                return false; // Não renderiza a entidade (inclui hitbox)
            }
        }
        
        // Lógica original do shouldRender
        return entityIn.isInRangeToRender3d(camX, camY, camZ) && 
               (entityIn.ignoreFrustumCheck || camera.isBoundingBoxInFrustum(entityIn.getEntityBoundingBox()));
    }
}