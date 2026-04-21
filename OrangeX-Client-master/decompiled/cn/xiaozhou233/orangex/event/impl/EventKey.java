package cn.xiaozhou233.orangex.event.impl;

import lombok.Generated;

public class EventKey {
    private final int key;
    private final boolean pressed;

    @Generated
    public int getKey() {
        return this.key;
    }

    @Generated
    public boolean isPressed() {
        return this.pressed;
    }

    @Generated
    public EventKey(int key, boolean pressed) {
        this.key = key;
        this.pressed = pressed;
    }
}
