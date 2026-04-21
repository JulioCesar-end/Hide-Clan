package net.raphimc.minecraftauth.java.exception;

import net.lenni0451.commons.httpclient.HttpResponse;
import net.raphimc.minecraftauth.util.http.exception.ApiHttpRequestException;

public class MinecraftServicesRequestException
extends ApiHttpRequestException {
    public MinecraftServicesRequestException(HttpResponse response, String error, String errorMessage) {
        super(response, error, errorMessage);
    }
}
