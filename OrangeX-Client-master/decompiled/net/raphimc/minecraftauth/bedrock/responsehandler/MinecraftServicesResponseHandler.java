package net.raphimc.minecraftauth.bedrock.responsehandler;

import java.io.IOException;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.lenni0451.commons.httpclient.HttpResponse;
import net.raphimc.minecraftauth.bedrock.exception.MinecraftServicesRequestException;
import net.raphimc.minecraftauth.util.http.responsehandler.JsonHttpResponseHandler;

public interface MinecraftServicesResponseHandler<R>
extends JsonHttpResponseHandler<R> {
    @Override
    default public void handleError(HttpResponse response, GsonObject json) throws IOException {
        MinecraftServicesRequestException rootException = null;
        Throwable currentException = null;
        GsonObject errorJson = json;
        do {
            if (!errorJson.hasString("namespace") || !errorJson.hasString("code") || !errorJson.hasString("message")) continue;
            MinecraftServicesRequestException exception = new MinecraftServicesRequestException(response, errorJson.getString("namespace"), errorJson.reqString("code"), errorJson.reqString("message"));
            if (rootException == null) {
                rootException = exception;
            } else {
                currentException.addSuppressed(exception);
            }
            currentException = exception;
        } while ((errorJson = errorJson.hasObject("innerError") ? errorJson.reqObject("innerError") : null) != null);
        if (rootException != null) {
            throw rootException;
        }
    }
}
