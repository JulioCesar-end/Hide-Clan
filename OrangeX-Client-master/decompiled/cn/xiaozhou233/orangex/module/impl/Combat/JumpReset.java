package cn.xiaozhou233.orangex.module.impl.Combat;

import cn.xiaozhou233.orangex.event.impl.EventPacketReceive;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.BooleanValue;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import java.util.Random;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import org.greenrobot.eventbus.Subscribe;

public class JumpReset
extends Module {
    private final NumberValue accuracy = new NumberValue("Accuracy", "Jump reset accuracy percentage", 100.0, 0.0, 100.0, 1.0);
    private final BooleanValue onlyGround = new BooleanValue("Only Ground", "Only jump if on ground", false);
    private final Random random = new Random();

    public JumpReset() {
        super("JumpReset", ModuleCategory.COMBAT);
        this.addValues(this.accuracy, this.onlyGround);
    }

    @Subscribe
    public void onPacket(EventPacketReceive e) {
        S12PacketEntityVelocity packet;
        if (this.mc.thePlayer == null) {
            return;
        }
        if (e.getPacket() instanceof S12PacketEntityVelocity && (packet = (S12PacketEntityVelocity)e.getPacket()).getEntityID() == this.mc.thePlayer.getEntityId()) {
            if (((Boolean)this.onlyGround.getValue()).booleanValue() && !this.mc.thePlayer.onGround) {
                return;
            }
            if (this.random.nextDouble() * 100.0 <= (Double)this.accuracy.getValue()) {
                this.mc.thePlayer.jump();
            }
        }
    }
}
