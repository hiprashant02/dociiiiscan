package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import bc.a;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-api@@21.1.1 */
/* loaded from: classes2.dex */
public final class c implements AppMeasurementSdk.OnEventListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ d f18457a;

    public c(d dVar) {
        this.f18457a = dVar;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzgz
    public final void onEvent(String str, String str2, Bundle bundle, long j10) {
        a.b bVar;
        if (!this.f18457a.f18458a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("events", b.c(str2));
        bVar = this.f18457a.f18459b;
        bVar.onMessageTriggered(2, bundle2);
    }
}
