package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbbz;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzbnq;
import com.google.android.gms.internal.ads.zzbnu;
import com.google.android.gms.internal.ads.zzbnx;
import com.google.android.gms.internal.ads.zzboa;
import com.google.android.gms.internal.ads.zzbyu;
import com.google.android.gms.internal.ads.zzbzk;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzdrd;
import com.google.android.gms.internal.ads.zzdre;
import com.google.android.gms.internal.ads.zzfgb;
import com.google.android.gms.internal.ads.zzfgc;
import com.google.android.gms.internal.ads.zzfgq;
import com.google.android.gms.internal.ads.zzgbs;
import com.google.android.gms.internal.ads.zzgcd;
import com.google.common.util.concurrent.f;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final class zzf {
    private Context zza;
    private long zzb = 0;

    public static /* synthetic */ f zza(zzf zzfVar, Long l10, zzdre zzdreVar, zzfgc zzfgcVar, zzfgq zzfgqVar, JSONObject jSONObject) {
        boolean optBoolean = jSONObject.optBoolean("isSuccessful", false);
        if (optBoolean) {
            zzv.zzp().zzi().zzs(jSONObject.getString("appSettingsJson"));
            if (l10 != null) {
                zzf(zzdreVar, "cld_s", zzv.zzC().elapsedRealtime() - l10.longValue());
            }
        }
        String optString = jSONObject.optString("errorMessage", "");
        if (!TextUtils.isEmpty(optString)) {
            zzfgcVar.zzc(optString);
        }
        zzfgcVar.zzg(optBoolean);
        zzfgqVar.zzc(zzfgcVar.zzm());
        return zzgbs.zzh(null);
    }

    public static final void zzf(zzdre zzdreVar, String str, long j10) {
        if (zzdreVar != null) {
            if (((Boolean) zzbd.zzc().zzb(zzbci.zzmJ)).booleanValue()) {
                zzdrd zza = zzdreVar.zza();
                zza.zzb("action", "lat_init");
                zza.zzb(str, Long.toString(j10));
                zza.zzj();
            }
        }
    }

    public final void zzc(Context context, VersionInfoParcel versionInfoParcel, String str, Runnable runnable, zzfgq zzfgqVar, zzdre zzdreVar, Long l10, boolean z10) {
        zzd(context, versionInfoParcel, true, null, str, null, runnable, zzfgqVar, zzdreVar, l10, z10);
    }

    final void zzd(Context context, VersionInfoParcel versionInfoParcel, boolean z10, zzbyu zzbyuVar, String str, String str2, Runnable runnable, zzfgq zzfgqVar, zzdre zzdreVar, Long l10, boolean z11) {
        PackageInfo packageInfo;
        if (zzv.zzC().elapsedRealtime() - this.zzb < TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Not retrying to fetch app settings");
            return;
        }
        this.zzb = zzv.zzC().elapsedRealtime();
        if (zzbyuVar != null && !TextUtils.isEmpty(zzbyuVar.zzc())) {
            if (zzv.zzC().currentTimeMillis() - zzbyuVar.zza() <= ((Long) zzbd.zzc().zzb(zzbci.zzeq)).longValue() && zzbyuVar.zzi()) {
                return;
            }
        }
        if (context == null) {
            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Context not provided to fetch application settings");
        } else if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            int i12 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("App settings could not be fetched. Required parameters missing");
        } else {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = context;
            }
            this.zza = applicationContext;
            zzfgc zza = zzfgb.zza(context, 4);
            zza.zzi();
            zzboa zza2 = zzv.zzg().zza(this.zza, versionInfoParcel, zzfgqVar);
            zzbnu zzbnuVar = zzbnx.zza;
            zzbnq zza3 = zza2.zza("google.afma.config.fetchAppSettings", zzbnuVar, zzbnuVar);
            try {
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("app_id", str);
                } else if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("ad_unit_id", str2);
                }
                jSONObject.put("is_init", z10);
                jSONObject.put("pn", context.getPackageName());
                zzbbz zzbbzVar = zzbci.zza;
                jSONObject.put("experiment_ids", TextUtils.join(SchemaConstants.SEPARATOR_COMMA, zzbd.zza().zza()));
                jSONObject.put("js", versionInfoParcel.afmaVersion);
                if (((Boolean) zzbd.zzc().zzb(zzbci.zzjD)).booleanValue()) {
                    jSONObject.put("inspector_enabled", z11);
                }
                try {
                    ApplicationInfo applicationInfo = this.zza.getApplicationInfo();
                    if (applicationInfo != null && (packageInfo = Wrappers.packageManager(context).getPackageInfo(applicationInfo.packageName, 0)) != null) {
                        jSONObject.put("version", packageInfo.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    com.google.android.gms.ads.internal.util.zze.zza("Error fetching PackageInfo.");
                }
                f zzb = zza3.zzb(jSONObject);
                zzd zzdVar = new zzd(this, l10, zzdreVar, zza, zzfgqVar);
                zzgcd zzgcdVar = zzbzk.zzg;
                f zzn = zzgbs.zzn(zzb, zzdVar, zzgcdVar);
                if (runnable != null) {
                    zzb.addListener(runnable, zzgcdVar);
                }
                if (l10 != null) {
                    zzb.addListener(new zze(this, zzdreVar, l10), zzgcdVar);
                }
                if (((Boolean) zzbd.zzc().zzb(zzbci.zzhM)).booleanValue()) {
                    zzbzn.zzb(zzn, "ConfigLoader.maybeFetchNewAppSettings");
                } else {
                    zzbzn.zza(zzn, "ConfigLoader.maybeFetchNewAppSettings");
                }
            } catch (Exception e10) {
                int i13 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Error requesting application settings", e10);
                zza.zzh(e10);
                zza.zzg(false);
                zzfgqVar.zzc(zza.zzm());
            }
        }
    }

    public final void zze(Context context, VersionInfoParcel versionInfoParcel, String str, zzbyu zzbyuVar, zzfgq zzfgqVar, boolean z10) {
        String str2;
        if (zzbyuVar != null) {
            str2 = zzbyuVar.zzb();
        } else {
            str2 = null;
        }
        zzd(context, versionInfoParcel, false, zzbyuVar, str2, str, null, zzfgqVar, null, null, z10);
    }
}
