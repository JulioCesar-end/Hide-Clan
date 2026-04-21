package cn.xiaozhou233.orangex.event.impl;

import cn.xiaozhou233.orangex.event.Cancellable;
import lombok.Getter;
import net.minecraft.entity.Entity;

@Getter
public class EventRenderNametag extends Cancellable {
    private final Entity entity;

    public EventRenderNametag(Entity entity) {
        this.entity = entity;
    }
}
