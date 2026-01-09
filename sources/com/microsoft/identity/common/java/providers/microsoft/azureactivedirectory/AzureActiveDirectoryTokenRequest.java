package com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory;

import com.microsoft.identity.common.java.providers.oauth2.TokenRequest;
import md.c;
/* loaded from: classes4.dex */
public class AzureActiveDirectoryTokenRequest extends TokenRequest {
    @c("resource")
    private String mResourceId;

    public String getResourceId() {
        return this.mResourceId;
    }

    public void setResourceId(String str) {
        this.mResourceId = str;
    }
}
