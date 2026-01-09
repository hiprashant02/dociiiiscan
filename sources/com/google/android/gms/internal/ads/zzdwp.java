package com.google.android.gms.internal.ads;

import com.ironsource.b9;
import com.ironsource.ms;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdwp implements zzgaz {
    public final /* synthetic */ String zza;

    public /* synthetic */ zzdwp(zzdwu zzdwuVar, String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        String str = (String) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        String str2 = this.zza;
        try {
            jSONObject3.put("headers", new JSONObject());
            jSONObject3.put(b9.h.E0, str);
            jSONObject2.put("base_url", "");
            jSONObject2.put("signals", new JSONObject(str2));
            jSONObject.put(com.vungle.ads.internal.ui.b.REQUEST_KEY_EXTRA, jSONObject2);
            jSONObject.put(ms.f26185n, jSONObject3);
            jSONObject.put("flags", new JSONObject());
            return zzgbs.zzh(jSONObject);
        } catch (JSONException e10) {
            throw new JSONException("Preloaded loader: ".concat(String.valueOf(e10.getCause())));
        }
    }
}
