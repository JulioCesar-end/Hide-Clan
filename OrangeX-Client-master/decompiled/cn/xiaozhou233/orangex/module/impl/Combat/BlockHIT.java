package cn.xiaozhou233.orangex.module.impl.Combat;

import cn.xiaozhou233.orangex.event.impl.EventAttack;
import cn.xiaozhou233.orangex.event.impl.EventLoop;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import net.minecraft.client.settings.KeyBinding;
import org.greenrobot.eventbus.Subscribe;

public class BlockHIT
extends Module {
    private final NumberValue cooldown = new NumberValue("Cooldown", "Cooldown in milliseconds", 100.0, 10.0, 500.0, 10.0);
    private final NumberValue holdTime = new NumberValue("Hold Time", "Time to hold right click in milliseconds", 50.0, 10.0, 500.0, 10.0);
    private long lastClickTime = 0L;
    private long blockStartTime = 0L;
    private boolean isBlocking = false;

    public BlockHIT() {
        super("BlockHIT", ModuleCategory.COMBAT);
        this.addValues(this.cooldown, this.holdTime);
    }

    @Subscribe
    public void onAttack(EventAttack event) {
        if (this.mc.thePlayer == null || this.mc.theWorld == null) {
            return;
        }
        long currentTime = System.currentTimeMillis();
        if ((double)(currentTime - this.lastClickTime) >= (Double)this.cooldown.getValue()) {
            this.startBlocking();
            this.lastClickTime = currentTime;
        }
    }

    @Subscribe
    public void onLoop(EventLoop event) {
        long currentTime;
        if (this.mc.thePlayer == null || this.mc.theWorld == null) {
            return;
        }
        if (this.isBlocking && (double)((currentTime = System.currentTimeMillis()) - this.blockStartTime) >= (Double)this.holdTime.getValue()) {
            this.stopBlocking();
        }
    }

    private void startBlocking() {
        int keyCode = this.mc.gameSettings.keyBindUseItem.getKeyCode();
        KeyBinding.setKeyBindState((int)keyCode, (boolean)true);
        KeyBinding.onTick((int)keyCode);
        this.isBlocking = true;
        this.blockStartTime = System.currentTimeMillis();
    }

    private void stopBlocking() {
        int keyCode = this.mc.gameSettings.keyBindUseItem.getKeyCode();
        KeyBinding.setKeyBindState((int)keyCode, (boolean)false);
        this.isBlocking = false;
    }

    @Override
    public void onDisable() {
        if (this.isBlocking) {
            this.stopBlocking();
        }
        super.onDisable();
    }
}
