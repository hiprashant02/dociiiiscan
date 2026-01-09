package com.microsoft.identity.common.components;

import com.microsoft.identity.common.java.util.IBroadcaster;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a implements IBroadcaster {
    @Override // com.microsoft.identity.common.java.util.IBroadcaster
    public final void sendBroadcast(String str, PropertyBag propertyBag) {
        MockPlatformComponentsFactory.a(str, propertyBag);
    }
}
