package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.ironsource.b9;
import com.ironsource.c9;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdki {
    private final zzgcd zza;
    private final zzdkx zzb;
    private final zzdlc zzc;

    public zzdki(zzgcd zzgcdVar, zzdkx zzdkxVar, zzdlc zzdlcVar) {
        this.zza = zzgcdVar;
        this.zzb = zzdkxVar;
        this.zzc = zzdlcVar;
    }

    public static /* synthetic */ zzdhq zza(zzdki zzdkiVar, com.google.common.util.concurrent.f fVar, com.google.common.util.concurrent.f fVar2, com.google.common.util.concurrent.f fVar3, com.google.common.util.concurrent.f fVar4, com.google.common.util.concurrent.f fVar5, JSONObject jSONObject, com.google.common.util.concurrent.f fVar6, com.google.common.util.concurrent.f fVar7, com.google.common.util.concurrent.f fVar8, com.google.common.util.concurrent.f fVar9, com.google.common.util.concurrent.f fVar10) {
        zzdhq zzdhqVar = (zzdhq) fVar.get();
        zzdhqVar.zzP((List) fVar2.get());
        zzdhqVar.zzM((zzbft) fVar3.get());
        zzdhqVar.zzQ((zzbft) fVar4.get());
        zzdhqVar.zzJ((zzbfm) fVar5.get());
        zzdhqVar.zzS(zzdkx.zzj(jSONObject));
        zzdhqVar.zzL(zzdkx.zzi(jSONObject));
        zzcel zzcelVar = (zzcel) fVar6.get();
        if (zzcelVar != null) {
            zzdhqVar.zzad(zzcelVar);
            zzdhqVar.zzac(zzcelVar.zzF());
            zzdhqVar.zzab(zzcelVar.zzq());
        }
        zzdhqVar.zzd().putAll((Bundle) fVar7.get());
        zzcel zzcelVar2 = (zzcel) fVar8.get();
        if (zzcelVar2 != null) {
            zzdhqVar.zzO(zzcelVar2);
            zzdhqVar.zzae(zzcelVar2.zzF());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzft)).booleanValue() && !zzc(jSONObject)) {
            zzdhqVar.zzU(fVar9);
            zzdhqVar.zzX(new zzbzp());
        } else {
            zzcel zzcelVar3 = (zzcel) fVar9.get();
            if (zzcelVar3 != null) {
                zzdhqVar.zzT(zzcelVar3);
            }
        }
        for (zzdlb zzdlbVar : (List) fVar10.get()) {
            if (zzdlbVar.zza != 1) {
                zzdhqVar.zzN(zzdlbVar.zzb, zzdlbVar.zzd);
            } else {
                zzdhqVar.zzZ(zzdlbVar.zzb, zzdlbVar.zzc);
            }
        }
        return zzdhqVar;
    }

    private static final boolean zzc(JSONObject jSONObject) {
        if (jSONObject.optInt("template_id") == 3) {
            return true;
        }
        return false;
    }

    public final com.google.common.util.concurrent.f zzb(zzfbg zzfbgVar, zzfau zzfauVar, JSONObject jSONObject) {
        zzbzp zzh;
        com.google.common.util.concurrent.f zzn;
        JSONArray optJSONArray;
        com.google.common.util.concurrent.f zzb = this.zza.zzb(new zzdkg(this, zzfbgVar, zzfauVar, jSONObject));
        zzdkx zzdkxVar = this.zzb;
        com.google.common.util.concurrent.f zzf = zzdkxVar.zzf(jSONObject, "images");
        zzfax zzfaxVar = zzfbgVar.zzb.zzb;
        com.google.common.util.concurrent.f zzg = zzdkxVar.zzg(jSONObject, "images", zzfauVar, zzfaxVar);
        com.google.common.util.concurrent.f zze = zzdkxVar.zze(jSONObject, "secondary_image");
        com.google.common.util.concurrent.f zze2 = zzdkxVar.zze(jSONObject, "app_icon");
        com.google.common.util.concurrent.f zzd = zzdkxVar.zzd(jSONObject, c9.f23819c);
        com.google.common.util.concurrent.f zzh2 = zzdkxVar.zzh(jSONObject, zzfauVar, zzfaxVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzmY)).booleanValue() && jSONObject.has("video")) {
            JSONObject optJSONObject = jSONObject.optJSONObject("video");
            if (optJSONObject.has("flags") && (optJSONArray = optJSONObject.optJSONArray("flags")) != null) {
                int i10 = 0;
                while (true) {
                    if (i10 >= optJSONArray.length()) {
                        break;
                    }
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(i10);
                    if (optJSONObject2 != null && optJSONObject2.optString(b9.h.W).equals("afma_video_player_type")) {
                        try {
                            if (Integer.parseInt(optJSONObject2.optString("value")) == 3) {
                                zzdkx zzdkxVar2 = this.zzb;
                                zzbzp zzbzpVar = new zzbzp();
                                zzgbs.zzr(zzh2, new zzdkw(zzdkxVar2, zzbzpVar), zzbzk.zzf);
                                zzh = zzbzpVar;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    } else {
                        i10++;
                    }
                }
            }
        }
        zzh = zzgbs.zzh(new Bundle());
        com.google.common.util.concurrent.f zza = this.zzc.zza(jSONObject, "custom_assets");
        zzdkx zzdkxVar3 = this.zzb;
        if (!jSONObject.optBoolean("enable_omid")) {
            zzn = zzgbs.zzh(null);
        } else {
            JSONObject optJSONObject3 = jSONObject.optJSONObject("omid_settings");
            if (optJSONObject3 == null) {
                zzn = zzgbs.zzh(null);
            } else {
                String optString = optJSONObject3.optString("omid_html");
                if (TextUtils.isEmpty(optString)) {
                    zzn = zzgbs.zzh(null);
                } else {
                    zzn = zzgbs.zzn(zzgbs.zzh(null), new zzdkm(zzdkxVar3, optString), zzbzk.zzf);
                }
            }
        }
        com.google.common.util.concurrent.f fVar = zzn;
        ArrayList arrayList = new ArrayList();
        arrayList.add(zzb);
        arrayList.add(zzf);
        arrayList.add(zzg);
        arrayList.add(zze);
        arrayList.add(zze2);
        arrayList.add(zzd);
        arrayList.add(zzh2);
        arrayList.add(zzh);
        arrayList.add(zza);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzft)).booleanValue() || zzc(jSONObject)) {
            arrayList.add(fVar);
        }
        return zzgbs.zza(arrayList).zza(new zzdkh(this, zzb, zzf, zze2, zze, zzd, jSONObject, zzh2, zzh, zzg, fVar, zza), this.zza);
    }
}
