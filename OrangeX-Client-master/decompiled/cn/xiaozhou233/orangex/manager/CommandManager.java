package cn.xiaozhou233.orangex.manager;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventAttack;
import cn.xiaozhou233.orangex.event.impl.EventPacketSend;
import cn.xiaozhou233.orangex.manager.TargetManager;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.xiaozhou233.orangex.module.value.StringValue;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import org.greenrobot.eventbus.Subscribe;

public class CommandManager {
    public void init() {
        OrangeX.getInstance().getEventBus().register(this);
    }

    @Subscribe
    public void onAttack(EventAttack event) {
        if (OrangeX.getInstance().getFriendManager().isFriend(event.getTarget().getName())) {
            event.setCancelled(true);
            return;
        }
        TargetManager targetManager = OrangeX.getInstance().getTargetManager();
        if (targetManager.hasTarget() && !targetManager.isTarget(event.getTarget().getName())) {
            event.setCancelled(true);
        }
    }

    @Subscribe
    public void onPacketSend(EventPacketSend event) {
        if (event.getPacket() instanceof C01PacketChatMessage) {
            C01PacketChatMessage packet = (C01PacketChatMessage)event.getPacket();
            String message = packet.getMessage();
            if (message.startsWith(".friend ")) {
                event.setCancelled(true);
                String[] args = message.split(" ");
                if (args.length > 1) {
                    String action = args[1];
                    if (action.equalsIgnoreCase("add") && args.length > 2) {
                        String name = args[2];
                        OrangeX.getInstance().getFriendManager().addFriend(name);
                        this.sendMessage("\u00a7aAdded \u00a7f" + name + " \u00a7ato friends.");
                    } else if (action.equalsIgnoreCase("remove") && args.length > 2) {
                        String name = args[2];
                        OrangeX.getInstance().getFriendManager().removeFriend(name);
                        this.sendMessage("\u00a7cRemoved \u00a7f" + name + " \u00a7cfrom friends.");
                    } else if (action.equalsIgnoreCase("list")) {
                        this.sendMessage("\u00a7aFriends:\n\u00a7f" + OrangeX.getInstance().getFriendManager().getFriendsFormatted());
                    } else if (action.equalsIgnoreCase("addall") && args.length > 2) {
                        String tag = message.substring(".friend addall ".length()).replace("&", "\u00c2\u00a7");
                        if (Minecraft.getMinecraft().theWorld != null) {
                            int count = 0;
                            for (EntityPlayer player : Minecraft.getMinecraft().theWorld.playerEntities) {
                                if (player == Minecraft.getMinecraft().thePlayer || !player.getDisplayName().getFormattedText().contains(tag) || OrangeX.getInstance().getFriendManager().isFriend(player.getName())) continue;
                                OrangeX.getInstance().getFriendManager().addFriend(player.getName());
                                ++count;
                            }
                            this.sendMessage("\u00a7aAdded \u00a7f" + count + " \u00a7amembers of clan \u00a7f" + tag + " \u00a7ato friends.");
                        } else {
                            this.sendMessage("\u00a7cYou must be in a world to use this command.");
                        }
                    } else if (action.equalsIgnoreCase("clear")) {
                        OrangeX.getInstance().getFriendManager().clear();
                        this.sendMessage("\u00a7aAll friends cleared.");
                    } else {
                        this.sendMessage("\u00a7cUse: .friend [add/remove/list/clear/addall] (nick/tag)");
                    }
                } else {
                    this.sendMessage("\u00a7cUse: .friend [add/remove/list/clear/addall] (nick/tag)");
                }
            } else if (message.startsWith(".tg ")) {
                event.setCancelled(true);
                String[] args = message.split(" ");
                if (args.length > 1) {
                    String target = args[1];
                    OrangeX.getInstance().getTargetManager().setTargetName(target);
                    this.sendMessage("\u00a7aTarget set to: \u00a7f" + target);
                } else {
                    this.sendMessage("\u00a7cUse: .tg [nick]");
                }
            } else if (message.startsWith(".ch ")) {
                event.setCancelled(true);
                String[] args = message.split(" ");
                if (args.length > 1) {
                    StringValue clanTag;
                    String tag = args[1];
                    ClanHider clanHider = (ClanHider)OrangeX.getInstance().getModuleManager().getModule("CH");
                    if (clanHider != null && (clanTag = (StringValue)clanHider.getValues().stream().filter(v -> v.getName().equalsIgnoreCase("ClanTag")).findFirst().orElse(null)) != null) {
                        clanTag.setValue(tag);
                        clanHider.reload();
                        this.sendMessage("\u00a7aClanTag set to: \u00a7f" + tag);
                    }
                } else {
                    this.sendMessage("\u00a7cUse: .ch [tag]");
                }
            } else if (message.equalsIgnoreCase(".cc")) {
                StringValue clanTag;
                event.setCancelled(true);
                ClanHider clanHider = (ClanHider)OrangeX.getInstance().getModuleManager().getModule("CH");
                if (clanHider != null && (clanTag = (StringValue)clanHider.getValues().stream().filter(v -> v.getName().equalsIgnoreCase("ClanTag")).findFirst().orElse(null)) != null) {
                    clanTag.setValue("");
                    new Thread(() -> {
                        try {
                            Minecraft mc = Minecraft.getMinecraft();
                            if (mc.gameSettings != null) {
                                int originalDistance = mc.gameSettings.renderDistanceChunks;
                                mc.gameSettings.renderDistanceChunks = 0;
                                if (mc.renderGlobal != null) {
                                    mc.renderGlobal.loadRenderers();
                                }
                                Thread.sleep(2000L);
                                mc.gameSettings.renderDistanceChunks = originalDistance;
                                if (mc.renderGlobal != null) {
                                    mc.renderGlobal.loadRenderers();
                                }
                            }
                        }
                        catch (Exception e) {
                            e.printStackTrace();
                        }
                    }).start();
                    this.sendMessage("\u00a7aClanTag cleared.");
                }
            } else if (message.equalsIgnoreCase(".tgclear")) {
                event.setCancelled(true);
                OrangeX.getInstance().getTargetManager().clear();
                this.sendMessage("\u00a7aTarget limpo.");
            }
        }
    }

    private void sendMessage(String message) {
        if (Minecraft.getMinecraft().thePlayer != null) {
            Minecraft.getMinecraft().thePlayer.addChatMessage((IChatComponent)new ChatComponentText("\u00a7f[\u00a7bKiel\u00a7f] " + message));
        }
    }
}
