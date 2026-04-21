package cn.xiaozhou233.gson;

import cn.xiaozhou233.gson.JsonDeserializationContext;
import cn.xiaozhou233.gson.JsonElement;
import cn.xiaozhou233.gson.JsonParseException;
import java.lang.reflect.Type;

public interface JsonDeserializer<T> {
    public T deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException;
}
