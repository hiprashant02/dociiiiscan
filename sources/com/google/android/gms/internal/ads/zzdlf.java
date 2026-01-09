package com.google.android.gms.internal.ads;

import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdlf implements zzgaz {
    public final /* synthetic */ zzdlp zza;
    public final /* synthetic */ JSONObject zzb;

    public /* synthetic */ zzdlf(zzdlp zzdlpVar, JSONObject jSONObject) {
        this.zza = zzdlpVar;
        this.zzb = jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzdlp.zzc(this.zza, this.zzb, (zzcel) obj);
    }
}
