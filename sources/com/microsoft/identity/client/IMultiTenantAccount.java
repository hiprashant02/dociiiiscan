package com.microsoft.identity.client;

import java.util.Map;
/* loaded from: classes4.dex */
public interface IMultiTenantAccount extends IAccount {
    Map<String, ITenantProfile> getTenantProfiles();
}
