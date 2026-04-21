package cn.xiaozhou233.orangex.module.impl.render;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventLoop;
import cn.xiaozhou233.orangex.event.impl.EventRenderEntity;
import cn.xiaozhou233.orangex.event.impl.EventRenderLayer;
import cn.xiaozhou233.orangex.event.impl.EventRenderNametag;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.BooleanValue;
import cn.xiaozhou233.orangex.module.value.StringValue;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.util.StringUtils;
import org.greenrobot.eventbus.Subscribe;

public class ClanHider extends Module {
    private final StringValue clanTag = new StringValue("ClanTag", "Tag to hide", "");
    private final BooleanValue ignoreAttack = new BooleanValue("Ignore Attack", "Ignore attacks on players with tag", true);
    private final BooleanValue invisible = new BooleanValue("Invisible", "Make players with tag invisible", true);
    private final Set<String> hiddenPlayers = new HashSet<String>();
    private final Map<String, Boolean> originalInvisibility = new HashMap<String, Boolean>();
    
    // Cache para otimização
    private String lastTag = "";
    private long lastUpdateTime = 0;
    private static final long UPDATE_INTERVAL = 100; // Atualiza a cada 100ms ao invés de todo frame
    private final Set<String> currentHidden = new HashSet<String>(); // Reutilizável

    public ClanHider() {
        super("ClanHider", ModuleCategory.HIDDEN);
        addValue(this.clanTag);
        addValue(this.ignoreAttack);
        addValue(this.invisible);
    }

    @Subscribe
    public void onLoop(EventLoop event) {
        if (this.mc.theWorld == null || this.mc.thePlayer == null) {
            return;
        }
        
        // Otimização: Atualiza apenas a cada 100ms ao invés de todo frame
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastUpdateTime < UPDATE_INTERVAL) {
            return;
        }
        lastUpdateTime = currentTime;
        
        String tag = this.clean((String)this.clanTag.getValue());
        
        // Se a tag mudou, limpa o cache
        if (!tag.equals(lastTag)) {
            this.restoreAllPlayers();
            this.hiddenPlayers.clear();
            lastTag = tag;
        }
        
        if (tag.isEmpty()) {
            this.restoreAllPlayers();
            this.hiddenPlayers.clear();
            return;
        }
        
        // Reutiliza o Set ao invés de criar um novo
        currentHidden.clear();
        
        // Converte tag para lowercase uma vez só
        String tagLower = tag.toLowerCase();
        boolean shouldBeInvisible = ((Boolean)this.invisible.getValue()).booleanValue();
        
        // Itera sobre os jogadores apenas uma vez
        for (EntityPlayer player : this.mc.theWorld.playerEntities) {
            if (player == this.mc.thePlayer) continue;
            
            String playerName = player.getName();
            String displayName = this.clean(player.getDisplayName().getUnformattedText());
            
            if (displayName.toLowerCase().contains(tagLower)) {
                currentHidden.add(playerName);
                
                // Aplica invisibilidade se necessário
                if (shouldBeInvisible && !player.isInvisible()) {
                    if (!this.originalInvisibility.containsKey(playerName)) {
                        this.originalInvisibility.put(playerName, false);
                    }
                    player.setInvisible(true);
                }
            }
        }
        
        // Restaura jogadores que não estão mais escondidos
        // Usa iterator para evitar ConcurrentModificationException
        this.hiddenPlayers.removeIf(playerName -> {
            if (!currentHidden.contains(playerName)) {
                this.restorePlayer(playerName);
                return true;
            }
            return false;
        });
        
        // Se invisibilidade foi desativada, restaura todos
        if (!shouldBeInvisible) {
            this.restoreAllPlayers();
        }
        
        // Atualiza a lista de jogadores escondidos
        this.hiddenPlayers.addAll(currentHidden);
    }

    @Subscribe
    public void onRenderEntity(EventRenderEntity event) {
        if (event.getEntity() instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) event.getEntity();
            if (this.shouldRenderInvisible() && this.isHidden(player.getName())) {
                event.setCancelled(true); // Cancela renderização completa da entidade
            }
        }
    }

    @Subscribe
    public void onRenderLayer(EventRenderLayer event) {
        if (event.getEntity() instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) event.getEntity();
            if (this.shouldRenderInvisible() && this.isHidden(player.getName())) {
                event.setCancelled(true); // Cancela renderização de camadas (itens, armadura)
            }
        }
    }

    @Subscribe
    public void onRenderNametag(EventRenderNametag event) {
        if (event.getEntity() instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)event.getEntity();
            if (this.shouldRenderInvisible() && this.isHidden(player.getName())) {
                event.setCancelled(true);
            }
        }
    }

    public boolean isHidden(String playerName) {
        // Removido System.out.println que causava lag
        return this.hiddenPlayers.contains(playerName);
    }

    public boolean shouldIgnoreAttack() {
        return (Boolean)this.ignoreAttack.getValue();
    }

    public boolean shouldRenderInvisible() {
        return (Boolean)this.invisible.getValue();
    }

    public boolean shouldIgnore(String name) {
        // Se houver FriendManager no futuro, descomente a linha abaixo
        // if (OrangeX.getInstance().getFriendManager().isFriend(name)) {
        //     return true;
        // }
        return this.isHidden(name);
    }

    public Set<String> getHiddenPlayers() {
        return new HashSet<>(this.hiddenPlayers);
    }

    public void reload() {
        if (this.mc.theWorld != null && this.mc.thePlayer != null) {
            this.restoreAllPlayers();
            this.hiddenPlayers.clear();
            this.currentHidden.clear();
            this.lastTag = "";
            this.lastUpdateTime = 0;
        }
    }

    private void restorePlayer(String playerName) {
        if (this.mc.theWorld == null) {
            return;
        }
        for (EntityPlayer player : this.mc.theWorld.playerEntities) {
            if (!player.getName().equals(playerName)) continue;
            Boolean originalState = this.originalInvisibility.get(playerName);
            if (originalState != null) {
                player.setInvisible(originalState.booleanValue());
                this.originalInvisibility.remove(playerName);
                break;
            }
            if (player.isPotionActive(Potion.invisibility)) break;
            player.setInvisible(false);
            break;
        }
    }

    private void restoreAllPlayers() {
        if (this.mc.theWorld == null) {
            return;
        }
        for (EntityPlayer player : this.mc.theWorld.playerEntities) {
            if (!this.hiddenPlayers.contains(player.getName())) continue;
            Boolean originalState = this.originalInvisibility.get(player.getName());
            if (originalState != null) {
                player.setInvisible(originalState.booleanValue());
                continue;
            }
            if (player.isPotionActive(Potion.invisibility)) continue;
            player.setInvisible(false);
        }
        this.originalInvisibility.clear();
    }

    private String clean(String input) {
        if (input == null) {
            return "";
        }
        String cleaned = StringUtils.stripControlCodes((String)input);
        return cleaned.replaceAll("(?i)&[0-9a-fk-or]", "").replace("&", "");
    }

    @Override
    protected void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        this.restoreAllPlayers();
        this.hiddenPlayers.clear();
        this.currentHidden.clear();
        this.lastTag = "";
        this.lastUpdateTime = 0;
        super.onDisable();
    }
}
