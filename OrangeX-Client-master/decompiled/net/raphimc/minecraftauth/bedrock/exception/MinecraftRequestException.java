package net.raphimc.minecraftauth.bedrock.exception;

import net.lenni0451.commons.httpclient.HttpResponse;
import net.raphimc.minecraftauth.util.http.exception.ApiHttpRequestException;

public class MinecraftRequestException
extends ApiHttpRequestException {
    public MinecraftRequestException(HttpResponse response, String error, String errorMessage) {
        super(response, error, errorMessage);
    }
}
