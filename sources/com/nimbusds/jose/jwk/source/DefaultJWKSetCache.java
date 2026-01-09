package com.nimbusds.jose.jwk.source;

import com.nimbusds.jose.jwk.JWKSet;
import java.util.Date;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class DefaultJWKSetCache implements JWKSetCache {
    public static final long DEFAULT_LIFESPAN_MINUTES = 15;
    public static final long DEFAULT_REFRESH_TIME_MINUTES = 5;
    private volatile JWKSetWithTimestamp jwkSetWithTimestamp;
    private final long lifespan;
    private final long refreshTime;
    private final TimeUnit timeUnit;

    public DefaultJWKSetCache() {
        this(15L, 5L, TimeUnit.MINUTES);
    }

    @Override // com.nimbusds.jose.jwk.source.JWKSetCache
    public JWKSet get() {
        if (this.jwkSetWithTimestamp != null && !isExpired()) {
            return this.jwkSetWithTimestamp.getJWKSet();
        }
        return null;
    }

    public long getLifespan(TimeUnit timeUnit) {
        long j10 = this.lifespan;
        if (j10 < 0) {
            return j10;
        }
        return timeUnit.convert(j10, this.timeUnit);
    }

    public long getPutTimestamp() {
        if (this.jwkSetWithTimestamp != null) {
            return this.jwkSetWithTimestamp.getDate().getTime();
        }
        return -1L;
    }

    public long getRefreshTime(TimeUnit timeUnit) {
        long j10 = this.refreshTime;
        if (j10 < 0) {
            return j10;
        }
        return timeUnit.convert(j10, this.timeUnit);
    }

    public boolean isExpired() {
        if (this.jwkSetWithTimestamp != null && this.lifespan > -1 && new Date().getTime() > this.jwkSetWithTimestamp.getDate().getTime() + TimeUnit.MILLISECONDS.convert(this.lifespan, this.timeUnit)) {
            return true;
        }
        return false;
    }

    @Override // com.nimbusds.jose.jwk.source.JWKSetCache
    public void put(JWKSet jWKSet) {
        JWKSetWithTimestamp jWKSetWithTimestamp;
        if (jWKSet != null) {
            jWKSetWithTimestamp = new JWKSetWithTimestamp(jWKSet);
        } else {
            jWKSetWithTimestamp = null;
        }
        this.jwkSetWithTimestamp = jWKSetWithTimestamp;
    }

    @Override // com.nimbusds.jose.jwk.source.JWKSetCache
    public boolean requiresRefresh() {
        if (this.jwkSetWithTimestamp != null && this.refreshTime > -1 && new Date().getTime() > this.jwkSetWithTimestamp.getDate().getTime() + TimeUnit.MILLISECONDS.convert(this.refreshTime, this.timeUnit)) {
            return true;
        }
        return false;
    }

    public DefaultJWKSetCache(long j10, long j11, TimeUnit timeUnit) {
        this.lifespan = j10;
        this.refreshTime = j11;
        if ((j10 <= -1 && j11 <= -1) || timeUnit != null) {
            this.timeUnit = timeUnit;
            return;
        }
        throw new IllegalArgumentException("A time unit must be specified for non-negative lifespans or refresh times");
    }
}
