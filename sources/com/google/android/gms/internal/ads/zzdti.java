package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.ironsource.f4;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdti {
    private final Context zzf;
    private final WeakReference zzg;
    private final zzdou zzh;
    private final Executor zzi;
    private final Executor zzj;
    private final ScheduledExecutorService zzk;
    private final zzdrp zzl;
    private final VersionInfoParcel zzm;
    private final zzdcb zzo;
    private final zzfgq zzp;
    private boolean zza = false;
    private boolean zzb = false;
    private boolean zzc = false;
    private final zzbzp zze = new zzbzp();
    private final Map zzn = new ConcurrentHashMap();
    private boolean zzq = true;
    private final long zzd = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();

    public zzdti(Executor executor, Context context, WeakReference weakReference, Executor executor2, zzdou zzdouVar, ScheduledExecutorService scheduledExecutorService, zzdrp zzdrpVar, VersionInfoParcel versionInfoParcel, zzdcb zzdcbVar, zzfgq zzfgqVar) {
        this.zzh = zzdouVar;
        this.zzf = context;
        this.zzg = weakReference;
        this.zzi = executor2;
        this.zzk = scheduledExecutorService;
        this.zzj = executor;
        this.zzl = zzdrpVar;
        this.zzm = versionInfoParcel;
        this.zzo = zzdcbVar;
        this.zzp = zzfgqVar;
        zzv("com.google.android.gms.ads.MobileAds", false, "", 0);
    }

    public static /* synthetic */ Object zzf(zzdti zzdtiVar, zzfgc zzfgcVar) {
        zzdtiVar.zze.zzc(Boolean.TRUE);
        zzfgcVar.zzg(true);
        zzdtiVar.zzp.zzc(zzfgcVar.zzm());
        return null;
    }

    public static /* synthetic */ void zzi(zzdti zzdtiVar, Object obj, zzbzp zzbzpVar, String str, long j10, zzfgc zzfgcVar) {
        synchronized (obj) {
            if (!zzbzpVar.isDone()) {
                zzdtiVar.zzv(str, false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - j10));
                zzdtiVar.zzl.zzb(str, f4.f24321f);
                zzdtiVar.zzo.zzb(str, f4.f24321f);
                zzfgq zzfgqVar = zzdtiVar.zzp;
                zzfgcVar.zzc("Timeout");
                zzfgcVar.zzg(false);
                zzfgqVar.zzc(zzfgcVar.zzm());
                zzbzpVar.zzc(Boolean.FALSE);
            }
        }
    }

    public static /* synthetic */ void zzj(zzdti zzdtiVar) {
        zzdtiVar.zzl.zze();
        zzdtiVar.zzo.zze();
        zzdtiVar.zzb = true;
    }

    public static /* synthetic */ void zzl(zzdti zzdtiVar) {
        synchronized (zzdtiVar) {
            if (zzdtiVar.zzc) {
                return;
            }
            zzdtiVar.zzv("com.google.android.gms.ads.MobileAds", false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - zzdtiVar.zzd));
            zzdtiVar.zzl.zzb("com.google.android.gms.ads.MobileAds", f4.f24321f);
            zzdtiVar.zzo.zzb("com.google.android.gms.ads.MobileAds", f4.f24321f);
            zzdtiVar.zze.zzd(new Exception());
        }
    }

    public static /* synthetic */ void zzm(zzdti zzdtiVar, String str, zzbll zzbllVar, zzfcn zzfcnVar, List list) {
        try {
            try {
                if (Objects.equals(str, "com.google.ads.mediation.admob.AdMobAdapter")) {
                    zzbllVar.zzf();
                    return;
                }
                Context context = (Context) zzdtiVar.zzg.get();
                if (context == null) {
                    context = zzdtiVar.zzf;
                }
                zzfcnVar.zzi(context, zzbllVar, list);
            } catch (RemoteException e10) {
                int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("", e10);
            }
        } catch (RemoteException e11) {
            throw new zzfuu(e11);
        } catch (zzfbw unused) {
            zzbllVar.zze("Failed to initialize adapter. " + str + " does not implement the initialize() method.");
        }
    }

    public static /* bridge */ /* synthetic */ void zzo(zzdti zzdtiVar, String str) {
        Context context = zzdtiVar.zzf;
        int i10 = 5;
        zzfgc zza = zzfgb.zza(context, 5);
        zza.zzi();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str).getJSONObject("initializer_settings").getJSONObject("config");
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                zzfgc zza2 = zzfgb.zza(context, i10);
                zza2.zzi();
                zza2.zzd(next);
                Object obj = new Object();
                zzbzp zzbzpVar = new zzbzp();
                com.google.common.util.concurrent.f zzo = zzgbs.zzo(zzbzpVar, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzca)).longValue(), TimeUnit.SECONDS, zzdtiVar.zzk);
                zzdtiVar.zzl.zzc(next);
                zzdtiVar.zzo.zzc(next);
                long elapsedRealtime = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();
                Context context2 = context;
                JSONObject jSONObject2 = jSONObject;
                zzo.addListener(new zzdsy(zzdtiVar, obj, zzbzpVar, next, elapsedRealtime, zza2), zzdtiVar.zzi);
                arrayList.add(zzo);
                zzdth zzdthVar = new zzdth(zzdtiVar, obj, next, elapsedRealtime, zza2, zzbzpVar);
                JSONObject optJSONObject = jSONObject2.optJSONObject(next);
                ArrayList arrayList2 = new ArrayList();
                if (optJSONObject != null) {
                    try {
                        JSONArray jSONArray = optJSONObject.getJSONArray("data");
                        int i11 = 0;
                        while (i11 < jSONArray.length()) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i11);
                            String optString = jSONObject3.optString("format", "");
                            JSONObject optJSONObject2 = jSONObject3.optJSONObject("data");
                            Bundle bundle = new Bundle();
                            if (optJSONObject2 != null) {
                                Iterator<String> keys2 = optJSONObject2.keys();
                                while (keys2.hasNext()) {
                                    String next2 = keys2.next();
                                    bundle.putString(next2, optJSONObject2.optString(next2, ""));
                                    jSONArray = jSONArray;
                                }
                            }
                            JSONArray jSONArray2 = jSONArray;
                            arrayList2.add(new zzblr(optString, bundle));
                            i11++;
                            jSONArray = jSONArray2;
                        }
                    } catch (JSONException unused) {
                    }
                }
                zzdtiVar.zzv(next, false, "", 0);
                try {
                    zzdtiVar.zzj.execute(new zzdtd(zzdtiVar, next, zzdthVar, zzdtiVar.zzh.zzc(next, new JSONObject()), arrayList2));
                } catch (zzfbw e10) {
                    try {
                        String str2 = "Failed to create Adapter.";
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzmZ)).booleanValue()) {
                            str2 = "Failed to create Adapter." + TokenAuthenticationScheme.SCHEME_DELIMITER + e10.getMessage();
                        }
                        zzdthVar.zze(str2);
                    } catch (RemoteException e11) {
                        int i12 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("", e11);
                    }
                }
                jSONObject = jSONObject2;
                context = context2;
                i10 = 5;
            }
            zzgbs.zza(arrayList).zza(new zzdsz(zzdtiVar, zza), zzdtiVar.zzi);
        } catch (JSONException e12) {
            com.google.android.gms.ads.internal.util.zze.zzb("Malformed CLD response", e12);
            zzdtiVar.zzo.zza("MalformedJson");
            zzdtiVar.zzl.zza("MalformedJson");
            zzdtiVar.zze.zzd(e12);
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e12, "AdapterInitializer.updateAdapterStatus");
            zzfgq zzfgqVar = zzdtiVar.zzp;
            zza.zzh(e12);
            zza.zzg(false);
            zzfgqVar.zzc(zza.zzm());
        }
    }

    private final synchronized com.google.common.util.concurrent.f zzu() {
        String zzc = com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zzc();
        if (!TextUtils.isEmpty(zzc)) {
            return zzgbs.zzh(zzc);
        }
        zzbzp zzbzpVar = new zzbzp();
        com.google.android.gms.ads.internal.zzv.zzp().zzi().zzo(new zzdta(this, zzbzpVar));
        return zzbzpVar;
    }

    public final void zzv(String str, boolean z10, String str2, int i10) {
        this.zzn.put(str, new zzblh(str, z10, i10, str2));
    }

    public final List zzg() {
        ArrayList arrayList = new ArrayList();
        Map map = this.zzn;
        for (String str : map.keySet()) {
            zzblh zzblhVar = (zzblh) map.get(str);
            arrayList.add(new zzblh(str, zzblhVar.zzb, zzblhVar.zzc, zzblhVar.zzd));
        }
        return arrayList;
    }

    public final void zzq() {
        this.zzq = false;
    }

    public final void zzr() {
        if (!((Boolean) zzbeo.zza.zze()).booleanValue()) {
            if (this.zzm.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzbZ)).intValue() && this.zzq) {
                if (!this.zza) {
                    synchronized (this) {
                        if (this.zza) {
                            return;
                        }
                        this.zzl.zzf();
                        this.zzo.zzf();
                        zzbzp zzbzpVar = this.zze;
                        zzdte zzdteVar = new zzdte(this);
                        Executor executor = this.zzi;
                        zzbzpVar.addListener(zzdteVar, executor);
                        this.zza = true;
                        com.google.common.util.concurrent.f zzu = zzu();
                        this.zzk.schedule(new zzdsx(this), ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcb)).longValue(), TimeUnit.SECONDS);
                        zzgbs.zzr(zzu, new zzdtg(this), executor);
                        return;
                    }
                }
                return;
            }
        }
        if (!this.zza) {
            zzv("com.google.android.gms.ads.MobileAds", true, "", 0);
            this.zze.zzc(Boolean.FALSE);
            this.zza = true;
            this.zzb = true;
        }
    }

    public final void zzs(zzblo zzbloVar) {
        this.zze.addListener(new zzdtb(this, zzbloVar), this.zzj);
    }

    public final boolean zzt() {
        return this.zzb;
    }
}
