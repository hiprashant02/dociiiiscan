package com.microsoft.identity.client;

import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class MultiTenantAccount extends Account implements IMultiTenantAccount {
    private Map<String, ITenantProfile> mTenantProfiles;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiTenantAccount(String str, IDToken iDToken) {
        super(str, iDToken);
        this.mTenantProfiles = new HashMap();
    }

    @Override // com.microsoft.identity.client.IMultiTenantAccount
    public Map<String, ITenantProfile> getTenantProfiles() {
        return Collections.unmodifiableMap(this.mTenantProfiles);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setTenantProfiles(Map<String, ITenantProfile> map) {
        this.mTenantProfiles = map;
    }
}
