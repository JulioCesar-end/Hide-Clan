package net.raphimc.minecraftauth.extra.realms.request;

import java.io.IOException;
import java.net.MalformedURLException;
import net.lenni0451.commons.httpclient.HttpResponse;
import net.lenni0451.commons.httpclient.constants.ContentTypes;
import net.lenni0451.commons.httpclient.exceptions.HttpRequestException;
import net.lenni0451.commons.httpclient.handler.HttpResponseHandler;
import net.lenni0451.commons.httpclient.requests.impl.GetRequest;

public class RealmsClientCompatibleRequest
extends GetRequest
implements HttpResponseHandler<String> {
    public RealmsClientCompatibleRequest(String host) throws MalformedURLException {
        super("https://" + host + "/mco/client/compatible");
        this.setHeader("Accept", ContentTypes.TEXT_PLAIN.getMimeType());
    }

    @Override
    public String handle(HttpResponse response) throws IOException {
        if (response.getStatusCode() >= 300) {
            throw new HttpRequestException(response);
        }
        return response.getContent().getAsString();
    }
}
