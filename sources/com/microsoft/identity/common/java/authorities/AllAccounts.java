package com.microsoft.identity.common.java.authorities;

import lombok.NonNull;
/* loaded from: classes4.dex */
public class AllAccounts extends AzureActiveDirectoryAudience {
    public static final String ALL_ACCOUNTS_TENANT_ID = "common";

    public AllAccounts() {
        setTenantId("common");
    }

    public AllAccounts(@NonNull String str) {
        if (str != null) {
            setCloudUrl(str);
            setTenantId("common");
            return;
        }
        throw new NullPointerException("cloudUrl is marked non-null but is null");
    }
}
