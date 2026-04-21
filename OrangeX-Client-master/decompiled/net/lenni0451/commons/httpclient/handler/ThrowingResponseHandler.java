package net.lenni0451.commons.httpclient.handler;

import java.io.IOException;
import javax.annotation.Nonnull;
import net.lenni0451.commons.httpclient.HttpResponse;
import net.lenni0451.commons.httpclient.exceptions.HttpRequestException;
import net.lenni0451.commons.httpclient.handler.HttpResponseHandler;

public class ThrowingResponseHandler
implements HttpResponseHandler<HttpResponse> {
    @Override
    public HttpResponse handle(@Nonnull HttpResponse response) throws IOException {
        if (response.getStatusCode() >= 300) {
            throw new HttpRequestException(response);
        }
        return response;
    }
}
