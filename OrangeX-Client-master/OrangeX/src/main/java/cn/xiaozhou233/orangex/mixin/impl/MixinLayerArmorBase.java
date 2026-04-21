package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.module.impl.player.Target;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Local;
import cn.yapeteam.ymixin.annotations.Mixin;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

@Mixin(value = LayerArmorBase.class)
public class MixinLayerArmorBase {
    
    @Inject(
        method = "doRenderLayer",
        desc = "(Lnet/minecraft/entity/EntityLivingBase;FFFFFFF)V",
        target = @cn.yapeteam.ymixin.annotations.Target(value = "HEAD")
    )
    public void onDoRenderLayer(@Local(source = "entitylivingbaseIn", index = 1) EntityLivingBase entitylivingbaseIn) {
        if (entitylivingbaseIn instanceof EntityPlayer) {
            // ClanHider check
            ClanHider clanHider = (ClanHider) OrangeX.getInstance().getModuleManager().getModule("ClanHider");
            if (clanHider != null && clanHider.isEnabled() && 
                clanHider.shouldRenderInvisible() && clanHider.isHidden(entitylivingbaseIn.getName())) {
                return;
            }
            
            // Target check
            Target target = (Target) OrangeX.getInstance().getModuleManager().getModule("Target");
            if (target != null && target.isEnabled() && 
                target.shouldRenderInvisible() && target.isHidden(entitylivingbaseIn.getName())) {
                return;
            }
        }
    }
}
