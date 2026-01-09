package com.inmobi.media;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;
/* renamed from: com.inmobi.media.x6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1142x6 implements GoogleApiClient.ConnectionCallbacks {
    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        kotlin.jvm.internal.r.f(C1156y6.f23129e, "access$getTAG$p(...)");
        C1156y6.f23130f = true;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i10) {
        C1156y6.f23130f = false;
        kotlin.jvm.internal.r.f(C1156y6.f23129e, "access$getTAG$p(...)");
    }
}
