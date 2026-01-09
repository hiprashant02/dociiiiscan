package com.google.android.gms.internal.ads;

import android.os.Binder;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdxx implements zzdyb {
    public final /* synthetic */ zzdyc zza;

    public /* synthetic */ zzdxx(zzdyc zzdycVar) {
        this.zza = zzdycVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdyb
    public final com.google.common.util.concurrent.f zza(zzbuy zzbuyVar) {
        com.google.common.util.concurrent.f zzb;
        zzb = ((zzdyu) this.zza.zzc.zzb()).zzb(zzbuyVar, Binder.getCallingUid());
        return zzb;
    }
}
