package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdyj implements Callable {
    public final /* synthetic */ zzdyu zza;
    public final /* synthetic */ com.google.common.util.concurrent.f zzb;
    public final /* synthetic */ com.google.common.util.concurrent.f zzc;
    public final /* synthetic */ zzbuy zzd;
    public final /* synthetic */ zzfgc zze;

    public /* synthetic */ zzdyj(zzdyu zzdyuVar, com.google.common.util.concurrent.f fVar, com.google.common.util.concurrent.f fVar2, zzbuy zzbuyVar, zzfgc zzfgcVar) {
        this.zza = zzdyuVar;
        this.zzb = fVar;
        this.zzc = fVar2;
        this.zzd = zzbuyVar;
        this.zze = zzfgcVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzdyu.zzk(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }
}
