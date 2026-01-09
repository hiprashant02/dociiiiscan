package com.google.android.gms.internal.ads;

import java.util.List;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdkr implements zzftl {
    public final /* synthetic */ zzdkx zza;
    public final /* synthetic */ JSONObject zzb;

    public /* synthetic */ zzdkr(zzdkx zzdkxVar, JSONObject jSONObject) {
        this.zza = zzdkxVar;
        this.zzb = jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        return zzdkx.zza(this.zza, this.zzb, (List) obj);
    }
}
