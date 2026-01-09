package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-measurement@@21.1.1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfj implements Callable {
    public final /* synthetic */ zzfp zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzfj(zzfp zzfpVar, String str) {
        this.zza = zzfpVar;
        this.zzb = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return new com.google.android.gms.internal.measurement.zzn("internal.remoteConfig", new zzfo(this.zza, this.zzb));
    }
}
