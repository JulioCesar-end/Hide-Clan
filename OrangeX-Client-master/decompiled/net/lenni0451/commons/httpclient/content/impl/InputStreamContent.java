package net.lenni0451.commons.httpclient.content.impl;

import java.io.InputStream;
import javax.annotation.Nonnull;
import net.lenni0451.commons.httpclient.content.HttpContent;
import net.lenni0451.commons.httpclient.model.ContentType;

public class InputStreamContent
extends HttpContent {
    private final InputStream inputStream;
    private final int contentLength;

    public InputStreamContent(ContentType contentType, InputStream inputStream, int contentLength) {
        super(contentType);
        this.inputStream = inputStream;
        this.contentLength = contentLength;
    }

    @Override
    public boolean canBeStreamedMultipleTimes() {
        return false;
    }

    @Override
    public int getLength() {
        return this.contentLength;
    }

    @Override
    @Nonnull
    protected InputStream compute() {
        return this.inputStream;
    }
}
