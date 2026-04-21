package cn.xiaozhou233.orangex.manager;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventAttack;
import cn.xiaozhou233.orangex.event.impl.EventPacketSend;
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
        // Integração futura com FriendManager se necessário
        // if (OrangeX.getInstance().getFriendManager().isFriend(event.getTarget().getName())) {
        //     event.setCancelled(true);
        //     return;
        // }
        
        TargetManager targetManager = OrangeX.getInstance().getTargetManager();
        if (targetManager.hasTarget() && !targetManager.isTarget(event.getTarget().getName())) {
            event.setCancelled(true);
        }
    }

    @Subscribe
    public void onPacketSend(EventPacketSend event) {
        if (event.getPacket() instanceof C01PacketChatMessage) {
            C01PacketChatMessage packet = (C01PacketChatMessage) event.getPacket();
            String message = packet.getMessage();
            
            // Comando .tg [nick] - Define target
            if (message.startsWith(".tg ")) {
                event.setCancelled(true);
                String[] args = message.split(" ");
                if (args.length > 1) {
                    String target = args[1];
                    OrangeX.getInstance().getTargetManager().setTargetName(target);
                    this.sendMessage("§aTarget set to: §f" + target);
                } else {
                    this.sendMessage("§cUse: .tg [nick]");
                }
            }
            
            // Comando .tgclear - Limpa target
            else if (message.equalsIgnoreCase(".tgclear")) {
                event.setCancelled(true);
                OrangeX.getInstance().getTargetManager().clear();
                this.sendMessage("§aTarget cleared.");
            }
            
            // Comandos de Friend (preparado para futuro FriendManager)
            else if (message.startsWith(".friend ")) {
                event.setCancelled(true);
                String[] args = message.split(" ");
                if (args.length > 1) {
                    String action = args[1];
                    if (action.equalsIgnoreCase("add") && args.length > 2) {
                        String name = args[2];
                        // OrangeX.getInstance().getFriendManager().addFriend(name);
                        this.sendMessage("§aFriend system not implemented yet. Would add: §f" + name);
                    } else if (action.equalsIgnoreCase("remove") && args.length > 2) {
                        String name = args[2];
                        // OrangeX.getInstance().getFriendManager().removeFriend(name);
                        this.sendMessage("§aFriend system not implemented yet. Would remove: §f" + name);
                    } else if (action.equalsIgnoreCase("list")) {
                        // this.sendMessage("§aFriends:\n§f" + OrangeX.getInstance().getFriendManager().getFriendsFormatted());
                        this.sendMessage("§aFriend system not implemented yet.");
                    } else if (action.equalsIgnoreCase("addall") && args.length > 2) {
                        String tag = message.substring(".friend addall ".length()).replace("&", "§");
                        if (Minecraft.getMinecraft().theWorld != null) {
                            int count = 0;
                            for (EntityPlayer player : Minecraft.getMinecraft().theWorld.playerEntities) {
                                if (player == Minecraft.getMinecraft().thePlayer || 
                                    !player.getDisplayName().getFormattedText().contains(tag)) {
                                    continue;
                                }
                                // OrangeX.getInstance().getFriendManager().addFriend(player.getName());
                                count++;
                            }
                            this.sendMessage("§aFriend system not implemented yet. Would add §f" + count + " §amembers of clan §f" + tag);
                        } else {
                            this.sendMessage("§cYou must be in a world to use this command.");
                        }
                    } else if (action.equalsIgnoreCase("clear")) {
                        // OrangeX.getInstance().getFriendManager().clear();
                        this.sendMessage("§aFriend system not implemented yet. Would clear all friends.");
                    } else {
                        this.sendMessage("§cUse: .friend [add/remove/list/clear/addall] (nick/tag)");
                    }
                } else {
                    this.sendMessage("§cUse: .friend [add/remove/list/clear/addall] (nick/tag)");
                }
            }
        }
    }

    private void sendMessage(String message) {
        if (Minecraft.getMinecraft().thePlayer != null) {
            Minecraft.getMinecraft().thePlayer.addChatMessage(
                (IChatComponent) new ChatComponentText("§f[§bOrangeX§f] " + message)
            );
        }
    }
}