package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdws implements Callable {
    public final /* synthetic */ zzdwu zza;
    public final /* synthetic */ zzdyw zzb;

    public /* synthetic */ zzdws(zzdwu zzdwuVar, zzdyw zzdywVar) {
        this.zza = zzdwuVar;
        this.zzb = zzdywVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzdwu.zzd(this.zza, this.zzb);
    }
}
