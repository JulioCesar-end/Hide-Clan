package net.raphimc.minecraftauth.java.model;

import cn.xiaozhou233.gson.JsonObject;
import java.util.UUID;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.raphimc.minecraftauth.util.Expirable;

public final class MinecraftProfile
implements Expirable {
    private final UUID id;
    private final String name;

    public static MinecraftProfile fromJson(JsonObject json) {
        return MinecraftProfile.fromJson(new GsonObject(json));
    }

    public static MinecraftProfile fromJson(GsonObject json) {
        return new MinecraftProfile(UUID.fromString(json.reqString("id")), json.reqString("name"));
    }

    public static JsonObject toJson(MinecraftProfile profile) {
        JsonObject json = new JsonObject();
        json.addProperty("_saveVersion", 1);
        json.addProperty("id", profile.id.toString());
        json.addProperty("name", profile.name);
        return json;
    }

    @Override
    public long getExpireTimeMs() {
        return Long.MAX_VALUE;
    }

    @Generated
    public MinecraftProfile(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    @Generated
    public UUID getId() {
        return this.id;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MinecraftProfile)) {
            return false;
        }
        MinecraftProfile other = (MinecraftProfile)o;
        UUID this$id = this.getId();
        UUID other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        return !(this$name == null ? other$name != null : !this$name.equals(other$name));
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        UUID $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "MinecraftProfile(id=" + this.getId() + ", name=" + this.getName() + ")";
    }
}
