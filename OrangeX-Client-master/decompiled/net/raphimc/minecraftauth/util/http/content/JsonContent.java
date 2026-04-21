package net.raphimc.minecraftauth.util.http.content;

import cn.xiaozhou233.gson.JsonObject;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.lenni0451.commons.httpclient.constants.ContentTypes;
import net.lenni0451.commons.httpclient.content.impl.StringContent;

public class JsonContent
extends StringContent {
    public JsonContent(GsonObject json) {
        this(json.getJsonObject());
    }

    public JsonContent(JsonObject json) {
        super(ContentTypes.APPLICATION_JSON, json.toString());
    }
}
