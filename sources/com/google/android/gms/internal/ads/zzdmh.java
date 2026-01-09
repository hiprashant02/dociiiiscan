package com.google.android.gms.internal.ads;

import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdmh implements zzgaz {
    public final /* synthetic */ zzdmt zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ JSONObject zzc;

    public /* synthetic */ zzdmh(zzdmt zzdmtVar, String str, JSONObject jSONObject) {
        this.zza = zzdmtVar;
        this.zzb = str;
        this.zzc = jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        com.google.common.util.concurrent.f zzb;
        zzcel zzcelVar = (zzcel) obj;
        zzb = this.zza.zzh.zzb(zzcelVar, this.zzb, this.zzc);
        return zzb;
    }
}
