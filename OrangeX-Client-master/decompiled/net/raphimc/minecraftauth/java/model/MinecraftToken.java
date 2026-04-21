package net.raphimc.minecraftauth.java.model;

import cn.xiaozhou233.gson.JsonObject;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.raphimc.minecraftauth.util.Expirable;

public final class MinecraftToken
implements Expirable {
    private final long expireTimeMs;
    private final String type;
    private final String token;

    public static MinecraftToken fromJson(JsonObject json) {
        return MinecraftToken.fromJson(new GsonObject(json));
    }

    public static MinecraftToken fromJson(GsonObject json) {
        return new MinecraftToken(json.reqLong("expireTimeMs"), json.reqString("type"), json.reqString("token"));
    }

    public static JsonObject toJson(MinecraftToken token) {
        JsonObject json = new JsonObject();
        json.addProperty("_saveVersion", 1);
        json.addProperty("expireTimeMs", token.expireTimeMs);
        json.addProperty("type", token.type);
        json.addProperty("token", token.token);
        return json;
    }

    public String getAuthorizationHeader() {
        return this.type + ' ' + this.token;
    }

    @Generated
    public MinecraftToken(long expireTimeMs, String type, String token) {
        this.expireTimeMs = expireTimeMs;
        this.type = type;
        this.token = token;
    }

    @Override
    @Generated
    public long getExpireTimeMs() {
        return this.expireTimeMs;
    }

    @Generated
    public String getType() {
        return this.type;
    }

    @Generated
    public String getToken() {
        return this.token;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MinecraftToken)) {
            return false;
        }
        MinecraftToken other = (MinecraftToken)o;
        if (this.getExpireTimeMs() != other.getExpireTimeMs()) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        String this$token = this.getToken();
        String other$token = other.getToken();
        return !(this$token == null ? other$token != null : !this$token.equals(other$token));
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $expireTimeMs = this.getExpireTimeMs();
        result = result * 59 + (int)($expireTimeMs >>> 32 ^ $expireTimeMs);
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        String $token = this.getToken();
        result = result * 59 + ($token == null ? 43 : $token.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "MinecraftToken(expireTimeMs=" + this.getExpireTimeMs() + ", type=" + this.getType() + ", token=" + this.getToken() + ")";
    }
}
