package com.google.android.gms.ads.nonagon.signalgeneration;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbzk;
import com.google.android.gms.internal.ads.zzdrj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final class zzo {
    private final Map zza = new HashMap();
    private final Map zzb = new HashMap();
    private final Context zzc;
    private final zzdrj zzd;
    private final ExecutorService zze;

    public zzo(Context context, zzdrj zzdrjVar, ExecutorService executorService) {
        this.zzc = context;
        this.zzd = zzdrjVar;
        this.zze = executorService;
    }

    public static /* synthetic */ Object zza(zzo zzoVar, AdRequest adRequest, zzp zzpVar) {
        QueryInfo.generate(zzoVar.zzc, AdFormat.BANNER, adRequest, zzpVar);
        return Boolean.TRUE;
    }

    public static /* synthetic */ void zzb(zzo zzoVar, Object obj, Pair pair) {
        boolean z10 = false;
        if (obj instanceof WebView) {
            CookieManager zza = com.google.android.gms.ads.internal.zzv.zzr().zza(zzoVar.zzc);
            if (zza != null) {
                z10 = zza.acceptThirdPartyCookies((WebView) obj);
            }
        }
        Map map = zzoVar.zza;
        Boolean valueOf = Boolean.valueOf(z10);
        zzq zzqVar = (zzq) map.get(valueOf);
        if (zzqVar != null && !zzqVar.zze()) {
            zzoVar.zzi(zzqVar, pair, true);
            return;
        }
        Map map2 = zzoVar.zzb;
        List list = (List) map2.get(valueOf);
        if (list == null) {
            list = new ArrayList();
            map2.put(valueOf, list);
        }
        list.add(pair);
    }

    private final void zzh(boolean z10) {
        Map map = this.zzb;
        Boolean valueOf = Boolean.valueOf(z10);
        if (!map.containsKey(valueOf)) {
            map.put(valueOf, new ArrayList());
            this.zze.submit(new zzm(this, z10));
        }
    }

    private final void zzi(zzq zzqVar, Pair pair, boolean z10) {
        zzqVar.zzd();
        QueryInfo zzb = zzqVar.zzb();
        if (zzb != null) {
            ((QueryInfoGenerationCallback) pair.first).onSuccess(zzb);
        } else {
            ((QueryInfoGenerationCallback) pair.first).onFailure(zzqVar.zzc());
        }
        zzdrj zzdrjVar = this.zzd;
        Pair[] pairArr = new Pair[7];
        boolean z11 = false;
        pairArr[0] = new Pair("se", "query_g");
        pairArr[1] = new Pair("ad_format", AdFormat.BANNER.name());
        pairArr[2] = new Pair("rtype", Integer.toString(6));
        pairArr[3] = new Pair("scar", "true");
        pairArr[4] = new Pair("lat_ms", Long.toString(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis() - ((Long) pair.second).longValue()));
        pairArr[5] = new Pair("sgpc_h", Boolean.toString(z10));
        if (zzqVar.zzb() != null) {
            z11 = true;
        }
        pairArr[6] = new Pair("sgpc_rs", Boolean.toString(z11));
        zzaa.zzd(zzdrjVar, null, "sgpcr", pairArr);
    }

    public final synchronized void zzj(boolean z10, boolean z11) {
        Boolean valueOf;
        Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_6");
        bundle.putBoolean("accept_3p_cookie", z10);
        Map map = this.zza;
        Boolean valueOf2 = Boolean.valueOf(z10);
        zzq zzqVar = (zzq) map.get(valueOf2);
        int i10 = 0;
        if (z11 && zzqVar != null) {
            i10 = zzqVar.zza() + 1;
        }
        zzq zzqVar2 = (zzq) map.get(valueOf2);
        if (zzqVar2 == null) {
            valueOf = null;
        } else {
            valueOf = Boolean.valueOf(zzqVar2.zzf());
        }
        zzp zzpVar = new zzp(this, z10, i10, valueOf, this.zzd);
        AdRequest build = new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, bundle).build();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzlh)).booleanValue()) {
            this.zze.submit(new zzn(this, build, zzpVar));
        } else {
            QueryInfo.generate(this.zzc, AdFormat.BANNER, build, zzpVar);
        }
    }

    public final synchronized void zze() {
        zzh(true);
        zzh(false);
    }

    public final synchronized void zzf(boolean z10, zzq zzqVar) {
        Long l10;
        boolean z11;
        Map map = this.zza;
        Boolean valueOf = Boolean.valueOf(z10);
        zzq zzqVar2 = (zzq) map.get(valueOf);
        if (zzqVar2 == null || zzqVar2.zze() || zzqVar2.zzb() == null || zzqVar.zzb() != null) {
            map.put(valueOf, zzqVar);
        }
        if (zzqVar.zzb() != null) {
            l10 = (Long) zzben.zzf.zze();
        } else {
            l10 = (Long) zzben.zzg.zze();
        }
        long longValue = l10.longValue();
        if (zzqVar.zzb() == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        zzbzk.zzd.schedule(new zzl(this, z10, z11), longValue, TimeUnit.SECONDS);
        Map map2 = this.zzb;
        List<Pair> list = (List) map2.get(valueOf);
        map2.put(valueOf, new ArrayList());
        if (list != null) {
            for (Pair pair : list) {
                zzi(zzqVar, pair, false);
            }
        }
    }

    public final synchronized void zzg(Object obj, QueryInfoGenerationCallback queryInfoGenerationCallback) {
        zzbzk.zzf.execute(new zzk(this, obj, new Pair(queryInfoGenerationCallback, Long.valueOf(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis()))));
    }
}
