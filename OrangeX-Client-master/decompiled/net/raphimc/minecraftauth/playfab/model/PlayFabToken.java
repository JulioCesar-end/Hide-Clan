package net.raphimc.minecraftauth.playfab.model;

import cn.xiaozhou233.gson.JsonObject;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.raphimc.minecraftauth.util.Expirable;

public final class PlayFabToken
implements Expirable {
    private final long expireTimeMs;
    private final String entityId;
    private final String entityToken;
    private final String playFabId;
    private final String sessionTicket;

    public static PlayFabToken fromJson(JsonObject json) {
        return PlayFabToken.fromJson(new GsonObject(json));
    }

    public static PlayFabToken fromJson(GsonObject json) {
        return new PlayFabToken(json.reqLong("expireTimeMs"), json.reqString("entityId"), json.reqString("entityToken"), json.reqString("playFabId"), json.reqString("sessionTicket"));
    }

    public static JsonObject toJson(PlayFabToken token) {
        JsonObject json = new JsonObject();
        json.addProperty("_saveVersion", 1);
        json.addProperty("expireTimeMs", token.expireTimeMs);
        json.addProperty("entityId", token.entityId);
        json.addProperty("entityToken", token.entityToken);
        json.addProperty("playFabId", token.playFabId);
        json.addProperty("sessionTicket", token.sessionTicket);
        return json;
    }

    @Generated
    public PlayFabToken(long expireTimeMs, String entityId, String entityToken, String playFabId, String sessionTicket) {
        this.expireTimeMs = expireTimeMs;
        this.entityId = entityId;
        this.entityToken = entityToken;
        this.playFabId = playFabId;
        this.sessionTicket = sessionTicket;
    }

    @Override
    @Generated
    public long getExpireTimeMs() {
        return this.expireTimeMs;
    }

    @Generated
    public String getEntityId() {
        return this.entityId;
    }

    @Generated
    public String getEntityToken() {
        return this.entityToken;
    }

    @Generated
    public String getPlayFabId() {
        return this.playFabId;
    }

    @Generated
    public String getSessionTicket() {
        return this.sessionTicket;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayFabToken)) {
            return false;
        }
        PlayFabToken other = (PlayFabToken)o;
        if (this.getExpireTimeMs() != other.getExpireTimeMs()) {
            return false;
        }
        String this$entityId = this.getEntityId();
        String other$entityId = other.getEntityId();
        if (this$entityId == null ? other$entityId != null : !this$entityId.equals(other$entityId)) {
            return false;
        }
        String this$entityToken = this.getEntityToken();
        String other$entityToken = other.getEntityToken();
        if (this$entityToken == null ? other$entityToken != null : !this$entityToken.equals(other$entityToken)) {
            return false;
        }
        String this$playFabId = this.getPlayFabId();
        String other$playFabId = other.getPlayFabId();
        if (this$playFabId == null ? other$playFabId != null : !this$playFabId.equals(other$playFabId)) {
            return false;
        }
        String this$sessionTicket = this.getSessionTicket();
        String other$sessionTicket = other.getSessionTicket();
        return !(this$sessionTicket == null ? other$sessionTicket != null : !this$sessionTicket.equals(other$sessionTicket));
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $expireTimeMs = this.getExpireTimeMs();
        result = result * 59 + (int)($expireTimeMs >>> 32 ^ $expireTimeMs);
        String $entityId = this.getEntityId();
        result = result * 59 + ($entityId == null ? 43 : $entityId.hashCode());
        String $entityToken = this.getEntityToken();
        result = result * 59 + ($entityToken == null ? 43 : $entityToken.hashCode());
        String $playFabId = this.getPlayFabId();
        result = result * 59 + ($playFabId == null ? 43 : $playFabId.hashCode());
        String $sessionTicket = this.getSessionTicket();
        result = result * 59 + ($sessionTicket == null ? 43 : $sessionTicket.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "PlayFabToken(expireTimeMs=" + this.getExpireTimeMs() + ", entityId=" + this.getEntityId() + ", entityToken=" + this.getEntityToken() + ", playFabId=" + this.getPlayFabId() + ", sessionTicket=" + this.getSessionTicket() + ")";
    }
}
