package net.lenni0451.commons.httpclient.utils;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import lombok.Generated;

public final class URLCoder {
    public static String encode(String s) {
        return URLCoder.encode(s, StandardCharsets.UTF_8);
    }

    public static String encode(String s, Charset charset) {
        return URLEncoder.encode(s, charset.name());
    }

    public static String decode(String s) {
        return URLCoder.decode(s, StandardCharsets.UTF_8);
    }

    public static String decode(String s, Charset charset) {
        return URLDecoder.decode(s, charset.name());
    }

    @Generated
    private URLCoder() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
