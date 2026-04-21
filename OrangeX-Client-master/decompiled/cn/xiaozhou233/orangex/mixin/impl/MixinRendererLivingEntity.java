package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Mixin;
import cn.yapeteam.ymixin.annotations.Target;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

@Mixin(value=RendererLivingEntity.class)
public abstract class MixinRendererLivingEntity<T extends EntityLivingBase> {
    @Inject(method="doRender", desc="(Lnet/minecraft/entity/EntityLivingBase;DDDFF)V", target=@Target(value="HEAD"))
    public void onDoRender(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
        ClanHider clanHider;
        if (entity instanceof EntityPlayer && (clanHider = (ClanHider)OrangeX.getInstance().getModuleManager().getModule("CH")) != null && clanHider.isEnabled() && clanHider.shouldRenderInvisible() && clanHider.isHidden(entity.getName())) {
            return;
        }
    }
}
