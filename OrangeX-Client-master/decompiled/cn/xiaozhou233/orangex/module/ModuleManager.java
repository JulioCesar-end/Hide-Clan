package cn.xiaozhou233.orangex.module;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventKey;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.impl.Combat.AimAssist;
import cn.xiaozhou233.orangex.module.impl.Combat.BlockHIT;
import cn.xiaozhou233.orangex.module.impl.Combat.JumpReset;
import cn.xiaozhou233.orangex.module.impl.player.DelayRemover;
import cn.xiaozhou233.orangex.module.impl.player.Filter;
import cn.xiaozhou233.orangex.module.impl.player.HandDrop;
import cn.xiaozhou233.orangex.module.impl.render.ClanHider;
import cn.xiaozhou233.orangex.module.impl.render.ClickGUI;
import cn.xiaozhou233.orangex.module.impl.render.Keybinds;
import cn.xiaozhou233.orangex.module.impl.render.TargetHUD;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import org.greenrobot.eventbus.Subscribe;

public class ModuleManager {
    private static final List<Module> modules = new CopyOnWriteArrayList<Module>();

    public void init() {
        OrangeX.getInstance().getEventBus().register(this);
        this.registerAll();
    }

    public void registerAll() {
        this.register(new ClickGUI());
        this.register(new TargetHUD());
        this.register(new Keybinds());
        this.register(new DelayRemover());
        this.register(new AimAssist());
        this.register(new JumpReset());
        this.register(new BlockHIT());
        this.register(new Filter());
        this.register(new ClanHider());
        this.register(new HandDrop());
    }

    @Subscribe
    public void onKey(EventKey event) {
        for (Module module : modules) {
            if (((Integer)module.getKeyBind().getValue()).intValue() != event.getKey()) continue;
            if (module.getName().equalsIgnoreCase("F") || module.getName().equalsIgnoreCase("HD")) {
                module.setEnabled(event.isPressed());
            } else if (event.isPressed()) {
                module.toggle();
            }
            System.out.println("[ModuleManager] " + (event.isPressed() ? "Pressed" : "Released") + " key for module: " + module.getName());
        }
    }

    public void register(Module module) {
        modules.add(module);
        System.out.println("[ModuleManager] Registered module: " + module.getName());
    }

    public Module getModule(String name) {
        return modules.stream().filter(m -> m.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public List<Module> getModulesByCategory(ModuleCategory category) {
        return modules.stream().filter(m -> m.getCategory() == category).collect(Collectors.toList());
    }

    public List<Module> getAllModules() {
        return modules;
    }
}
