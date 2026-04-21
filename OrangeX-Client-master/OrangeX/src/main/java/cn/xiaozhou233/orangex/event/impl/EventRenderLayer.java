package cn.xiaozhou233.orangex.event.impl;

import cn.xiaozhou233.orangex.event.Cancellable;
import lombok.Getter;
import net.minecraft.entity.EntityLivingBase;

@Getter
public class EventRenderLayer extends Cancellable {
    private final EntityLivingBase entity;
    private final String layerType;

    public EventRenderLayer(EntityLivingBase entity, String layerType) {
        this.entity = entity;
        this.layerType = layerType;
    }
}