package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzchg implements zzhey {
    private final zzcgo zza;

    public zzchg(zzcgo zzcgoVar) {
        this.zza = zzcgoVar;
    }

    public static VersionInfoParcel zzc(zzcgo zzcgoVar) {
        VersionInfoParcel zze = zzcgoVar.zze();
        zzhfg.zzb(zze);
        return zze;
    }

    public final VersionInfoParcel zza() {
        return zzc(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* synthetic */ Object zzb() {
        return zzc(this.zza);
    }
}
