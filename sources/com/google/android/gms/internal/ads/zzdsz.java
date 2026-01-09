package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdsz implements Callable {
    public final /* synthetic */ zzdti zza;
    public final /* synthetic */ zzfgc zzb;

    public /* synthetic */ zzdsz(zzdti zzdtiVar, zzfgc zzfgcVar) {
        this.zza = zzdtiVar;
        this.zzb = zzfgcVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        zzdti.zzf(this.zza, this.zzb);
        return null;
    }
}
