package net.raphimc.minecraftauth.extra.realms.responsehandler;

import java.io.IOException;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.lenni0451.commons.httpclient.HttpResponse;
import net.raphimc.minecraftauth.extra.realms.exception.RealmsRequestException;
import net.raphimc.minecraftauth.util.http.responsehandler.JsonHttpResponseHandler;

public interface RealmsResponseHandler<R>
extends JsonHttpResponseHandler<R> {
    @Override
    default public void handleError(HttpResponse response, GsonObject json) throws IOException {
        if (json.hasNumber("errorCode") && json.hasString("errorMsg")) {
            throw new RealmsRequestException(response, json.reqInt("errorCode"), json.reqString("errorMsg"));
        }
    }
}
