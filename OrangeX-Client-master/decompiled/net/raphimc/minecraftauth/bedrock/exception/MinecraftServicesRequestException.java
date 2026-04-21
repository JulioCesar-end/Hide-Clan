package net.raphimc.minecraftauth.bedrock.exception;

import lombok.Generated;
import net.lenni0451.commons.httpclient.HttpResponse;
import net.raphimc.minecraftauth.util.http.exception.ApiHttpRequestException;

public class MinecraftServicesRequestException
extends ApiHttpRequestException {
    private final String namespace;

    public MinecraftServicesRequestException(HttpResponse response, String namespace, String error, String errorMessage) {
        super(response, error, errorMessage);
        this.namespace = namespace;
    }

    @Generated
    public String getNamespace() {
        return this.namespace;
    }
}
