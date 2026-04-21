package cn.xiaozhou233.orangex.event.impl;

import cn.xiaozhou233.orangex.event.Cancellable;
import lombok.Generated;
import net.minecraft.network.Packet;

public class EventPacketSend
extends Cancellable {
    private Packet packet;

    @Generated
    public Packet getPacket() {
        return this.packet;
    }

    @Generated
    public EventPacketSend(Packet packet) {
        this.packet = packet;
    }
}
