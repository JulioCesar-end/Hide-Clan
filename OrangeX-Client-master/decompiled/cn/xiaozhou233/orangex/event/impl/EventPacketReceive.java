package cn.xiaozhou233.orangex.event.impl;

import cn.xiaozhou233.orangex.event.Cancellable;
import lombok.Generated;
import net.minecraft.network.Packet;

public class EventPacketReceive
extends Cancellable {
    private Packet packet;

    @Generated
    public Packet getPacket() {
        return this.packet;
    }

    @Generated
    public EventPacketReceive(Packet packet) {
        this.packet = packet;
    }
}
