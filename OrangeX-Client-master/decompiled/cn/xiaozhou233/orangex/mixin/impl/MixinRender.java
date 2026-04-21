package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.yapeteam.ymixin.annotations.Mixin;
import cn.yapeteam.ymixin.annotations.Overwrite;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

@Mixin(value=Render.class)
public abstract class MixinRender<T extends Entity> {
    @Overwrite(method="canRenderName", desc="(Lnet/minecraft/entity/Entity;)Z")
    protected boolean canRenderName(T entity) {
        ClanHider clanHider;
        if (entity instanceof EntityPlayer && (clanHider = (ClanHider)OrangeX.getInstance().getModuleManager().getModule("CH")) != null && clanHider.isEnabled() && clanHider.shouldRenderInvisible() && clanHider.isHidden(entity.getName())) {
            return false;
        }
        return entity.getAlwaysRenderNameTagForRender() && entity.hasCustomName();
    }
}
