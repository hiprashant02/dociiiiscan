package com.google.android.gms.internal.ads;

import com.ironsource.b9;
import com.ironsource.ms;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzdys implements zzbnt {
    @Override // com.google.android.gms.internal.ads.zzbnt
    public final /* bridge */ /* synthetic */ JSONObject zzb(Object obj) {
        zzdyt zzdytVar = (zzdyt) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzjr)).booleanValue()) {
            zzbva zzbvaVar = zzdytVar.zzd;
            jSONObject2.put("ad_request_url", zzbvaVar.zzg());
            jSONObject2.put("ad_request_post_body", zzbvaVar.zzf());
        }
        zzbva zzbvaVar2 = zzdytVar.zzd;
        jSONObject2.put("base_url", zzbvaVar2.zzd());
        jSONObject2.put("signals", zzdytVar.zzc);
        zzdyx zzdyxVar = zzdytVar.zzb;
        jSONObject3.put(b9.h.E0, zzdyxVar.zzc);
        jSONObject3.put("headers", com.google.android.gms.ads.internal.client.zzbb.zzb().zzk(zzdyxVar.zzb));
        jSONObject3.put("response_code", zzdyxVar.zza);
        jSONObject3.put("latency", zzdyxVar.zzd);
        jSONObject.put(com.vungle.ads.internal.ui.b.REQUEST_KEY_EXTRA, jSONObject2);
        jSONObject.put(ms.f26185n, jSONObject3);
        jSONObject.put("flags", zzbvaVar2.zzi());
        return jSONObject;
    }
}
