package cn.xiaozhou233.orangex.module;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventKey;
import cn.xiaozhou233.orangex.module.impl.combat.AimAssist;
import cn.xiaozhou233.orangex.module.impl.combat.AutoClicker;
import cn.xiaozhou233.orangex.module.impl.combat.NoHitDelay;
import cn.xiaozhou233.orangex.module.impl.movement.NoJumpDelay;
import cn.xiaozhou233.orangex.module.impl.render.ClickGUI;
import cn.xiaozhou233.orangex.module.impl.render.HUD;
import org.greenrobot.eventbus.Subscribe;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class ModuleManager {
    private static final List<Module> modules = new CopyOnWriteArrayList<>();

    public ModuleManager() {

    }

    public void init() {
        OrangeX.getInstance().getEventBus().register(this);
        registerAll();
    }

    public void registerAll() {
        // Manually register all modules
        // This approach is more reliable in the Minecraft environment
        register(new ClickGUI());
        register(new HUD());
        register(new NoJumpDelay());
        register(new AutoClicker());
        register(new NoHitDelay());
        
        // Combat modules
        register(new cn.xiaozhou233.orangex.module.impl.combat.AimAssist());
        
        // Player modules
        register(new cn.xiaozhou233.orangex.module.impl.player.Target());
        register(new cn.xiaozhou233.orangex.module.impl.player.Filter());
        
        // Hidden modules
        register(new cn.xiaozhou233.orangex.module.impl.render.ClanHider());
        
        System.out.println("[ModuleManager] Registered " + modules.size() + " modules");
    }

    @Subscribe
    public void onKey(EventKey event) {
        for (Module module : modules) {
            if (module.getKeyBind().getValue() == event.getKey()) {
                module.toggle();
                System.out.println("[ModuleManager] Toggled module: " + module.getName());
            }
        }
    }

    public void register(Module module) {
        // Check if module with same name already exists
        for (Module existingModule : modules) {
            if (existingModule.getName().equalsIgnoreCase(module.getName())) {
                System.out.println("[ModuleManager] Module already registered: " + module.getName() + " - Skipping duplicate");
                return;
            }
        }
        
        modules.add(module);
        System.out.println("[ModuleManager] Registered module: " + module.getName());
    }

    public Module getModule(String name) {
        return modules.stream()
                .filter(m -> m.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public List<Module> getModulesByCategory(ModuleCategory category) {
        return modules.stream()
                .filter(m -> m.getCategory() == category)
                .collect(Collectors.toList());
    }

    public List<Module> getAllModules() {
        return modules;
    }
}
