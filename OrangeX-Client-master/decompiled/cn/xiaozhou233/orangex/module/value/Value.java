package cn.xiaozhou233.orangex.module.value;

import cn.xiaozhou233.gson.Gson;
import cn.xiaozhou233.gson.JsonElement;
import cn.xiaozhou233.gson.JsonSyntaxException;
import lombok.Generated;

public abstract class Value<T> {
    private static final Gson gson = new Gson();
    private final String name;
    private final String description;
    private T value;

    public Value(String name, String description, T defaultValue) {
        this.name = name;
        this.description = description;
        this.value = defaultValue;
    }

    public void fromJson(JsonElement element) {
        try {
            this.setValue(gson.fromJson(element, this.getValueClass()));
        }
        catch (JsonSyntaxException e) {
            System.out.println("Failed to parse json for value " + this.name);
            e.printStackTrace();
        }
    }

    public abstract Class<T> getValueClass();

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public T getValue() {
        return this.value;
    }

    @Generated
    public void setValue(T value) {
        this.value = value;
    }
}
