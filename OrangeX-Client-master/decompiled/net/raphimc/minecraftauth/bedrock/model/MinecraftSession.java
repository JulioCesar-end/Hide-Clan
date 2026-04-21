package net.raphimc.minecraftauth.bedrock.model;

import cn.xiaozhou233.gson.JsonObject;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.raphimc.minecraftauth.util.Expirable;

public final class MinecraftSession
implements Expirable {
    private final long expireTimeMs;
    private final String authorizationHeader;

    public static MinecraftSession fromJson(JsonObject json) {
        return MinecraftSession.fromJson(new GsonObject(json));
    }

    public static MinecraftSession fromJson(GsonObject json) {
        return new MinecraftSession(json.reqLong("expireTimeMs"), json.reqString("authorizationHeader"));
    }

    public static JsonObject toJson(MinecraftSession session) {
        JsonObject json = new JsonObject();
        json.addProperty("_saveVersion", 1);
        json.addProperty("expireTimeMs", session.expireTimeMs);
        json.addProperty("authorizationHeader", session.authorizationHeader);
        return json;
    }

    @Generated
    public MinecraftSession(long expireTimeMs, String authorizationHeader) {
        this.expireTimeMs = expireTimeMs;
        this.authorizationHeader = authorizationHeader;
    }

    @Override
    @Generated
    public long getExpireTimeMs() {
        return this.expireTimeMs;
    }

    @Generated
    public String getAuthorizationHeader() {
        return this.authorizationHeader;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MinecraftSession)) {
            return false;
        }
        MinecraftSession other = (MinecraftSession)o;
        if (this.getExpireTimeMs() != other.getExpireTimeMs()) {
            return false;
        }
        String this$authorizationHeader = this.getAuthorizationHeader();
        String other$authorizationHeader = other.getAuthorizationHeader();
        return !(this$authorizationHeader == null ? other$authorizationHeader != null : !this$authorizationHeader.equals(other$authorizationHeader));
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $expireTimeMs = this.getExpireTimeMs();
        result = result * 59 + (int)($expireTimeMs >>> 32 ^ $expireTimeMs);
        String $authorizationHeader = this.getAuthorizationHeader();
        result = result * 59 + ($authorizationHeader == null ? 43 : $authorizationHeader.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "MinecraftSession(expireTimeMs=" + this.getExpireTimeMs() + ", authorizationHeader=" + this.getAuthorizationHeader() + ")";
    }
}
