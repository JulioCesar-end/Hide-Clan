package net.raphimc.minecraftauth.bedrock.responsehandler;

import java.io.IOException;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.lenni0451.commons.httpclient.HttpResponse;
import net.raphimc.minecraftauth.bedrock.exception.MinecraftRequestException;
import net.raphimc.minecraftauth.util.http.exception.InformativeHttpRequestException;
import net.raphimc.minecraftauth.util.http.responsehandler.JsonHttpResponseHandler;

public interface MinecraftResponseHandler<R>
extends JsonHttpResponseHandler<R> {
    @Override
    default public void handleError(HttpResponse response, GsonObject json) throws IOException {
        if (json.hasString("error") && json.hasString("errorMessage")) {
            throw new MinecraftRequestException(response, json.reqString("error"), json.reqString("errorMessage"));
        }
        if (json.hasString("errorMessage")) {
            throw new InformativeHttpRequestException(response, json.reqString("errorMessage"));
        }
    }
}
