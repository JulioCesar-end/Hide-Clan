package cn.xiaozhou233.orangex.module.value;

import cn.xiaozhou233.orangex.module.value.Value;

public class StringValue
extends Value<String> {
    public StringValue(String name, String description, String value) {
        super(name, description, value);
    }

    @Override
    public Class<String> getValueClass() {
        return String.class;
    }
}
