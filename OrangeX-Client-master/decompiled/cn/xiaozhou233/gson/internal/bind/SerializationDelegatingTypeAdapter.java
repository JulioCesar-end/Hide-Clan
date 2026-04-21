package cn.xiaozhou233.gson.internal.bind;

import cn.xiaozhou233.gson.TypeAdapter;

public abstract class SerializationDelegatingTypeAdapter<T>
extends TypeAdapter<T> {
    public abstract TypeAdapter<T> getSerializationDelegate();
}
