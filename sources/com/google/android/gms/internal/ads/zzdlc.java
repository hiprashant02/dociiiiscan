package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdlc {
    private final Executor zza;
    private final zzdkx zzb;

    public zzdlc(Executor executor, zzdkx zzdkxVar) {
        this.zza = executor;
        this.zzb = zzdkxVar;
    }

    public final com.google.common.util.concurrent.f zza(JSONObject jSONObject, String str) {
        com.google.common.util.concurrent.f zzh;
        JSONArray optJSONArray = jSONObject.optJSONArray("custom_assets");
        if (optJSONArray == null) {
            return zzgbs.zzh(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = optJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i10);
            if (optJSONObject == null) {
                zzh = zzgbs.zzh(null);
            } else {
                String optString = optJSONObject.optString("name");
                if (optString == null) {
                    zzh = zzgbs.zzh(null);
                } else {
                    String optString2 = optJSONObject.optString("type");
                    if ("string".equals(optString2)) {
                        zzh = zzgbs.zzh(new zzdlb(optString, optJSONObject.optString("string_value")));
                    } else if ("image".equals(optString2)) {
                        zzh = zzgbs.zzm(this.zzb.zze(optJSONObject, "image_value"), new zzdkz(optString), this.zza);
                    } else {
                        zzh = zzgbs.zzh(null);
                    }
                }
            }
            arrayList.add(zzh);
        }
        return zzgbs.zzm(zzgbs.zzd(arrayList), new zzdla(), this.zza);
    }
}
