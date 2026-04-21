package net.raphimc.minecraftauth.msa.exception;

import net.lenni0451.commons.httpclient.HttpResponse;
import net.raphimc.minecraftauth.util.http.exception.ApiHttpRequestException;

public class MsaRequestException
extends ApiHttpRequestException {
    public MsaRequestException(HttpResponse response, String error, String errorMessage) {
        super(response, error, errorMessage);
    }
}
