package cn.xiaozhou233.orangex.module.impl.render;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventLoop;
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

public class ClanHider
extends Module {
    private final StringValue clanTag = new StringValue("ClanTag", "Tag to hide", "");
    private final BooleanValue ignoreAttack = new BooleanValue("Ignore Attack", "Ignore attacks on players with tag", true);
    private final BooleanValue invisible = new BooleanValue("Invisible", "Make players with tag invisible", true);
    private final Set<String> hiddenPlayers = new HashSet<String>();
    private final Map<String, Boolean> originalInvisibility = new HashMap<String, Boolean>();

    public ClanHider() {
        super("CH", ModuleCategory.RENDER);
        this.addValues(this.clanTag, this.ignoreAttack, this.invisible);
    }

    @Subscribe
    public void onLoop(EventLoop event) {
        if (this.mc.theWorld == null || this.mc.thePlayer == null) {
            return;
        }
        String tag = this.clean((String)this.clanTag.getValue());
        if (tag.isEmpty()) {
            this.restoreAllPlayers();
            this.hiddenPlayers.clear();
            return;
        }
        HashSet<String> currentHidden = new HashSet<String>();
        for (EntityPlayer player : this.mc.theWorld.playerEntities) {
            String playerName;
            if (player == this.mc.thePlayer || !(playerName = this.clean(player.getDisplayName().getUnformattedText())).toLowerCase().contains(tag.toLowerCase())) continue;
            currentHidden.add(player.getName());
            if (!((Boolean)this.invisible.getValue()).booleanValue()) continue;
            if (!this.originalInvisibility.containsKey(player.getName())) {
                this.originalInvisibility.put(player.getName(), player.isInvisible());
            }
            player.setInvisible(true);
        }
        for (String playerName : new HashSet<String>(this.hiddenPlayers)) {
            if (currentHidden.contains(playerName)) continue;
            this.restorePlayer(playerName);
        }
        if (!((Boolean)this.invisible.getValue()).booleanValue()) {
            this.restoreAllPlayers();
        }
        this.hiddenPlayers.clear();
        this.hiddenPlayers.addAll(currentHidden);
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
        return this.hiddenPlayers.contains(playerName);
    }

    public boolean shouldIgnoreAttack() {
        return (Boolean)this.ignoreAttack.getValue();
    }

    public boolean shouldRenderInvisible() {
        return (Boolean)this.invisible.getValue();
    }

    public boolean shouldIgnore(String name) {
        if (OrangeX.getInstance().getFriendManager().isFriend(name)) {
            return true;
        }
        return this.isHidden(name);
    }

    public void reload() {
        if (this.mc.theWorld != null && this.mc.thePlayer != null) {
            this.restoreAllPlayers();
            this.hiddenPlayers.clear();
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
    public void onDisable() {
        this.restoreAllPlayers();
        this.hiddenPlayers.clear();
        super.onDisable();
    }
}
