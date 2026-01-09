package com.google.android.gms.internal.ads;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbih implements zzbjj {
    public final /* synthetic */ zzddc zza;
    public final /* synthetic */ zzclx zzb;

    public /* synthetic */ zzbih(zzddc zzddcVar, zzclx zzclxVar) {
        this.zza = zzddcVar;
        this.zzb = zzclxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zza(Object obj, Map map) {
        zzcel zzcelVar = (zzcel) obj;
        zzbji.zzc(map, this.zza);
        String str = (String) map.get("u");
        if (str == null) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("URL missing from click GMSG.");
            return;
        }
        zzclx zzclxVar = this.zzb;
        zzgbj zzE = zzgbj.zzE(zzbji.zza(zzcelVar, str));
        zzbik zzbikVar = new zzbik(zzclxVar, str);
        zzgcd zzgcdVar = zzbzk.zza;
        zzgbs.zzr((zzgbj) zzgbs.zzn(zzE, zzbikVar, zzgcdVar), new zzbix(zzcelVar), zzgcdVar);
    }
}
