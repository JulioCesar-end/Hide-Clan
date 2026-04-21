package cn.xiaozhou233.orangex;

import cn.xiaozhou233.orangex.alts.AltManager;
import cn.xiaozhou233.orangex.config.ConfigManager;
import cn.xiaozhou233.orangex.font.FontManager;
import cn.xiaozhou233.orangex.manager.CommandManager;
import cn.xiaozhou233.orangex.manager.FriendManager;
import cn.xiaozhou233.orangex.manager.ResourceManager;
import cn.xiaozhou233.orangex.manager.TargetManager;
import cn.xiaozhou233.orangex.manager.ThreadManager;
import cn.xiaozhou233.orangex.mixin.MixinManager;
import cn.xiaozhou233.orangex.module.ModuleManager;
import lombok.Generated;
import org.greenrobot.eventbus.EventBus;

public class OrangeX {
    private static OrangeX instance = new OrangeX();
    private final EventBus eventBus = EventBus.builder().logNoSubscriberMessages(false).logSubscriberExceptions(false).sendNoSubscriberEvent(false).sendSubscriberExceptionEvent(false).build();
    private final ResourceManager resourceManager = new ResourceManager();
    private final ConfigManager configManager = new ConfigManager();
    private final MixinManager mixinManager = new MixinManager();
    private final ModuleManager moduleManager = new ModuleManager();
    private FontManager fontManager;
    private final AltManager altManager = new AltManager();
    private final ThreadManager threadManager = new ThreadManager();
    private final TargetManager targetManager = new TargetManager();
    private final FriendManager friendManager = new FriendManager();
    private final CommandManager commandManager = new CommandManager();

    public void start() {
        this.commandManager.init();
        this.moduleManager.init();
        this.configManager.loadConfig();
        this.altManager.init();
        this.threadManager.init();
        this.mixinManager.start();
    }

    public void stop() {
        System.out.println("OrangeX stopping...");
    }

    public FontManager getFontManager() {
        if (this.fontManager == null) {
            this.fontManager = new FontManager();
        }
        return this.fontManager;
    }

    @Generated
    public EventBus getEventBus() {
        return this.eventBus;
    }

    @Generated
    public ResourceManager getResourceManager() {
        return this.resourceManager;
    }

    @Generated
    public ConfigManager getConfigManager() {
        return this.configManager;
    }

    @Generated
    public MixinManager getMixinManager() {
        return this.mixinManager;
    }

    @Generated
    public ModuleManager getModuleManager() {
        return this.moduleManager;
    }

    @Generated
    public AltManager getAltManager() {
        return this.altManager;
    }

    @Generated
    public ThreadManager getThreadManager() {
        return this.threadManager;
    }

    @Generated
    public TargetManager getTargetManager() {
        return this.targetManager;
    }

    @Generated
    public FriendManager getFriendManager() {
        return this.friendManager;
    }

    @Generated
    public CommandManager getCommandManager() {
        return this.commandManager;
    }

    @Generated
    public static OrangeX getInstance() {
        return instance;
    }
}
