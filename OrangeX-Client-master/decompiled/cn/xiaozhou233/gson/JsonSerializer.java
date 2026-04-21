package cn.xiaozhou233.gson;

import cn.xiaozhou233.gson.JsonElement;
import cn.xiaozhou233.gson.JsonSerializationContext;
import java.lang.reflect.Type;

public interface JsonSerializer<T> {
    public JsonElement serialize(T var1, Type var2, JsonSerializationContext var3);
}
