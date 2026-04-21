package cn.xiaozhou233.orangex.event.impl;

import cn.xiaozhou233.orangex.event.Event;
import lombok.Generated;

public class EventRender3D
extends Event {
    private float partialTicks;

    @Generated
    public float getPartialTicks() {
        return this.partialTicks;
    }

    @Generated
    public EventRender3D(float partialTicks) {
        this.partialTicks = partialTicks;
    }
}
