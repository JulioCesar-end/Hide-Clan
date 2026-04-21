package cn.xiaozhou233.gson;

import cn.xiaozhou233.gson.stream.JsonReader;
import java.io.IOException;

public interface ToNumberStrategy {
    public Number readNumber(JsonReader var1) throws IOException;
}
