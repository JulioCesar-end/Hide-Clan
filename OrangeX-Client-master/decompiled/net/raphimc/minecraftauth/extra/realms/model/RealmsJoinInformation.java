package net.raphimc.minecraftauth.extra.realms.model;

import cn.xiaozhou233.gson.JsonObject;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonObject;

public final class RealmsJoinInformation {
    public static final String PROTOCOL_DEFAULT = "DEFAULT";
    public static final String PROTOCOL_NETHERNET = "NETHERNET";
    private final String address;
    private final String networkProtocol;
    private final JsonObject rawResponse;

    public static RealmsJoinInformation fromApiJson(GsonObject json) {
        return new RealmsJoinInformation(json.reqString("address"), json.getString("networkProtocol", PROTOCOL_DEFAULT), json.getJsonObject());
    }

    @Generated
    public RealmsJoinInformation(String address, String networkProtocol, JsonObject rawResponse) {
        this.address = address;
        this.networkProtocol = networkProtocol;
        this.rawResponse = rawResponse;
    }

    @Generated
    public String getAddress() {
        return this.address;
    }

    @Generated
    public String getNetworkProtocol() {
        return this.networkProtocol;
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
        if (!(o instanceof RealmsJoinInformation)) {
            return false;
        }
        RealmsJoinInformation other = (RealmsJoinInformation)o;
        String this$address = this.getAddress();
        String other$address = other.getAddress();
        if (this$address == null ? other$address != null : !this$address.equals(other$address)) {
            return false;
        }
        String this$networkProtocol = this.getNetworkProtocol();
        String other$networkProtocol = other.getNetworkProtocol();
        if (this$networkProtocol == null ? other$networkProtocol != null : !this$networkProtocol.equals(other$networkProtocol)) {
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
        String $address = this.getAddress();
        result = result * 59 + ($address == null ? 43 : $address.hashCode());
        String $networkProtocol = this.getNetworkProtocol();
        result = result * 59 + ($networkProtocol == null ? 43 : $networkProtocol.hashCode());
        JsonObject $rawResponse = this.getRawResponse();
        result = result * 59 + ($rawResponse == null ? 43 : ((Object)$rawResponse).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "RealmsJoinInformation(address=" + this.getAddress() + ", networkProtocol=" + this.getNetworkProtocol() + ", rawResponse=" + this.getRawResponse() + ")";
    }
}
