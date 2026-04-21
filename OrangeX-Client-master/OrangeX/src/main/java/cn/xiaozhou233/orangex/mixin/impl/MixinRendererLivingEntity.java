package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventRenderEntity;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Mixin;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

@Mixin(value = RendererLivingEntity.class)
public abstract class MixinRendererLivingEntity<T extends EntityLivingBase> {
    
    @Inject(
        method = "doRender",
        desc = "(Lnet/minecraft/entity/EntityLivingBase;DDDFF)V",
        target = @cn.yapeteam.ymixin.annotations.Target(value = "HEAD")
    )
    public void onDoRender(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
        if (entity instanceof EntityPlayer) {
            EventRenderEntity event = new EventRenderEntity(entity, x, y, z, entityYaw, partialTicks);
            OrangeX.getInstance().getEventBus().post(event);
            
            if (event.isCancelled()) {
                return; // Cancela a renderização completa
            }
        }
    }
}
