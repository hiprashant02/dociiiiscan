package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdlp {
    private final zzfbp zza;
    private final Executor zzb;
    private final zzdoe zzc;
    private final zzdmz zzd;
    private final Context zze;
    private final zzdre zzf;
    private final zzfio zzg;
    private final zzeat zzh;

    public zzdlp(zzfbp zzfbpVar, Executor executor, zzdoe zzdoeVar, Context context, zzdre zzdreVar, zzfio zzfioVar, zzeat zzeatVar, zzdmz zzdmzVar) {
        this.zza = zzfbpVar;
        this.zzb = executor;
        this.zzc = zzdoeVar;
        this.zze = context;
        this.zzf = zzdreVar;
        this.zzg = zzfioVar;
        this.zzh = zzeatVar;
        this.zzd = zzdmzVar;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zza(zzdlp zzdlpVar, com.google.android.gms.ads.internal.client.zzr zzrVar, zzfau zzfauVar, zzfax zzfaxVar, String str, String str2, Object obj) {
        zzcel zza = zzdlpVar.zzc.zza(zzrVar, zzfauVar, zzfaxVar);
        zzbzo zza2 = zzbzo.zza(zza);
        if (zzdlpVar.zza.zzb != null) {
            zzdlpVar.zzh(zza);
            zza.zzaj(zzcgf.zzd());
        } else {
            zzdmw zzb = zzdlpVar.zzd.zzb();
            zza.zzN().zzV(zzb, zzb, zzb, zzb, zzb, false, null, new com.google.android.gms.ads.internal.zzb(zzdlpVar.zze, null, null), null, null, zzdlpVar.zzh, zzdlpVar.zzg, zzdlpVar.zzf, null, zzb, null, null, null, null);
            zzj(zza);
        }
        zza.zzN().zzC(new zzdlj(zzdlpVar, zza, zza2));
        zza.zzae(str, str2, null);
        return zza2;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzb(zzdlp zzdlpVar, Object obj) {
        zzcel zza = zzdlpVar.zzc.zza(com.google.android.gms.ads.internal.client.zzr.zzc(), null, null);
        zzbzo zza2 = zzbzo.zza(zza);
        zzdlpVar.zzh(zza);
        zza.zzN().zzJ(new zzdlh(zza2));
        zza.loadUrl((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdY));
        return zza2;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzc(zzdlp zzdlpVar, JSONObject jSONObject, zzcel zzcelVar) {
        zzblt zzbltVar = zzdlpVar.zza.zzb;
        zzbzo zza = zzbzo.zza(zzcelVar);
        if (zzbltVar != null) {
            zzcelVar.zzaj(zzcgf.zzd());
        } else {
            zzcelVar.zzaj(zzcgf.zze());
        }
        zzcelVar.zzN().zzC(new zzdli(zzdlpVar, zzcelVar, zza));
        zzcelVar.zzp("google.afma.nativeAds.renderVideo", jSONObject);
        return zza;
    }

    public static /* synthetic */ void zzf(zzdlp zzdlpVar, zzcel zzcelVar, zzbzo zzbzoVar, boolean z10, int i10, String str, String str2) {
        if (z10) {
            com.google.android.gms.ads.internal.client.zzfw zzfwVar = zzdlpVar.zza.zza;
            if (zzfwVar != null && zzcelVar.zzq() != null) {
                zzcelVar.zzq().zzs(zzfwVar);
            }
            zzbzoVar.zzb();
            return;
        }
        zzbzoVar.zzd(new zzefy(1, "Html video Web View failed to load. Error code: " + i10 + ", Description: " + str + ", Failing URL: " + str2));
    }

    public static /* synthetic */ void zzg(zzdlp zzdlpVar, zzcel zzcelVar, zzbzo zzbzoVar, boolean z10, int i10, String str, String str2) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzeg)).booleanValue()) {
            if (z10) {
                zzdlpVar.zzi(zzcelVar, zzbzoVar);
                return;
            }
            zzbzoVar.zzd(new zzefy(1, "Native Video WebView failed to load. Error code: " + i10 + ", Description: " + str + ", Failing URL: " + str2));
            return;
        }
        zzdlpVar.zzi(zzcelVar, zzbzoVar);
    }

    private final void zzh(zzcel zzcelVar) {
        zzj(zzcelVar);
        zzcelVar.zzag("/video", zzbji.zzl);
        zzcelVar.zzag("/videoMeta", zzbji.zzm);
        zzcelVar.zzag("/precache", new zzcct());
        zzcelVar.zzag("/delayPageLoaded", zzbji.zzp);
        zzcelVar.zzag("/instrument", zzbji.zzn);
        zzcelVar.zzag("/log", zzbji.zzg);
        zzcelVar.zzag("/click", new zzbih(null, null));
        if (this.zza.zzb != null) {
            zzcelVar.zzN().zzG(true);
            zzcelVar.zzag("/open", new zzbjv(null, null, null, null, null));
        } else {
            zzcelVar.zzN().zzG(false);
        }
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(zzcelVar.getContext())) {
            Map hashMap = new HashMap();
            if (zzcelVar.zzD() != null) {
                hashMap = zzcelVar.zzD().zzaw;
            }
            zzcelVar.zzag("/logScionEvent", new zzbjp(zzcelVar.getContext(), hashMap));
        }
    }

    private final void zzi(zzcel zzcelVar, zzbzo zzbzoVar) {
        com.google.android.gms.ads.internal.client.zzfw zzfwVar = this.zza.zza;
        if (zzfwVar != null && zzcelVar.zzq() != null) {
            zzcelVar.zzq().zzs(zzfwVar);
        }
        zzbzoVar.zzb();
    }

    private static final void zzj(zzcel zzcelVar) {
        zzcelVar.zzag("/videoClicked", zzbji.zzh);
        zzcelVar.zzN().zzI(true);
        zzcelVar.zzag("/getNativeAdViewSignals", zzbji.zzs);
        zzcelVar.zzag("/getNativeClickMeta", zzbji.zzt);
    }

    public final com.google.common.util.concurrent.f zzd(JSONObject jSONObject) {
        com.google.common.util.concurrent.f zzh = zzgbs.zzh(null);
        zzdlg zzdlgVar = new zzdlg(this);
        Executor executor = this.zzb;
        return zzgbs.zzn(zzgbs.zzn(zzh, zzdlgVar, executor), new zzdlf(this, jSONObject), executor);
    }

    public final com.google.common.util.concurrent.f zze(String str, String str2, zzfau zzfauVar, zzfax zzfaxVar, com.google.android.gms.ads.internal.client.zzr zzrVar) {
        return zzgbs.zzn(zzgbs.zzh(null), new zzdle(this, zzrVar, zzfauVar, zzfaxVar, str, str2), this.zzb);
    }
}
