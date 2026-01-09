package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.PlatformVersion;
import com.ironsource.ms;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeeu implements zzeeo {
    private final zzdga zza;
    private final zzgcd zzb;
    private final zzdki zzc;
    private final zzfco zzd;
    private final zzdmz zze;
    private final zzdqy zzf;

    public zzeeu(zzdga zzdgaVar, zzgcd zzgcdVar, zzdki zzdkiVar, zzfco zzfcoVar, zzdmz zzdmzVar, zzdqy zzdqyVar) {
        this.zza = zzdgaVar;
        this.zzb = zzgcdVar;
        this.zzc = zzdkiVar;
        this.zzd = zzfcoVar;
        this.zze = zzdmzVar;
        this.zzf = zzdqyVar;
    }

    public static /* synthetic */ zzdhl zzc(zzeeu zzeeuVar, com.google.common.util.concurrent.f fVar, com.google.common.util.concurrent.f fVar2, zzfbg zzfbgVar, zzfau zzfauVar, JSONObject jSONObject) {
        zzdhq zzdhqVar = (zzdhq) fVar.get();
        zzdmt zzdmtVar = (zzdmt) fVar2.get();
        zzbbz zzbbzVar = zzbci.zzcs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzeeuVar.zzf.zza().putLong(zzdqm.RENDERING_WEBVIEW_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzdhr zzd = zzeeuVar.zza.zzd(new zzcqw(zzfbgVar, zzfauVar, null), new zzdic(zzdhqVar), new zzdgo(jSONObject, zzdmtVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            long currentTimeMillis = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
            zzdqy zzdqyVar = zzeeuVar.zzf;
            zzdqyVar.zza().putLong(zzdqm.RENDERING_AD_COMPONENT_CREATION_END.zza(), currentTimeMillis);
            zzdqyVar.zza().putLong(zzdqm.RENDERING_CONFIGURE_WEBVIEW_START.zza(), currentTimeMillis);
        }
        zzd.zzh().zzb();
        zzd.zzi().zza(zzdmtVar);
        zzd.zzg().zzc(zzdhqVar.zzs());
        zzd.zzl().zza(zzeeuVar.zze, zzdhqVar.zzq());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzeeuVar.zzf.zza().putLong(zzdqm.RENDERING_CONFIGURE_WEBVIEW_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        return zzd.zza();
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzd(zzeeu zzeeuVar, zzfbg zzfbgVar, zzfau zzfauVar, JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            return zzgbs.zzg(new zzdvg(3));
        }
        int i10 = zzfbgVar.zza.zza.zzk;
        if (i10 > 1) {
            int length = jSONArray.length();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzct)).booleanValue()) {
                zzeeuVar.zzf.zzd("nsl", String.valueOf(length));
            }
            zzeeuVar.zzd.zzc(Math.min(length, i10));
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                if (i11 < length) {
                    arrayList.add(zzeeuVar.zzg(zzfbgVar, zzfauVar, jSONArray.getJSONObject(i11)));
                } else {
                    arrayList.add(zzgbs.zzg(new zzdvg(3)));
                }
            }
            return zzgbs.zzh(arrayList);
        }
        return zzgbs.zzm(zzeeuVar.zzg(zzfbgVar, zzfauVar, jSONArray.getJSONObject(0)), new zzeet(), zzeeuVar.zzb);
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zze(zzeeu zzeeuVar, zzfau zzfauVar, zzdmt zzdmtVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isNonagon", true);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zziL)).booleanValue() && PlatformVersion.isAtLeastR()) {
            jSONObject.put("skipDeepLinkValidation", true);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ms.f26185n, zzfauVar.zzs.zzc);
        jSONObject2.put("sdk_params", jSONObject);
        return zzgbs.zzn(zzdmtVar.zzg("google.afma.nativeAds.preProcessJson", jSONObject2), new zzeeq(zzeeuVar, zzdmtVar), zzeeuVar.zzb);
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzf(zzeeu zzeeuVar, zzdmt zzdmtVar, JSONObject jSONObject) {
        zzeeuVar.zzd.zzb(zzgbs.zzh(zzdmtVar));
        if (jSONObject.optBoolean("success")) {
            return zzgbs.zzh(jSONObject.getJSONObject("json").getJSONArray("ads"));
        }
        throw new zzbnp("process json failed");
    }

    private final com.google.common.util.concurrent.f zzg(zzfbg zzfbgVar, zzfau zzfauVar, JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcs)).booleanValue()) {
            this.zzf.zza().putLong(zzdqm.RENDERING_WEBVIEW_CREATION_START.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzfco zzfcoVar = this.zzd;
        zzdki zzdkiVar = this.zzc;
        com.google.common.util.concurrent.f zza = zzfcoVar.zza();
        com.google.common.util.concurrent.f zzb = zzdkiVar.zzb(zzfbgVar, zzfauVar, jSONObject);
        return zzgbs.zzc(zza, zzb).zza(new zzeep(this, zzb, zza, zzfbgVar, zzfauVar, jSONObject), this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final com.google.common.util.concurrent.f zza(zzfbg zzfbgVar, zzfau zzfauVar) {
        com.google.common.util.concurrent.f zza = this.zzd.zza();
        zzeer zzeerVar = new zzeer(this, zzfauVar);
        zzgcd zzgcdVar = this.zzb;
        return zzgbs.zzn(zzgbs.zzn(zza, zzeerVar, zzgcdVar), new zzees(this, zzfbgVar, zzfauVar), zzgcdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final boolean zzb(zzfbg zzfbgVar, zzfau zzfauVar) {
        zzfaz zzfazVar = zzfauVar.zzs;
        if (zzfazVar != null && zzfazVar.zzc != null) {
            return true;
        }
        return false;
    }
}
