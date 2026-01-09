package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdyu extends zzbul {
    private final Context zza;
    private final zzgcd zzb;
    private final zzdzc zzc;
    private final zzckk zzd;
    private final ArrayDeque zze;
    private final zzfgq zzf;
    private final zzbvg zzg;

    public zzdyu(Context context, zzgcd zzgcdVar, zzbvg zzbvgVar, zzckk zzckkVar, zzdzc zzdzcVar, ArrayDeque arrayDeque, zzdyz zzdyzVar, zzfgq zzfgqVar) {
        zzbci.zza(context);
        this.zza = context;
        this.zzb = zzgcdVar;
        this.zzg = zzbvgVar;
        this.zzc = zzdzcVar;
        this.zzd = zzckkVar;
        this.zze = arrayDeque;
        this.zzf = zzfgqVar;
    }

    public static /* synthetic */ InputStream zzk(zzdyu zzdyuVar, com.google.common.util.concurrent.f fVar, com.google.common.util.concurrent.f fVar2, zzbuy zzbuyVar, zzfgc zzfgcVar) {
        String zze = ((zzbva) fVar.get()).zze();
        String str = zzbuyVar.zzh;
        zzdyuVar.zzo(new zzdyr((zzbva) fVar.get(), (JSONObject) fVar2.get(), str, zze, zzfgcVar));
        return new ByteArrayInputStream(zze.getBytes(StandardCharsets.UTF_8));
    }

    private final synchronized zzdyr zzl(String str) {
        Iterator it2 = this.zze.iterator();
        while (it2.hasNext()) {
            zzdyr zzdyrVar = (zzdyr) it2.next();
            if (zzdyrVar.zzc.equals(str)) {
                it2.remove();
                return zzdyrVar;
            }
        }
        return null;
    }

    private static com.google.common.util.concurrent.f zzm(com.google.common.util.concurrent.f fVar, zzfft zzfftVar, zzboa zzboaVar, zzfgn zzfgnVar, zzfgc zzfgcVar) {
        zzbnq zza = zzboaVar.zza("AFMA_getAdDictionary", zzbnx.zza, new zzdyl());
        zzfgm.zzd(fVar, zzfgcVar);
        zzfez zza2 = zzfftVar.zzb(zzffn.BUILD_URL, fVar).zzf(zza).zza();
        zzfgm.zzc(zza2, zzfgnVar, zzfgcVar);
        return zza2;
    }

    private static com.google.common.util.concurrent.f zzn(zzbuy zzbuyVar, zzfft zzfftVar, zzety zzetyVar) {
        zzdyf zzdyfVar = new zzdyf(zzetyVar, zzbuyVar);
        return zzfftVar.zzb(zzffn.GMS_SIGNALS, zzgbs.zzh(zzbuyVar.zza)).zzf(zzdyfVar).zze(new zzdyg()).zza();
    }

    private final synchronized void zzo(zzdyr zzdyrVar) {
        zzp();
        this.zze.addLast(zzdyrVar);
    }

    private final synchronized void zzp() {
        int intValue = ((Long) zzbep.zzb.zze()).intValue();
        while (true) {
            ArrayDeque arrayDeque = this.zze;
            if (arrayDeque.size() >= intValue) {
                arrayDeque.removeFirst();
            }
        }
    }

    private final void zzq(com.google.common.util.concurrent.f fVar, zzbuq zzbuqVar, zzbuy zzbuyVar) {
        zzgbs.zzr(zzgbs.zzn(fVar, new zzdym(this), zzbzk.zza), new zzdyq(this, zzbuyVar, zzbuqVar), zzbzk.zzg);
    }

    public final com.google.common.util.concurrent.f zzb(zzbuy zzbuyVar, int i10) {
        if (!((Boolean) zzbep.zza.zze()).booleanValue()) {
            return zzgbs.zzg(new Exception("Split request is disabled."));
        }
        zzfdj zzfdjVar = zzbuyVar.zzi;
        if (zzfdjVar == null) {
            return zzgbs.zzg(new Exception("Pool configuration missing from request."));
        }
        if (zzfdjVar.zzc != 0 && zzfdjVar.zzd != 0) {
            Context context = this.zza;
            zzboa zzb = com.google.android.gms.ads.internal.zzv.zzg().zzb(context, VersionInfoParcel.forPackage(), this.zzf);
            zzety zzq = this.zzd.zzq(zzbuyVar, i10);
            zzfft zze = zzq.zze();
            com.google.common.util.concurrent.f zzn = zzn(zzbuyVar, zze, zzq);
            zzfgn zzf = zzq.zzf();
            zzfgc zza = zzfgb.zza(context, 9);
            com.google.common.util.concurrent.f zzm = zzm(zzn, zze, zzb, zzf, zza);
            return zze.zza(zzffn.GET_URL_AND_CACHE_KEY, zzn, zzm).zza(new zzdyj(this, zzm, zzn, zzbuyVar, zza)).zza();
        }
        return zzgbs.zzg(new Exception("Caching is disabled."));
    }

    public final com.google.common.util.concurrent.f zzc(zzbuy zzbuyVar, int i10) {
        zzdyr zzl;
        zzfgc zzfgcVar;
        zzfez zza;
        zzbnr zzg = com.google.android.gms.ads.internal.zzv.zzg();
        Context context = this.zza;
        zzboa zzb = zzg.zzb(context, VersionInfoParcel.forPackage(), this.zzf);
        zzety zzq = this.zzd.zzq(zzbuyVar, i10);
        zzbnq zza2 = zzb.zza("google.afma.response.normalize", zzdyt.zza, zzbnx.zzb);
        if (!((Boolean) zzbep.zza.zze()).booleanValue()) {
            String str = zzbuyVar.zzj;
            zzl = null;
            if (str != null && !str.isEmpty()) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but split request is disabled.");
            }
        } else {
            zzl = zzl(zzbuyVar.zzh);
            if (zzl == null) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but no matching parameters were found.");
            }
        }
        if (zzl == null) {
            zzfgcVar = zzfgb.zza(context, 9);
        } else {
            zzfgcVar = zzl.zzd;
        }
        zzfgn zzf = zzq.zzf();
        zzf.zzd(zzbuyVar.zza.getStringArrayList("ad_types"));
        zzdzb zzdzbVar = new zzdzb(zzbuyVar.zzg, zzf, zzfgcVar);
        zzdyy zzdyyVar = new zzdyy(context, zzbuyVar.zzb.afmaVersion, this.zzg, i10);
        zzfft zze = zzq.zze();
        zzfgc zza3 = zzfgb.zza(context, 11);
        if (zzl == null) {
            com.google.common.util.concurrent.f zzn = zzn(zzbuyVar, zze, zzq);
            com.google.common.util.concurrent.f zzm = zzm(zzn, zze, zzb, zzf, zzfgcVar);
            zzfgc zza4 = zzfgb.zza(context, 10);
            zzfez zza5 = zze.zza(zzffn.HTTP, zzm, zzn).zza(new zzdyh(zzm, zzbuyVar, zzn)).zze(zzdzbVar).zze(new zzfgi(zza4)).zze(zzdyyVar).zza();
            zzfgm.zza(zza5, zzf, zza4);
            zzfgm.zzd(zza5, zza3);
            zza = zze.zza(zzffn.PRE_PROCESS, zzn, zzm, zza5).zza(new zzdyi(zzbuyVar, zza5, zzn, zzm)).zzf(zza2).zza();
        } else {
            zzdza zzdzaVar = new zzdza(zzl.zzb, zzl.zza);
            zzfgc zza6 = zzfgb.zza(context, 10);
            zzfez zza7 = zze.zzb(zzffn.HTTP, zzgbs.zzh(zzdzaVar)).zze(zzdzbVar).zze(new zzfgi(zza6)).zze(zzdyyVar).zza();
            zzfgm.zza(zza7, zzf, zza6);
            com.google.common.util.concurrent.f zzh = zzgbs.zzh(zzl);
            zzfgm.zzd(zza7, zza3);
            zza = zze.zza(zzffn.PRE_PROCESS, zza7, zzh).zza(new zzdye(zza7, zzh)).zzf(zza2).zza();
        }
        zzfgm.zza(zza, zzf, zza3);
        return zza;
    }

    public final com.google.common.util.concurrent.f zzd(zzbuy zzbuyVar, int i10) {
        zzbnr zzg = com.google.android.gms.ads.internal.zzv.zzg();
        Context context = this.zza;
        zzboa zzb = zzg.zzb(context, VersionInfoParcel.forPackage(), this.zzf);
        if (!((Boolean) zzbeu.zza.zze()).booleanValue()) {
            return zzgbs.zzg(new Exception("Signal collection disabled."));
        }
        zzety zzq = this.zzd.zzq(zzbuyVar, i10);
        zzesy zza = zzq.zza();
        zzbnq zza2 = zzb.zza("google.afma.request.getSignals", zzbnx.zza, zzbnx.zzb);
        zzfgc zza3 = zzfgb.zza(context, 22);
        zzfft zze = zzq.zze();
        zzffn zzffnVar = zzffn.GET_SIGNALS;
        Bundle bundle = zzbuyVar.zza;
        zzfez zza4 = zze.zzb(zzffnVar, zzgbs.zzh(bundle)).zze(new zzfgi(zza3)).zzf(new zzdyn(zza, zzbuyVar)).zzb(zzffn.JS_SIGNALS).zzf(zza2).zza();
        zzfgn zzf = zzq.zzf();
        zzf.zzd(bundle.getStringArrayList("ad_types"));
        zzf.zzf(bundle.getBundle("extras"));
        zzfgm.zzb(zza4, zzf, zza3);
        if (((Boolean) zzbei.zzf.zze()).booleanValue()) {
            zzdzc zzdzcVar = this.zzc;
            Objects.requireNonNull(zzdzcVar);
            zza4.addListener(new zzdyk(zzdzcVar), this.zzb);
        }
        return zza4;
    }

    @Override // com.google.android.gms.internal.ads.zzbum
    public final void zze(zzbuy zzbuyVar, zzbuq zzbuqVar) {
        zzq(zzb(zzbuyVar, Binder.getCallingUid()), zzbuqVar, zzbuyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbum
    public final void zzf(zzbuy zzbuyVar, zzbuq zzbuqVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcq)).booleanValue() && (bundle = zzbuyVar.zzm) != null) {
            bundle.putLong(zzdqm.SERVICE_CONNECTED.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzq(zzd(zzbuyVar, Binder.getCallingUid()), zzbuqVar, zzbuyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbum
    public final void zzg(zzbuy zzbuyVar, zzbuq zzbuqVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcq)).booleanValue() && (bundle = zzbuyVar.zzm) != null) {
            bundle.putLong(zzdqm.SERVICE_CONNECTED.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        com.google.common.util.concurrent.f zzc = zzc(zzbuyVar, Binder.getCallingUid());
        zzq(zzc, zzbuqVar, zzbuyVar);
        if (((Boolean) zzbei.zze.zze()).booleanValue()) {
            zzdzc zzdzcVar = this.zzc;
            Objects.requireNonNull(zzdzcVar);
            zzc.addListener(new zzdyk(zzdzcVar), this.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbum
    public final void zzh(String str, zzbuq zzbuqVar) {
        zzq(zzj(str), zzbuqVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbum
    public final void zzi(zzbui zzbuiVar, zzbur zzburVar) {
        if (!((Boolean) zzbew.zza.zze()).booleanValue()) {
            try {
                zzburVar.zzf("", zzbuiVar);
                return;
            } catch (RemoteException e10) {
                com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e10);
                return;
            }
        }
        this.zzd.zzD();
        String str = zzbuiVar.zza;
        zzgbs.zzr(zzgbs.zzh(null), new zzdyo(this, zzburVar, zzbuiVar), zzbzk.zzg);
    }

    public final com.google.common.util.concurrent.f zzj(String str) {
        if (!((Boolean) zzbep.zza.zze()).booleanValue()) {
            return zzgbs.zzg(new Exception("Split request is disabled."));
        }
        zzdyp zzdypVar = new zzdyp(this);
        if (zzl(str) == null) {
            return zzgbs.zzg(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str))));
        }
        return zzgbs.zzh(zzdypVar);
    }
}
