package cn.xiaozhou233.orangex.event.impl;

import cn.xiaozhou233.orangex.event.Cancellable;
import lombok.Getter;
import net.minecraft.entity.Entity;

@Getter
public class EventAttack extends Cancellable {
    private final Entity target;

    public EventAttack(Entity target) {
        this.target = target;
    }
}
