package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeqz implements zzesv {
    private final zzgcd zza;
    private final zzfbp zzb;
    private final PackageInfo zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;

    public zzeqz(zzgcd zzgcdVar, zzfbp zzfbpVar, PackageInfo packageInfo, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zza = zzgcdVar;
        this.zzb = zzfbpVar;
        this.zzc = packageInfo;
        this.zzd = zzgVar;
    }

    public static /* synthetic */ zzera zzc(zzeqz zzeqzVar) {
        return new zzera(zzeqzVar.zzb, zzeqzVar.zzc, zzeqzVar.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 26;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zza.zzb(new zzeqy(this));
    }
}
