package com.google.android.gms.internal.consent_sdk;

import java.util.concurrent.atomic.AtomicReference;
import wb.b;
import wb.e;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbf implements e.b {
    public final /* synthetic */ AtomicReference zza;

    public /* synthetic */ zzbf(AtomicReference atomicReference) {
        this.zza = atomicReference;
    }

    @Override // wb.e.b
    public final void onConsentFormLoadSuccess(b bVar) {
        this.zza.set(bVar);
    }
}
