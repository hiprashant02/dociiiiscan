package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeqc implements Callable {
    public final /* synthetic */ zzeqd zza;

    public /* synthetic */ zzeqc(zzeqd zzeqdVar) {
        this.zza = zzeqdVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzeqd.zzc(this.zza);
    }
}
