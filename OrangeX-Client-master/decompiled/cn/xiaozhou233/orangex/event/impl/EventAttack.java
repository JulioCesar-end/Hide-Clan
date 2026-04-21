package cn.xiaozhou233.orangex.event.impl;

import cn.xiaozhou233.orangex.event.Cancellable;
import lombok.Generated;
import net.minecraft.entity.Entity;

public class EventAttack
extends Cancellable {
    private final Entity target;

    public EventAttack(Entity target) {
        this.target = target;
    }

    @Generated
    public Entity getTarget() {
        return this.target;
    }
}
