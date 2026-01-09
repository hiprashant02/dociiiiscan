package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.InputEvent;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzclx {
    zzbtx zza;
    zzbtx zzb;
    private final Context zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;
    private final zzecb zze;
    private final zzdoj zzf;
    private final zzgcd zzg;
    private final Executor zzh;
    private final ScheduledExecutorService zzi;

    public zzclx(Context context, com.google.android.gms.ads.internal.util.zzg zzgVar, zzecb zzecbVar, zzdoj zzdojVar, zzgcd zzgcdVar, zzgcd zzgcdVar2, ScheduledExecutorService scheduledExecutorService) {
        this.zzc = context;
        this.zzd = zzgVar;
        this.zze = zzecbVar;
        this.zzf = zzdojVar;
        this.zzg = zzgcdVar;
        this.zzh = zzgcdVar2;
        this.zzi = scheduledExecutorService;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzb(zzclx zzclxVar, Uri.Builder builder, String str, InputEvent inputEvent, Integer num) {
        if (num.intValue() == 1) {
            Uri.Builder buildUpon = builder.build().buildUpon();
            buildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkp), "1");
            buildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzko), "12");
            if (str.contains((CharSequence) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkq))) {
                buildUpon.authority((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkr));
            }
            return (zzgbj) zzgbs.zzn(zzgbj.zzE(zzclxVar.zze.zzb(buildUpon.build(), inputEvent)), new zzclt(builder), zzclxVar.zzh);
        }
        builder.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzko), "10");
        return zzgbs.zzh(builder.toString());
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzc(zzclx zzclxVar, String str, Throwable th2) {
        zzclxVar.zzg.zza(new zzclq(zzclxVar, th2));
        return zzgbs.zzh(str);
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzd(zzclx zzclxVar, Uri.Builder builder, Throwable th2) {
        zzclxVar.zzg.zza(new zzclp(zzclxVar, th2));
        builder.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzko), "9");
        return zzgbs.zzh(builder.toString());
    }

    public static /* synthetic */ void zzg(zzclx zzclxVar, Throwable th2) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkt)).booleanValue()) {
            zzbtx zzc = zzbtv.zzc(zzclxVar.zzc);
            zzclxVar.zzb = zzc;
            zzc.zzh(th2, "AttributionReporting.getUpdatedUrlAndRegisterSource");
            return;
        }
        zzbtx zza = zzbtv.zza(zzclxVar.zzc);
        zzclxVar.zza = zza;
        zza.zzh(th2, "AttributionReportingSampled.getUpdatedUrlAndRegisterSource");
    }

    public static /* synthetic */ void zzh(zzclx zzclxVar, Throwable th2) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkt)).booleanValue()) {
            zzbtx zzc = zzbtv.zzc(zzclxVar.zzc);
            zzclxVar.zzb = zzc;
            zzc.zzh(th2, "AttributionReporting");
            return;
        }
        zzbtx zza = zzbtv.zza(zzclxVar.zzc);
        zzclxVar.zza = zza;
        zza.zzh(th2, "AttributionReportingSampled");
    }

    public static boolean zzj(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains((CharSequence) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkm));
    }

    private final com.google.common.util.concurrent.f zzk(String str, InputEvent inputEvent, Random random) {
        try {
            if (str.contains((CharSequence) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkm)) && !this.zzd.zzN()) {
                Uri.Builder buildUpon = Uri.parse(str).buildUpon();
                buildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkn), String.valueOf(random.nextInt(Integer.MAX_VALUE)));
                if (inputEvent == null) {
                    buildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzko), "11");
                    return zzgbs.zzh(buildUpon.toString());
                }
                return (zzgbj) zzgbs.zzf((zzgbj) zzgbs.zzn(zzgbj.zzE(this.zze.zza()), new zzclr(this, buildUpon, str, inputEvent), this.zzh), Throwable.class, new zzcls(this, buildUpon), this.zzg);
            }
            return zzgbs.zzh(str);
        } catch (Exception e10) {
            return zzgbs.zzg(e10);
        }
    }

    public final com.google.common.util.concurrent.f zze(String str, Random random) {
        if (TextUtils.isEmpty(str)) {
            return zzgbs.zzh(str);
        }
        return zzgbs.zzf(zzk(str, this.zzf.zza(), random), Throwable.class, new zzclo(this, str), this.zzg);
    }

    public final void zzi(String str, zzfio zzfioVar, Random random, com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.google.common.util.concurrent.f zzk = zzk(str, this.zzf.zza(), random);
        zzbbz zzbbzVar = zzbci.zzks;
        zzgbs.zzr(zzgbs.zzo(zzk, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).intValue(), TimeUnit.MILLISECONDS, this.zzi), new zzclw(this, zzfioVar, str, zzvVar), this.zzg);
    }
}
