package net.raphimc.minecraftauth.xbl.model;

import cn.xiaozhou233.gson.JsonObject;
import lombok.Generated;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.raphimc.minecraftauth.xbl.model.XblTitleToken;
import net.raphimc.minecraftauth.xbl.model.XblUserToken;
import net.raphimc.minecraftauth.xbl.model.XblXstsToken;

public final class XblSisuTokens {
    private final XblUserToken userToken;
    private final XblTitleToken titleToken;
    private final XblXstsToken xstsToken;

    public static XblSisuTokens fromJson(JsonObject json) {
        return XblSisuTokens.fromJson(new GsonObject(json));
    }

    public static XblSisuTokens fromJson(GsonObject json) {
        return new XblSisuTokens(XblUserToken.fromJson(json.getObject("userToken")), XblTitleToken.fromJson(json.getObject("titleToken")), XblXstsToken.fromJson(json.getObject("xstsToken")));
    }

    public static JsonObject toJson(XblSisuTokens sisuTokens) {
        JsonObject json = new JsonObject();
        json.addProperty("_saveVersion", 1);
        json.add("userToken", XblUserToken.toJson(sisuTokens.userToken));
        json.add("titleToken", XblTitleToken.toJson(sisuTokens.titleToken));
        json.add("xstsToken", XblXstsToken.toJson(sisuTokens.xstsToken));
        return json;
    }

    @Generated
    public XblSisuTokens(XblUserToken userToken, XblTitleToken titleToken, XblXstsToken xstsToken) {
        this.userToken = userToken;
        this.titleToken = titleToken;
        this.xstsToken = xstsToken;
    }

    @Generated
    public XblUserToken getUserToken() {
        return this.userToken;
    }

    @Generated
    public XblTitleToken getTitleToken() {
        return this.titleToken;
    }

    @Generated
    public XblXstsToken getXstsToken() {
        return this.xstsToken;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof XblSisuTokens)) {
            return false;
        }
        XblSisuTokens other = (XblSisuTokens)o;
        XblUserToken this$userToken = this.getUserToken();
        XblUserToken other$userToken = other.getUserToken();
        if (this$userToken == null ? other$userToken != null : !((Object)this$userToken).equals(other$userToken)) {
            return false;
        }
        XblTitleToken this$titleToken = this.getTitleToken();
        XblTitleToken other$titleToken = other.getTitleToken();
        if (this$titleToken == null ? other$titleToken != null : !((Object)this$titleToken).equals(other$titleToken)) {
            return false;
        }
        XblXstsToken this$xstsToken = this.getXstsToken();
        XblXstsToken other$xstsToken = other.getXstsToken();
        return !(this$xstsToken == null ? other$xstsToken != null : !((Object)this$xstsToken).equals(other$xstsToken));
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        XblUserToken $userToken = this.getUserToken();
        result = result * 59 + ($userToken == null ? 43 : ((Object)$userToken).hashCode());
        XblTitleToken $titleToken = this.getTitleToken();
        result = result * 59 + ($titleToken == null ? 43 : ((Object)$titleToken).hashCode());
        XblXstsToken $xstsToken = this.getXstsToken();
        result = result * 59 + ($xstsToken == null ? 43 : ((Object)$xstsToken).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "XblSisuTokens(userToken=" + this.getUserToken() + ", titleToken=" + this.getTitleToken() + ", xstsToken=" + this.getXstsToken() + ")";
    }
}
