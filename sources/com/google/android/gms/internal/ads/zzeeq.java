package com.google.android.gms.internal.ads;

import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeeq implements zzgaz {
    public final /* synthetic */ zzeeu zza;
    public final /* synthetic */ zzdmt zzb;

    public /* synthetic */ zzeeq(zzeeu zzeeuVar, zzdmt zzdmtVar) {
        this.zza = zzeeuVar;
        this.zzb = zzdmtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzeeu.zzf(this.zza, this.zzb, (JSONObject) obj);
    }
}
