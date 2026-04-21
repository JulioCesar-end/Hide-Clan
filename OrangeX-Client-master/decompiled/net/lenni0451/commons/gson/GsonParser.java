package net.lenni0451.commons.gson;

import cn.xiaozhou233.gson.JsonParser;
import cn.xiaozhou233.gson.stream.JsonReader;
import java.io.Reader;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonElement;

public final class GsonParser {
    public static GsonElement parse(String s) {
        return GsonElement.wrap(JsonParser.parseString(s));
    }

    public static GsonElement parse(Reader reader) {
        return GsonElement.wrap(JsonParser.parseReader(reader));
    }

    public static GsonElement parse(JsonReader reader) {
        return GsonElement.wrap(JsonParser.parseReader(reader));
    }

    @Generated
    private GsonParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
