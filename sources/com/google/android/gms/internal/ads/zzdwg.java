package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdwg implements Callable {
    public final /* synthetic */ zzdwi zza;
    public final /* synthetic */ zzbuy zzb;

    public /* synthetic */ zzdwg(zzdwi zzdwiVar, zzbuy zzbuyVar) {
        this.zza = zzdwiVar;
        this.zzb = zzbuyVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzdwi.zza(this.zza, this.zzb);
    }
}
