package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventRenderLayer;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Local;
import cn.yapeteam.ymixin.annotations.Mixin;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

@Mixin(value = LayerBipedArmor.class)
public class MixinLayerBipedArmor {
    
    @Inject(
        method = "doRenderLayer",
        desc = "(Lnet/minecraft/entity/EntityLivingBase;FFFFFFF)V",
        target = @cn.yapeteam.ymixin.annotations.Target(value = "HEAD")
    )
    public void onDoRenderLayer(@Local(source = "entitylivingbaseIn", index = 1) EntityLivingBase entitylivingbaseIn) {
        if (entitylivingbaseIn instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) entitylivingbaseIn;
            
            EventRenderLayer event = new EventRenderLayer(player, "Armor");
            OrangeX.getInstance().getEventBus().post(event);
            
            if (event.isCancelled()) {
                return; // Cancela renderização de armadura
            }
        }
    }
}
