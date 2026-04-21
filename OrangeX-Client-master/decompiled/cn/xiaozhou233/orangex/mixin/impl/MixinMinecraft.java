package cn.xiaozhou233.orangex.mixin.impl;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventKey;
import cn.xiaozhou233.orangex.event.impl.EventLoop;
import cn.xiaozhou233.orangex.event.impl.EventTick;
import cn.xiaozhou233.orangex.event.impl.EventWorldLoad;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Local;
import cn.yapeteam.ymixin.annotations.Mixin;
import cn.yapeteam.ymixin.annotations.Target;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

@Mixin(value=Minecraft.class)
public class MixinMinecraft {
    int i = 0;

    @Inject(method="runGameLoop", desc="()V", target=@Target(value="HEAD"))
    private void onLoop() {
        OrangeX.getInstance().getEventBus().post(new EventLoop());
    }

    @Inject(method="runTick", desc="()V", target=@Target(value="HEAD"))
    public void onTick() {
        OrangeX.getInstance().getEventBus().post(new EventTick());
    }

    @Inject(method="shutdownMinecraftApplet", desc="()V", target=@Target(value="HEAD"))
    public void onShutdown() {
        OrangeX.getInstance().stop();
    }

    @Inject(method="runTick", desc="()V", target=@Target(value="INVOKESTATIC", target="org/lwjgl/input/Keyboard.getEventKeyState()Z", shift=Target.Shift.AFTER))
    public void onKey(@Local(source="key", index=1) int key) {
        if (Minecraft.getMinecraft().currentScreen == null) {
            OrangeX.getInstance().getEventBus().post(new EventKey(key, Keyboard.getEventKeyState()));
        }
    }

    @Inject(method="runTick", desc="()V", target=@Target(value="INVOKESTATIC", target="org/lwjgl/input/Mouse.getEventButtonState()Z", shift=Target.Shift.AFTER))
    public void onMouseClick(@Local(source="i", index=1) int button) {
        if (Minecraft.getMinecraft().currentScreen == null) {
            OrangeX.getInstance().getEventBus().post(new EventKey(button - 100, Mouse.getEventButtonState()));
        }
    }

    @Inject(method="loadWorld", desc="(Lnet/minecraft/client/multiplayer/WorldClient;Ljava/lang/String;)V", target=@Target(value="HEAD"))
    public void onLoadWorld() {
        OrangeX.getInstance().getEventBus().post(new EventWorldLoad());
    }
}
