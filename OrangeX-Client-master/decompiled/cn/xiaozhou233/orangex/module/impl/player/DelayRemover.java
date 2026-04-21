package cn.xiaozhou233.orangex.module.impl.player;

import cn.xiaozhou233.orangex.event.impl.EventLoop;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import org.greenrobot.eventbus.Subscribe;

public class DelayRemover
extends Module {
    private static Field leftClickCounterField;
    private static Field jumpTicksField;

    public DelayRemover() {
        super("DR", ModuleCategory.PLAYER);
    }

    @Subscribe
    public void onLoop(EventLoop event) {
        if (this.mc.thePlayer != null && this.mc.theWorld != null) {
            try {
                if (leftClickCounterField != null) {
                    leftClickCounterField.set(this.mc, 0);
                }
                if (jumpTicksField != null) {
                    jumpTicksField.setInt(this.mc.thePlayer, 0);
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static {
        try {
            leftClickCounterField = Minecraft.class.getDeclaredField("leftClickCounter");
            leftClickCounterField.setAccessible(true);
        }
        catch (NoSuchFieldException e) {
            try {
                leftClickCounterField = Minecraft.class.getDeclaredField("field_71429_W");
                leftClickCounterField.setAccessible(true);
            }
            catch (NoSuchFieldException ex) {
                ex.printStackTrace();
            }
        }
        try {
            jumpTicksField = EntityLivingBase.class.getDeclaredField("jumpTicks");
            jumpTicksField.setAccessible(true);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
