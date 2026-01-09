package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzdwy implements zzgbo {
    final /* synthetic */ Context zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdwy(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final void zza(Throwable th2) {
        if (((Boolean) zzbea.zzh.zze()).booleanValue() && (th2 instanceof com.google.android.gms.ads.internal.util.zzba)) {
            zzbbs.zze(this.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzdxr zzdxrVar = (zzdxr) obj;
        if (((Boolean) zzbea.zzj.zze()).booleanValue()) {
            zzbbs.zze(this.zza);
        }
    }
}
