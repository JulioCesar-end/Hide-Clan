package cn.xiaozhou233.orangex.alts;

import java.util.UUID;
import lombok.Generated;

public class Alt {
    private String name;
    private UUID uuid;
    private String accessToken;
    private long expireTimeMs;

    @Generated
    public Alt(String name, UUID uuid, String accessToken, long expireTimeMs) {
        this.name = name;
        this.uuid = uuid;
        this.accessToken = accessToken;
        this.expireTimeMs = expireTimeMs;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public UUID getUuid() {
        return this.uuid;
    }

    @Generated
    public String getAccessToken() {
        return this.accessToken;
    }

    @Generated
    public long getExpireTimeMs() {
        return this.expireTimeMs;
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }

    @Generated
    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    @Generated
    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    @Generated
    public void setExpireTimeMs(long expireTimeMs) {
        this.expireTimeMs = expireTimeMs;
    }
}
