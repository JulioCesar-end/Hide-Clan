package cn.xiaozhou233.orangex.module.impl.player;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventAttack;
import cn.xiaozhou233.orangex.event.impl.EventLoop;
import cn.xiaozhou233.orangex.manager.TargetManager;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.BooleanValue;
import cn.xiaozhou233.orangex.module.value.ListValue;
import net.minecraft.entity.player.EntityPlayer;
import org.greenrobot.eventbus.Subscribe;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;

public class Target extends Module {
    private final BooleanValue invisible = new BooleanValue("Invisible", "Make non-target players invisible", false);
    private final BooleanValue ignoreAttack = new BooleanValue("Ignore Attack", "Block attacks on non-target players", true);
    
    private final ListValue targetList = new ListValue("Targets", "Manage target players", "Player",
            this::addTarget, this::removeTarget, this::clearTargets);

    public Target() {
        super("Target", ModuleCategory.HIDDEN);
        addValue(invisible);
        addValue(ignoreAttack);
        addValue(targetList);
    }

    @Subscribe
    public void onAttack(EventAttack event) {
        if (!this.isEnabled() || !ignoreAttack.getValue()) {
            return;
        }

        TargetManager targetManager = OrangeX.getInstance().getTargetManager();
        
        // Se não tem targets configurados, permite atacar qualquer um
        if (!targetManager.hasTargets()) {
            return;
        }

        // LÓGICA INVERTIDA: Bloqueia TODOS os ataques EXCETO nos jogadores da lista
        if (event.getTarget() instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) event.getTarget();
            if (!targetManager.isTarget(player.getName())) {
                event.setCancelled(true);
                System.out.println("[Target] Blocked attack on non-target: " + player.getName());
            }
        }
    }

    @Subscribe
    public void onLoop(EventLoop event) {
        if (!this.isEnabled() || !invisible.getValue()) {
            // Se módulo desativado ou invisible desativado, restaura todos
            if (!currentlyHidden.isEmpty()) {
                restoreAllPlayers();
                currentlyHidden.clear();
            }
            return;
        }
        
        if (this.mc.theWorld == null || this.mc.thePlayer == null) {
            return;
        }

        TargetManager targetManager = OrangeX.getInstance().getTargetManager();
        Set<String> newHidden = new HashSet<>();

        // LÓGICA INVERTIDA: Esconde TODOS os jogadores EXCETO os da target list
        if (targetManager.hasTargets()) {
            for (EntityPlayer player : this.mc.theWorld.playerEntities) {
                if (player == this.mc.thePlayer) continue;

                String playerName = player.getName();
                
                // Se NÃO está na target list, esconde
                if (!targetManager.isTarget(playerName)) {
                    newHidden.add(playerName);
                    
                    // Aplica invisibilidade
                    if (!originalInvisibility.containsKey(playerName)) {
                        originalInvisibility.put(playerName, player.isInvisible());
                    }
                    player.setInvisible(true);
                }
            }
        }

        // Restaura jogadores que não estão mais escondidos
        for (String playerName : new HashSet<>(currentlyHidden)) {
            if (!newHidden.contains(playerName)) {
                restorePlayer(playerName);
            }
        }

        currentlyHidden.clear();
        currentlyHidden.addAll(newHidden);
        
        // Atualiza a lista de valores
        targetList.setValue(new ArrayList<>(targetManager.getTargets()));
    }
    
    public boolean isHidden(String playerName) {
        if (!this.isEnabled()) {
            return false;
        }
        return currentlyHidden.contains(playerName);
    }
    
    public boolean shouldRenderInvisible() {
        return this.isEnabled() && invisible.getValue();
    }
    
    public boolean shouldIgnoreAttack() {
        return this.isEnabled() && ignoreAttack.getValue();
    }
    
    private final Set<String> currentlyHidden = new HashSet<>();
    private final Map<String, Boolean> originalInvisibility = new HashMap<>();
    
    private void restorePlayer(String playerName) {
        if (this.mc.theWorld == null) {
            return;
        }
        for (EntityPlayer player : this.mc.theWorld.playerEntities) {
            if (!player.getName().equals(playerName)) continue;
            Boolean originalState = originalInvisibility.get(playerName);
            if (originalState != null) {
                player.setInvisible(originalState);
                originalInvisibility.remove(playerName);
                break;
            }
            if (player.isPotionActive(net.minecraft.potion.Potion.invisibility)) break;
            player.setInvisible(false);
            break;
        }
    }
    
    private void restoreAllPlayers() {
        if (this.mc.theWorld == null) {
            return;
        }
        for (EntityPlayer player : this.mc.theWorld.playerEntities) {
            if (!currentlyHidden.contains(player.getName())) continue;
            Boolean originalState = originalInvisibility.get(player.getName());
            if (originalState != null) {
                player.setInvisible(originalState);
                continue;
            }
            if (player.isPotionActive(net.minecraft.potion.Potion.invisibility)) continue;
            player.setInvisible(false);
        }
        originalInvisibility.clear();
    }

    public void addTarget(String name) {
        if (name != null && !name.trim().isEmpty()) {
            OrangeX.getInstance().getTargetManager().addTarget(name.trim());
            updateList();
        }
    }

    public void removeTarget(String name) {
        OrangeX.getInstance().getTargetManager().removeTarget(name);
        updateList();
    }

    public void clearTargets() {
        OrangeX.getInstance().getTargetManager().clearTargets();
        updateList();
    }
    
    private void updateList() {
        targetList.setValue(new ArrayList<>(OrangeX.getInstance().getTargetManager().getTargets()));
    }

    @Override
    public void onDisable() {
        restoreAllPlayers();
        currentlyHidden.clear();
        super.onDisable();
    }
}
