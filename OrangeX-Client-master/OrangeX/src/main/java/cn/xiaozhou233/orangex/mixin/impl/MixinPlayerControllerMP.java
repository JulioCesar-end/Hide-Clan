package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventAttack;
import cn.xiaozhou233.orangex.manager.TargetManager;
import cn.xiaozhou233.orangex.module.impl.player.Target;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Local;
import cn.yapeteam.ymixin.annotations.Mixin;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

@Mixin(value = PlayerControllerMP.class)
public class MixinPlayerControllerMP {
    
    @Inject(
        method = "attackEntity",
        desc = "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/entity/Entity;)V",
        target = @cn.yapeteam.ymixin.annotations.Target(value = "HEAD")
    )
    public void onAttackEntity(
        @Local(source = "playerIn", index = 1) EntityPlayer playerIn,
        @Local(source = "targetEntity", index = 2) Entity targetEntity
    ) {
        if (Minecraft.getMinecraft().currentScreen != null) {
            return;
        }

        // PRIORIDADE 1: ClanHider - SEMPRE cancela ataques em jogadores escondidos
        if (targetEntity instanceof EntityPlayer) {
            ClanHider clanHider = (ClanHider) OrangeX.getInstance().getModuleManager().getModule("ClanHider");
            if (clanHider != null && clanHider.isEnabled() && 
                clanHider.shouldIgnoreAttack() && clanHider.isHidden(targetEntity.getName())) {
                // CANCELA COMPLETAMENTE - não continua
                return;
            }
        }

        // Posta evento de ataque
        EventAttack event = new EventAttack(targetEntity);
        OrangeX.getInstance().getEventBus().post(event);
        
        if (event.isCancelled()) {
            return;
        }

        // PRIORIDADE 2: Target - Bloqueia ataques em não-targets
        if (targetEntity instanceof EntityPlayer) {
            Target targetModule = (Target) OrangeX.getInstance().getModuleManager().getModule("Target");
            if (targetModule != null && targetModule.isEnabled() && targetModule.shouldIgnoreAttack()) {
                TargetManager targetManager = OrangeX.getInstance().getTargetManager();
                
                // Se tem targets configurados, só permite atacar quem está na lista
                if (targetManager.hasTargets() && !targetManager.isTarget(targetEntity.getName())) {
                    return;
                }
            }
        }
    }
}