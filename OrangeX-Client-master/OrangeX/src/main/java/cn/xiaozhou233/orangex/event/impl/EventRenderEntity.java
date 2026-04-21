package cn.xiaozhou233.orangex.event.impl;

import cn.xiaozhou233.orangex.event.Cancellable;
import lombok.Getter;
import net.minecraft.entity.Entity;

@Getter
public class EventRenderEntity extends Cancellable {
    private final Entity entity;
    private final double x, y, z;
    private final float entityYaw, partialTicks;

    public EventRenderEntity(Entity entity, double x, double y, double z, float entityYaw, float partialTicks) {
        this.entity = entity;
        this.x = x;
        this.y = y;
        this.z = z;
        this.entityYaw = entityYaw;
        this.partialTicks = partialTicks;
    }
}