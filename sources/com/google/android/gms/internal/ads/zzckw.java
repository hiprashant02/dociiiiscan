package com.google.android.gms.internal.ads;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzckw implements zzckn {
    private final zzecd zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzckw(zzecd zzecdVar) {
        this.zza = zzecdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzckn
    public final void zza(Map map) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzky)).booleanValue()) {
            return;
        }
        zzgbj zzgbjVar = (zzgbj) zzgbs.zzf(zzgbj.zzE(this.zza.zza(true)), Throwable.class, new zzckv(), zzbzk.zza);
    }
}
