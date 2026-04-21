package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventAttack;
import cn.xiaozhou233.orangex.manager.TargetManager;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Local;
import cn.yapeteam.ymixin.annotations.Mixin;
import cn.yapeteam.ymixin.annotations.Target;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

@Mixin(value=PlayerControllerMP.class)
public class MixinPlayerControllerMP {
    @Inject(method="attackEntity", desc="(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/entity/Entity;)V", target=@Target(value="HEAD"))
    public void onAttackEntity(@Local(source="playerIn", index=1) EntityPlayer playerIn, @Local(source="targetEntity", index=2) Entity targetEntity) {
        ClanHider clanHider;
        if (Minecraft.getMinecraft().currentScreen != null) {
            return;
        }
        if (targetEntity instanceof EntityPlayer && (clanHider = (ClanHider)OrangeX.getInstance().getModuleManager().getModule("CH")) != null && clanHider.isEnabled() && clanHider.shouldIgnoreAttack() && clanHider.isHidden(targetEntity.getName())) {
            return;
        }
        EventAttack event = new EventAttack(targetEntity);
        OrangeX.getInstance().getEventBus().post(event);
        if (event.isCancelled()) {
            return;
        }
        TargetManager targetManager = OrangeX.getInstance().getTargetManager();
        if (targetManager.hasTarget() && !targetManager.isTarget(targetEntity.getName())) {
            return;
        }
    }
}
