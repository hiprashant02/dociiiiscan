package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdvl implements Callable {
    public final /* synthetic */ zzdvo zza;
    public final /* synthetic */ zzbuy zzb;

    public /* synthetic */ zzdvl(zzdvo zzdvoVar, zzbuy zzbuyVar) {
        this.zza = zzdvoVar;
        this.zzb = zzbuyVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzdvo.zza(this.zza, this.zzb);
    }
}
