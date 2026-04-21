package net.raphimc.minecraftauth.xbl.model;

import cn.xiaozhou233.gson.JsonObject;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.raphimc.minecraftauth.util.Expirable;

public final class XblDeviceToken
implements Expirable {
    private final long expireTimeMs;
    private final String token;
    private final String deviceId;

    public static XblDeviceToken fromJson(JsonObject json) {
        return XblDeviceToken.fromJson(new GsonObject(json));
    }

    public static XblDeviceToken fromJson(GsonObject json) {
        return new XblDeviceToken(json.reqLong("expireTimeMs"), json.reqString("token"), json.reqString("deviceId"));
    }

    public static JsonObject toJson(XblDeviceToken deviceToken) {
        JsonObject json = new JsonObject();
        json.addProperty("_saveVersion", 1);
        json.addProperty("expireTimeMs", deviceToken.expireTimeMs);
        json.addProperty("token", deviceToken.token);
        json.addProperty("deviceId", deviceToken.deviceId);
        return json;
    }

    @Generated
    public XblDeviceToken(long expireTimeMs, String token, String deviceId) {
        this.expireTimeMs = expireTimeMs;
        this.token = token;
        this.deviceId = deviceId;
    }

    @Override
    @Generated
    public long getExpireTimeMs() {
        return this.expireTimeMs;
    }

    @Generated
    public String getToken() {
        return this.token;
    }

    @Generated
    public String getDeviceId() {
        return this.deviceId;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof XblDeviceToken)) {
            return false;
        }
        XblDeviceToken other = (XblDeviceToken)o;
        if (this.getExpireTimeMs() != other.getExpireTimeMs()) {
            return false;
        }
        String this$token = this.getToken();
        String other$token = other.getToken();
        if (this$token == null ? other$token != null : !this$token.equals(other$token)) {
            return false;
        }
        String this$deviceId = this.getDeviceId();
        String other$deviceId = other.getDeviceId();
        return !(this$deviceId == null ? other$deviceId != null : !this$deviceId.equals(other$deviceId));
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $expireTimeMs = this.getExpireTimeMs();
        result = result * 59 + (int)($expireTimeMs >>> 32 ^ $expireTimeMs);
        String $token = this.getToken();
        result = result * 59 + ($token == null ? 43 : $token.hashCode());
        String $deviceId = this.getDeviceId();
        result = result * 59 + ($deviceId == null ? 43 : $deviceId.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "XblDeviceToken(expireTimeMs=" + this.getExpireTimeMs() + ", token=" + this.getToken() + ", deviceId=" + this.getDeviceId() + ")";
    }
}
