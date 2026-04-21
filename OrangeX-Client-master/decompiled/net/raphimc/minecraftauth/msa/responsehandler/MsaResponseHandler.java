package net.raphimc.minecraftauth.msa.responsehandler;

import java.io.IOException;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.lenni0451.commons.httpclient.HttpResponse;
import net.raphimc.minecraftauth.msa.exception.MsaRequestException;
import net.raphimc.minecraftauth.util.http.responsehandler.JsonHttpResponseHandler;

public interface MsaResponseHandler<R>
extends JsonHttpResponseHandler<R> {
    @Override
    default public void handleError(HttpResponse response, GsonObject json) throws IOException {
        if (json.hasString("error") && json.hasString("error_description")) {
            throw new MsaRequestException(response, json.reqString("error"), json.reqString("error_description"));
        }
    }
}
