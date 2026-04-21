package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.module.impl.player.Target;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Mixin;
import cn.yapeteam.ymixin.annotations.Overwrite;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

@Mixin(value = Render.class)
public abstract class MixinRender<T extends Entity> {
    
    @Overwrite(
        method = "canRenderName",
        desc = "(Lnet/minecraft/entity/Entity;)Z"
    )
    protected boolean canRenderName(T entity) {
        if (entity instanceof EntityPlayer) {
            // ClanHider check
            ClanHider clanHider = (ClanHider) OrangeX.getInstance().getModuleManager().getModule("ClanHider");
            if (clanHider != null && clanHider.isEnabled() && 
                clanHider.shouldRenderInvisible() && clanHider.isHidden(entity.getName())) {
                return false;
            }
            
            // Target check
            Target target = (Target) OrangeX.getInstance().getModuleManager().getModule("Target");
            if (target != null && target.isEnabled() && 
                target.shouldRenderInvisible() && target.isHidden(entity.getName())) {
                return false;
            }
        }
        return entity.getAlwaysRenderNameTagForRender() && entity.hasCustomName();
    }

    @Inject(
        method = "doRender",
        desc = "(Lnet/minecraft/entity/Entity;DDDFF)V",
        target = @cn.yapeteam.ymixin.annotations.Target(value = "HEAD")
    )
    public void onDoRender(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
        if (entity instanceof EntityPlayer) {
            // ClanHider check
            ClanHider clanHider = (ClanHider) OrangeX.getInstance().getModuleManager().getModule("ClanHider");
            if (clanHider != null && clanHider.isEnabled() && 
                clanHider.shouldRenderInvisible() && clanHider.isHidden(entity.getName())) {
                return; // Cancela renderização completa
            }
            
            // Target check
            Target target = (Target) OrangeX.getInstance().getModuleManager().getModule("Target");
            if (target != null && target.isEnabled() && 
                target.shouldRenderInvisible() && target.isHidden(entity.getName())) {
                return; // Cancela renderização completa
            }
        }
    }

    @Inject(
        method = "doRenderShadowAndFire",
        desc = "(Lnet/minecraft/entity/Entity;DDDFF)V",
        target = @cn.yapeteam.ymixin.annotations.Target(value = "HEAD")
    )
    public void onDoRenderShadowAndFire(Entity entityIn, double x, double y, double z, float yaw, float partialTicks) {
        if (entityIn instanceof EntityPlayer) {
            // ClanHider check
            ClanHider clanHider = (ClanHider) OrangeX.getInstance().getModuleManager().getModule("ClanHider");
            if (clanHider != null && clanHider.isEnabled() && 
                clanHider.shouldRenderInvisible() && clanHider.isHidden(entityIn.getName())) {
                return;
            }
            
            // Target check
            Target target = (Target) OrangeX.getInstance().getModuleManager().getModule("Target");
            if (target != null && target.isEnabled() && 
                target.shouldRenderInvisible() && target.isHidden(entityIn.getName())) {
                return;
            }
        }
    }
}