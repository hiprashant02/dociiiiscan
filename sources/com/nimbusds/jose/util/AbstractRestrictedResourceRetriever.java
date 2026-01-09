package com.nimbusds.jose.util;

import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public abstract class AbstractRestrictedResourceRetriever implements RestrictedResourceRetriever {
    private int connectTimeout;
    private Map<String, List<String>> headers;
    private int readTimeout;
    private int sizeLimit;

    public AbstractRestrictedResourceRetriever(int i10, int i11, int i12) {
        setConnectTimeout(i10);
        setReadTimeout(i11);
        setSizeLimit(i12);
    }

    @Override // com.nimbusds.jose.util.RestrictedResourceRetriever
    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    @Override // com.nimbusds.jose.util.RestrictedResourceRetriever
    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    @Override // com.nimbusds.jose.util.RestrictedResourceRetriever
    public int getReadTimeout() {
        return this.readTimeout;
    }

    @Override // com.nimbusds.jose.util.RestrictedResourceRetriever
    public int getSizeLimit() {
        return this.sizeLimit;
    }

    @Override // com.nimbusds.jose.util.RestrictedResourceRetriever
    public void setConnectTimeout(int i10) {
        if (i10 >= 0) {
            this.connectTimeout = i10;
            return;
        }
        throw new IllegalArgumentException("The connect timeout must not be negative");
    }

    @Override // com.nimbusds.jose.util.RestrictedResourceRetriever
    public void setHeaders(Map<String, List<String>> map) {
        this.headers = map;
    }

    @Override // com.nimbusds.jose.util.RestrictedResourceRetriever
    public void setReadTimeout(int i10) {
        if (i10 >= 0) {
            this.readTimeout = i10;
            return;
        }
        throw new IllegalArgumentException("The read timeout must not be negative");
    }

    @Override // com.nimbusds.jose.util.RestrictedResourceRetriever
    public void setSizeLimit(int i10) {
        if (i10 >= 0) {
            this.sizeLimit = i10;
            return;
        }
        throw new IllegalArgumentException("The size limit must not be negative");
    }
}
