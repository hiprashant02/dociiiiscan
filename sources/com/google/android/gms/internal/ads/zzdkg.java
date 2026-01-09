package com.google.android.gms.internal.ads;

import com.ironsource.b9;
import java.util.concurrent.Callable;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdkg implements Callable {
    public final /* synthetic */ zzfbg zza;
    public final /* synthetic */ zzfau zzb;
    public final /* synthetic */ JSONObject zzc;

    public /* synthetic */ zzdkg(zzdki zzdkiVar, zzfbg zzfbgVar, zzfau zzfauVar, JSONObject jSONObject) {
        this.zza = zzfbgVar;
        this.zzb = zzfauVar;
        this.zzc = jSONObject;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        zzdhq zzdhqVar = new zzdhq();
        JSONObject jSONObject = this.zzc;
        zzdhqVar.zzaa(jSONObject.optInt("template_id", -1));
        zzdhqVar.zzK(jSONObject.optString("custom_template_id"));
        JSONObject optJSONObject = jSONObject.optJSONObject("omid_settings");
        if (optJSONObject != null) {
            str = optJSONObject.optString("omid_partner_name");
        } else {
            str = null;
        }
        zzfbg zzfbgVar = this.zza;
        zzdhqVar.zzV(str);
        zzfbp zzfbpVar = zzfbgVar.zza.zza;
        if (zzfbpVar.zzg.contains(Integer.toString(zzdhqVar.zzc()))) {
            if (zzdhqVar.zzc() == 3) {
                if (zzdhqVar.zzA() != null) {
                    if (!zzfbpVar.zzh.contains(zzdhqVar.zzA())) {
                        throw new zzefy(1, "Unexpected custom template id in the response.");
                    }
                } else {
                    throw new zzefy(1, "No custom template id for custom template ad response.");
                }
            }
            zzfau zzfauVar = this.zzb;
            zzdhqVar.zzY(jSONObject.optDouble("rating", -1.0d));
            String optString = jSONObject.optString("headline", null);
            if (zzfauVar.zzM) {
                com.google.android.gms.ads.internal.zzv.zzq();
                optString = com.google.android.gms.ads.internal.util.zzs.zzz() + " : " + optString;
            }
            zzdhqVar.zzZ("headline", optString);
            zzdhqVar.zzZ(b9.h.E0, jSONObject.optString(b9.h.E0, null));
            zzdhqVar.zzZ("call_to_action", jSONObject.optString("call_to_action", null));
            zzdhqVar.zzZ(b9.h.U, jSONObject.optString(b9.h.U, null));
            zzdhqVar.zzZ("price", jSONObject.optString("price", null));
            zzdhqVar.zzZ(b9.h.F0, jSONObject.optString(b9.h.F0, null));
            return zzdhqVar;
        }
        throw new zzefy(1, "Invalid template ID: " + zzdhqVar.zzc());
    }
}
