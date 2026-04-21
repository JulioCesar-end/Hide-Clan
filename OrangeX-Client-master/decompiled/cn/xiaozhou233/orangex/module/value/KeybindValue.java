package cn.xiaozhou233.orangex.module.value;

import cn.xiaozhou233.orangex.module.value.Value;

public class KeybindValue
extends Value<Integer> {
    public KeybindValue(String name, String description, Integer defaultValue) {
        super(name, description, defaultValue);
    }

    public void setKey(int key) {
        this.setValue(key);
    }

    @Override
    public Class<Integer> getValueClass() {
        return Integer.class;
    }
}
