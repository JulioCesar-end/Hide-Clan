package cn.xiaozhou233.orangex.event.impl;

import cn.xiaozhou233.orangex.event.Cancellable;
import lombok.Generated;
import net.minecraft.entity.Entity;

public class EventRenderNametag
extends Cancellable {
    private final Entity entity;

    public EventRenderNametag(Entity entity) {
        this.entity = entity;
    }

    @Generated
    public Entity getEntity() {
        return this.entity;
    }
}
