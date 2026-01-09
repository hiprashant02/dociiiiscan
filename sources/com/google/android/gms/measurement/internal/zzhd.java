package com.google.android.gms.measurement.internal;

import android.os.Bundle;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzhd implements Runnable {
    public final /* synthetic */ zzid zza;
    public final /* synthetic */ Bundle zzb;

    public /* synthetic */ zzhd(zzid zzidVar, Bundle bundle) {
        this.zza = zzidVar;
        this.zzb = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzC(this.zzb);
    }
}
