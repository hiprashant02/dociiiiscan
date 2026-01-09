package com.google.android.gms.internal.ads;

import org.json.JSONArray;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzees implements zzgaz {
    public final /* synthetic */ zzeeu zza;
    public final /* synthetic */ zzfbg zzb;
    public final /* synthetic */ zzfau zzc;

    public /* synthetic */ zzees(zzeeu zzeeuVar, zzfbg zzfbgVar, zzfau zzfauVar) {
        this.zza = zzeeuVar;
        this.zzb = zzfbgVar;
        this.zzc = zzfauVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzeeu.zzd(this.zza, this.zzb, this.zzc, (JSONArray) obj);
    }
}
