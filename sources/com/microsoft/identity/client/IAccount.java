package com.microsoft.identity.client;

import java.io.Serializable;
/* loaded from: classes4.dex */
public interface IAccount extends Serializable, IClaimable {
    String getAuthority();

    String getId();
}
