package cn.xiaozhou233.orangex.module.impl.combat;

import cn.xiaozhou233.orangex.event.impl.EventTimerThread;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import net.minecraft.client.settings.KeyBinding;
import org.greenrobot.eventbus.Subscribe;
import org.lwjgl.input.Mouse;

import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class AutoClicker extends Module {

    private final ScheduledExecutorService CLICK_EXECUTOR =
            Executors.newSingleThreadScheduledExecutor(r -> new Thread(r, "OrangeX-ClickThread"));

    private final Random random = new Random();

    private long lastClickTime = System.currentTimeMillis();
    private long delayMs = 100;
    
    // Humanized clicking pattern
    private double currentCPS = 12.0;
    private double targetCPS = 12.0;
    private long lastCPSChange = System.currentTimeMillis();

    private final NumberValue minCps =
            new NumberValue("Min CPS", "Minimum clicks per second", 8d, 1, 20, 0.1);
    
    private final NumberValue maxCps =
            new NumberValue("Max CPS", "Maximum clicks per second", 12d, 1, 20, 0.1);

    public AutoClicker() {
        super("AutoClicker", ModuleCategory.COMBAT);
        addValue(minCps);
        addValue(maxCps);
    }

    /**
     * Generates humanized delay that varies between min and max CPS
     * The CPS gradually changes over time instead of being random each click
     */
    private long generateHumanizedDelay() {
        double min = Math.min(minCps.getValue(), maxCps.getValue());
        double max = Math.max(minCps.getValue(), maxCps.getValue());
        
        long now = System.currentTimeMillis();
        
        // Change target CPS every 500-1500ms for more human-like behavior
        if (now - lastCPSChange > 500 + random.nextInt(1000)) {
            // Gradually move towards a new random CPS within range
            targetCPS = min + (max - min) * random.nextDouble();
            lastCPSChange = now;
        }
        
        // Smoothly interpolate current CPS towards target CPS
        double interpolationSpeed = 0.1 + random.nextDouble() * 0.15; // 10-25% per update
        currentCPS += (targetCPS - currentCPS) * interpolationSpeed;
        
        // Ensure we stay within bounds
        currentCPS = Math.max(min, Math.min(max, currentCPS));
        
        // Convert CPS to delay in milliseconds
        double baseDelay = 1000.0 / currentCPS;
        
        // Add small random variance (±10%) for each individual click
        double variance = baseDelay * 0.1;
        double finalDelay = baseDelay + (random.nextDouble() * 2 - 1) * variance;
        
        // Occasional micro-pauses (5% chance) for more human behavior
        if (random.nextDouble() < 0.05) {
            finalDelay *= 1.3 + random.nextDouble() * 0.4; // 30-70% longer delay
        }
        
        return Math.max(1, (long) finalDelay);
    }

    @Subscribe
    public void onTimer(EventTimerThread event) {
        if (mc.theWorld == null) return;
        if (mc.currentScreen != null) return; // Don't click when GUI is open
        if (!Mouse.isButtonDown(0)) return;

        long now = System.currentTimeMillis();
        if (now - lastClickTime < delayMs) return;

        // Use KeyBinding method for both cases to avoid badpackets
        int keyCode = mc.gameSettings.keyBindAttack.getKeyCode();
        KeyBinding.setKeyBindState(keyCode, true);
        KeyBinding.onTick(keyCode);

        CLICK_EXECUTOR.schedule(() -> {
            KeyBinding.setKeyBindState(keyCode, false);
        }, 1 + random.nextInt(10), TimeUnit.MILLISECONDS);

        lastClickTime = now;
        delayMs = generateHumanizedDelay();
    }

    @Override
    protected void onDisable() {
        CLICK_EXECUTOR.shutdownNow();
    }
    
    @Override
    protected void onEnable() {
        // Reset CPS to middle of range when enabled
        double min = Math.min(minCps.getValue(), maxCps.getValue());
        double max = Math.max(minCps.getValue(), maxCps.getValue());
        currentCPS = (min + max) / 2.0;
        targetCPS = currentCPS;
        lastCPSChange = System.currentTimeMillis();
    }
}
