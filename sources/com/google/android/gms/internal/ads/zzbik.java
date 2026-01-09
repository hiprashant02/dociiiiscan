package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbik implements zzgaz {
    public final /* synthetic */ zzclx zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzbik(zzclx zzclxVar, String str) {
        this.zza = zzclxVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        zzclx zzclxVar;
        String str = (String) obj;
        zzbjj zzbjjVar = zzbji.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkf)).booleanValue() && (zzclxVar = this.zza) != null && zzclx.zzj(this.zzb)) {
            return zzclxVar.zze(str, com.google.android.gms.ads.internal.client.zzbb.zze());
        }
        return zzgbs.zzh(str);
    }
}
