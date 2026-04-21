package cn.xiaozhou233.gson;

import cn.xiaozhou233.gson.Gson;
import cn.xiaozhou233.gson.TypeAdapter;
import cn.xiaozhou233.gson.reflect.TypeToken;

public interface TypeAdapterFactory {
    public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2);
}
