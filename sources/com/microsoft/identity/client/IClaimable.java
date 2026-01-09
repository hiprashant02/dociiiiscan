package com.microsoft.identity.client;

import java.util.Map;
/* loaded from: classes4.dex */
public interface IClaimable {
    Map<String, ?> getClaims();

    String getIdToken();

    String getTenantId();

    String getUsername();
}
