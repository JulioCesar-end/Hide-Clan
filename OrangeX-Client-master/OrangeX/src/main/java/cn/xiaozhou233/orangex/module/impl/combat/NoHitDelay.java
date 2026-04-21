package cn.xiaozhou233.orangex.module.impl.combat;

import cn.xiaozhou233.orangex.event.impl.EventTick;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import org.greenrobot.eventbus.Subscribe;

import java.lang.reflect.Field;

public class NoHitDelay extends Module {

    private Field leftClickCounterField;

    public NoHitDelay() {
        super("NoHitDelay", ModuleCategory.COMBAT);
    }

    @Override
    protected void onEnable() {
        super.onEnable();
        try {
            // Get the leftClickCounter field from Minecraft class
            // Field names may vary depending on obfuscation
            leftClickCounterField = mc.getClass().getDeclaredField("leftClickCounter");
            leftClickCounterField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            // Try obfuscated name
            try {
                leftClickCounterField = mc.getClass().getDeclaredField("field_71429_W");
                leftClickCounterField.setAccessible(true);
            } catch (NoSuchFieldException ex) {
                System.err.println("[NoHitDelay] Failed to find leftClickCounter field");
                ex.printStackTrace();
            }
        }
    }

    @Subscribe
    public void onTick(EventTick event) {
        if (leftClickCounterField != null) {
            try {
                // Set leftClickCounter to 0 to remove hit delay
                leftClickCounterField.setInt(mc, 0);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }
}
