package net.raphimc.minecraftauth.java.request;

import cn.xiaozhou233.gson.JsonObject;
import java.io.IOException;
import java.net.MalformedURLException;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.lenni0451.commons.httpclient.HttpResponse;
import net.lenni0451.commons.httpclient.requests.impl.PostRequest;
import net.raphimc.minecraftauth.java.model.MinecraftToken;
import net.raphimc.minecraftauth.java.responsehandler.MinecraftServicesResponseHandler;
import net.raphimc.minecraftauth.util.http.content.JsonContent;
import net.raphimc.minecraftauth.xbl.model.XblXstsToken;

public class MinecraftLauncherLoginRequest
extends PostRequest
implements MinecraftServicesResponseHandler<MinecraftToken> {
    public MinecraftLauncherLoginRequest(XblXstsToken xstsToken) throws MalformedURLException {
        super("https://api.minecraftservices.com/launcher/login");
        JsonObject postData = new JsonObject();
        postData.addProperty("platform", "PC_LAUNCHER");
        postData.addProperty("xtoken", xstsToken.getAuthorizationHeader());
        this.setContent(new JsonContent(postData));
    }

    @Override
    public MinecraftToken handle(HttpResponse response, GsonObject json) throws IOException {
        return new MinecraftToken(System.currentTimeMillis() + (long)json.reqInt("expires_in") * 1000L, json.reqString("token_type"), json.reqString("access_token"));
    }
}
