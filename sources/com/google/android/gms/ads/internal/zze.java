package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzdre;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zze implements Runnable {
    public final /* synthetic */ zzf zza;
    public final /* synthetic */ zzdre zzb;
    public final /* synthetic */ Long zzc;

    public /* synthetic */ zze(zzf zzfVar, zzdre zzdreVar, Long l10) {
        this.zza = zzfVar;
        this.zzb = zzdreVar;
        this.zzc = l10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzf.zzb(this.zza, this.zzb, this.zzc);
    }
}
