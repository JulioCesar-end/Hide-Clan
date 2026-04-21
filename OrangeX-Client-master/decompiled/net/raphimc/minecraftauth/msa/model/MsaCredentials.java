package net.raphimc.minecraftauth.msa.model;

import cn.xiaozhou233.gson.JsonObject;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonObject;

public final class MsaCredentials {
    private final String email;
    private final String password;

    public static MsaCredentials fromJson(JsonObject json) {
        return MsaCredentials.fromJson(new GsonObject(json));
    }

    public static MsaCredentials fromJson(GsonObject json) {
        return new MsaCredentials(json.reqString("email"), json.reqString("password"));
    }

    public static JsonObject toJson(MsaCredentials credentials) {
        JsonObject json = new JsonObject();
        json.addProperty("_saveVersion", 1);
        json.addProperty("email", credentials.email);
        json.addProperty("password", credentials.password);
        return json;
    }

    @Generated
    public MsaCredentials(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Generated
    public String getEmail() {
        return this.email;
    }

    @Generated
    public String getPassword() {
        return this.password;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MsaCredentials)) {
            return false;
        }
        MsaCredentials other = (MsaCredentials)o;
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        return !(this$password == null ? other$password != null : !this$password.equals(other$password));
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "MsaCredentials(email=" + this.getEmail() + ", password=" + this.getPassword() + ")";
    }
}
