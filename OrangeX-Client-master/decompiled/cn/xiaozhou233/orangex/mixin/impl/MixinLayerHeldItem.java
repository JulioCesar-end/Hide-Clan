package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Local;
import cn.yapeteam.ymixin.annotations.Mixin;
import cn.yapeteam.ymixin.annotations.Target;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

@Mixin(value=LayerHeldItem.class)
public class MixinLayerHeldItem {
    @Inject(method="doRenderLayer", desc="(Lnet/minecraft/entity/EntityLivingBase;FFFFFFF)V", target=@Target(value="HEAD"))
    public void onDoRenderLayer(@Local(source="entitylivingbaseIn", index=1) EntityLivingBase entitylivingbaseIn) {
        ClanHider clanHider;
        if (entitylivingbaseIn instanceof EntityPlayer && (clanHider = (ClanHider)OrangeX.getInstance().getModuleManager().getModule("CH")) != null && clanHider.isEnabled() && clanHider.shouldRenderInvisible() && clanHider.isHidden(entitylivingbaseIn.getName())) {
            return;
        }
    }
}
