package cn.xiaozhou233.orangex.module.impl.player;

import cn.xiaozhou233.orangex.event.impl.EventLoop;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import org.greenrobot.eventbus.Subscribe;

public class HandDrop
extends Module {
    private final NumberValue delay = new NumberValue("Delay", "Delay in ms", 100.0, 0.0, 1000.0, 10.0);
    private long lastDrop = 0L;

    public HandDrop() {
        super("HD", ModuleCategory.PLAYER);
        this.addValues(this.delay);
    }

    @Subscribe
    public void onEventLoop(EventLoop event) {
        if (this.mc.thePlayer == null || this.mc.theWorld == null) {
            return;
        }
        if (this.mc.thePlayer.getHeldItem() != null && System.currentTimeMillis() - this.lastDrop >= ((Double)this.delay.getValue()).longValue()) {
            this.mc.thePlayer.dropOneItem(true);
            this.lastDrop = System.currentTimeMillis();
        }
    }
}
