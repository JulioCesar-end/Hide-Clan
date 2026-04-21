package net.raphimc.minecraftauth.extra.realms.model;

import cn.xiaozhou233.gson.JsonObject;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.raphimc.minecraftauth.util.StringUtil;

public final class RealmsServer {
    private final long id;
    private final String name;
    private final String motd;
    private final String ownerName;
    private final String ownerUid;
    private final String state;
    private final boolean expired;
    private final int daysLeft;
    private final String worldType;
    private final int maxPlayers;
    private final boolean compatible;
    private final String activeVersion;
    private final JsonObject rawResponse;

    public static RealmsServer fromApiJson(GsonObject json) {
        return new RealmsServer(json.getLong("id", -1L), StringUtil.emptyToNull(json.getString("name", null)), StringUtil.emptyToNull(json.getString("motd", null)), StringUtil.emptyToNull(json.getString("owner", null)), StringUtil.emptyToNull(json.getString("ownerUUID", null)), json.getString("state", "CLOSED"), json.getBoolean("expired", false), json.getInt("daysLeft", 0), json.getString("worldType", "NORMAL"), json.getInt("maxPlayers", 0), json.getString("compatibility", "COMPATIBLE").equals("COMPATIBLE"), StringUtil.emptyToNull(json.getString("activeVersion", null)), json.getJsonObject());
    }

    public String getNameOr(String fallback) {
        return this.name == null ? fallback : this.name;
    }

    public String getMotdOr(String fallback) {
        return this.motd == null ? fallback : this.motd;
    }

    public String getOwnerNameOr(String fallback) {
        return this.ownerName == null ? fallback : this.ownerName;
    }

    public String getOwnerUidOr(String fallback) {
        return this.ownerUid == null ? fallback : this.ownerUid;
    }

    public String getActiveVersionOr(String fallback) {
        return this.activeVersion == null ? fallback : this.activeVersion;
    }

    @Generated
    public RealmsServer(long id, String name, String motd, String ownerName, String ownerUid, String state, boolean expired, int daysLeft, String worldType, int maxPlayers, boolean compatible, String activeVersion, JsonObject rawResponse) {
        this.id = id;
        this.name = name;
        this.motd = motd;
        this.ownerName = ownerName;
        this.ownerUid = ownerUid;
        this.state = state;
        this.expired = expired;
        this.daysLeft = daysLeft;
        this.worldType = worldType;
        this.maxPlayers = maxPlayers;
        this.compatible = compatible;
        this.activeVersion = activeVersion;
        this.rawResponse = rawResponse;
    }

    @Generated
    public long getId() {
        return this.id;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getMotd() {
        return this.motd;
    }

    @Generated
    public String getOwnerName() {
        return this.ownerName;
    }

    @Generated
    public String getOwnerUid() {
        return this.ownerUid;
    }

    @Generated
    public String getState() {
        return this.state;
    }

    @Generated
    public boolean isExpired() {
        return this.expired;
    }

    @Generated
    public int getDaysLeft() {
        return this.daysLeft;
    }

    @Generated
    public String getWorldType() {
        return this.worldType;
    }

    @Generated
    public int getMaxPlayers() {
        return this.maxPlayers;
    }

    @Generated
    public boolean isCompatible() {
        return this.compatible;
    }

    @Generated
    public String getActiveVersion() {
        return this.activeVersion;
    }

    @Generated
    public JsonObject getRawResponse() {
        return this.rawResponse;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RealmsServer)) {
            return false;
        }
        RealmsServer other = (RealmsServer)o;
        if (this.getId() != other.getId()) {
            return false;
        }
        if (this.isExpired() != other.isExpired()) {
            return false;
        }
        if (this.getDaysLeft() != other.getDaysLeft()) {
            return false;
        }
        if (this.getMaxPlayers() != other.getMaxPlayers()) {
            return false;
        }
        if (this.isCompatible() != other.isCompatible()) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$motd = this.getMotd();
        String other$motd = other.getMotd();
        if (this$motd == null ? other$motd != null : !this$motd.equals(other$motd)) {
            return false;
        }
        String this$ownerName = this.getOwnerName();
        String other$ownerName = other.getOwnerName();
        if (this$ownerName == null ? other$ownerName != null : !this$ownerName.equals(other$ownerName)) {
            return false;
        }
        String this$ownerUid = this.getOwnerUid();
        String other$ownerUid = other.getOwnerUid();
        if (this$ownerUid == null ? other$ownerUid != null : !this$ownerUid.equals(other$ownerUid)) {
            return false;
        }
        String this$state = this.getState();
        String other$state = other.getState();
        if (this$state == null ? other$state != null : !this$state.equals(other$state)) {
            return false;
        }
        String this$worldType = this.getWorldType();
        String other$worldType = other.getWorldType();
        if (this$worldType == null ? other$worldType != null : !this$worldType.equals(other$worldType)) {
            return false;
        }
        String this$activeVersion = this.getActiveVersion();
        String other$activeVersion = other.getActiveVersion();
        if (this$activeVersion == null ? other$activeVersion != null : !this$activeVersion.equals(other$activeVersion)) {
            return false;
        }
        JsonObject this$rawResponse = this.getRawResponse();
        JsonObject other$rawResponse = other.getRawResponse();
        return !(this$rawResponse == null ? other$rawResponse != null : !((Object)this$rawResponse).equals(other$rawResponse));
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $id = this.getId();
        result = result * 59 + (int)($id >>> 32 ^ $id);
        result = result * 59 + (this.isExpired() ? 79 : 97);
        result = result * 59 + this.getDaysLeft();
        result = result * 59 + this.getMaxPlayers();
        result = result * 59 + (this.isCompatible() ? 79 : 97);
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $motd = this.getMotd();
        result = result * 59 + ($motd == null ? 43 : $motd.hashCode());
        String $ownerName = this.getOwnerName();
        result = result * 59 + ($ownerName == null ? 43 : $ownerName.hashCode());
        String $ownerUid = this.getOwnerUid();
        result = result * 59 + ($ownerUid == null ? 43 : $ownerUid.hashCode());
        String $state = this.getState();
        result = result * 59 + ($state == null ? 43 : $state.hashCode());
        String $worldType = this.getWorldType();
        result = result * 59 + ($worldType == null ? 43 : $worldType.hashCode());
        String $activeVersion = this.getActiveVersion();
        result = result * 59 + ($activeVersion == null ? 43 : $activeVersion.hashCode());
        JsonObject $rawResponse = this.getRawResponse();
        result = result * 59 + ($rawResponse == null ? 43 : ((Object)$rawResponse).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "RealmsServer(id=" + this.getId() + ", name=" + this.getName() + ", motd=" + this.getMotd() + ", ownerName=" + this.getOwnerName() + ", ownerUid=" + this.getOwnerUid() + ", state=" + this.getState() + ", expired=" + this.isExpired() + ", daysLeft=" + this.getDaysLeft() + ", worldType=" + this.getWorldType() + ", maxPlayers=" + this.getMaxPlayers() + ", compatible=" + this.isCompatible() + ", activeVersion=" + this.getActiveVersion() + ", rawResponse=" + this.getRawResponse() + ")";
    }
}
