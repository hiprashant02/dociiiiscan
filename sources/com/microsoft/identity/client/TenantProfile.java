package com.microsoft.identity.client;

import com.microsoft.identity.common.java.providers.oauth2.IDToken;
/* loaded from: classes4.dex */
public class TenantProfile extends Account implements ITenantProfile {
    public TenantProfile(String str, IDToken iDToken) {
        super(str, iDToken);
    }

    @Override // com.microsoft.identity.client.Account, com.microsoft.identity.client.IClaimable
    public String getTenantId() {
        String str;
        if (getClaims() == null || (str = (String) getClaims().get("tid")) == null) {
            return "";
        }
        return str;
    }
}
