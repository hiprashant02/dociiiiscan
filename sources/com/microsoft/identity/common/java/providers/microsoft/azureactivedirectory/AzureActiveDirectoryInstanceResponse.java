package com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory;

import java.util.ArrayList;
import md.c;
/* loaded from: classes4.dex */
public class AzureActiveDirectoryInstanceResponse {
    @c("api-version")
    private String mApiVersion;
    @c("metadata")
    private ArrayList<AzureActiveDirectoryCloud> mClouds;
    @c("tenant_discovery_endpoint")
    private String mTestDiscoveryEndpoint;

    public String getApiVersion() {
        return this.mApiVersion;
    }

    public ArrayList<AzureActiveDirectoryCloud> getClouds() {
        return this.mClouds;
    }

    public String getTestDiscoveryEndpoint() {
        return this.mTestDiscoveryEndpoint;
    }
}
