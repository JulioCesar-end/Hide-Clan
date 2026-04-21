package cn.xiaozhou233.gson;

import cn.xiaozhou233.gson.JsonElement;
import cn.xiaozhou233.gson.JsonParseException;
import java.lang.reflect.Type;

public interface JsonDeserializationContext {
    public <T> T deserialize(JsonElement var1, Type var2) throws JsonParseException;
}
