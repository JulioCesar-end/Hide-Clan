package net.lenni0451.commons.gson.elements;

import cn.xiaozhou233.gson.JsonPrimitive;
import net.lenni0451.commons.gson.elements.GsonElement;

public class GsonPrimitive
extends GsonElement {
    private final JsonPrimitive primitive;

    public GsonPrimitive(String s) {
        this(new JsonPrimitive(s));
    }

    public GsonPrimitive(boolean b) {
        this(new JsonPrimitive(b));
    }

    public GsonPrimitive(Number n) {
        this(new JsonPrimitive(n));
    }

    public GsonPrimitive(JsonPrimitive primitive) {
        super(primitive);
        this.primitive = primitive;
    }

    public JsonPrimitive getJsonPrimitive() {
        return this.primitive;
    }

    public boolean isBoolean() {
        return this.primitive.isBoolean();
    }

    public boolean isNumber() {
        return this.primitive.isNumber();
    }

    public boolean isString() {
        return this.primitive.isString();
    }
}
