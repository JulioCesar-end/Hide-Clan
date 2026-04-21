package net.raphimc.minecraftauth.xbl.model;

import cn.xiaozhou233.gson.JsonObject;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.raphimc.minecraftauth.util.Expirable;

public final class XblTitleToken
implements Expirable {
    private final long expireTimeMs;
    private final String token;
    private final String titleId;

    public static XblTitleToken fromJson(JsonObject json) {
        return XblTitleToken.fromJson(new GsonObject(json));
    }

    public static XblTitleToken fromJson(GsonObject json) {
        return new XblTitleToken(json.reqLong("expireTimeMs"), json.reqString("token"), json.reqString("titleId"));
    }

    public static JsonObject toJson(XblTitleToken titleToken) {
        JsonObject json = new JsonObject();
        json.addProperty("_saveVersion", 1);
        json.addProperty("expireTimeMs", titleToken.expireTimeMs);
        json.addProperty("token", titleToken.token);
        json.addProperty("titleId", titleToken.titleId);
        return json;
    }

    @Generated
    public XblTitleToken(long expireTimeMs, String token, String titleId) {
        this.expireTimeMs = expireTimeMs;
        this.token = token;
        this.titleId = titleId;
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
    public String getTitleId() {
        return this.titleId;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof XblTitleToken)) {
            return false;
        }
        XblTitleToken other = (XblTitleToken)o;
        if (this.getExpireTimeMs() != other.getExpireTimeMs()) {
            return false;
        }
        String this$token = this.getToken();
        String other$token = other.getToken();
        if (this$token == null ? other$token != null : !this$token.equals(other$token)) {
            return false;
        }
        String this$titleId = this.getTitleId();
        String other$titleId = other.getTitleId();
        return !(this$titleId == null ? other$titleId != null : !this$titleId.equals(other$titleId));
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $expireTimeMs = this.getExpireTimeMs();
        result = result * 59 + (int)($expireTimeMs >>> 32 ^ $expireTimeMs);
        String $token = this.getToken();
        result = result * 59 + ($token == null ? 43 : $token.hashCode());
        String $titleId = this.getTitleId();
        result = result * 59 + ($titleId == null ? 43 : $titleId.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "XblTitleToken(expireTimeMs=" + this.getExpireTimeMs() + ", token=" + this.getToken() + ", titleId=" + this.getTitleId() + ")";
    }
}
