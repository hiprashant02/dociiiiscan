package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzesy {
    private final Context zza;
    private final Set zzb;
    private final Executor zzc;
    private final zzfgn zzd;
    private final zzdre zze;
    private long zzf = 0;
    private int zzg = 0;

    public zzesy(Context context, Executor executor, Set set, zzfgn zzfgnVar, zzdre zzdreVar) {
        this.zza = context;
        this.zzc = executor;
        this.zzb = set;
        this.zzd = zzfgnVar;
        this.zze = zzdreVar;
    }

    public static /* synthetic */ void zzb(zzesy zzesyVar, long j10, zzesv zzesvVar, Bundle bundle) {
        long elapsedRealtime = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - j10;
        if (((Boolean) zzbek.zza.zze()).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zza("Signal runtime (ms) : " + zzfun.zzc(zzesvVar.getClass().getCanonicalName()) + " = " + elapsedRealtime);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcq)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcu)).booleanValue()) {
                synchronized (zzesyVar) {
                    bundle.putLong("sig" + zzesvVar.zza(), elapsedRealtime);
                }
            }
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzco)).booleanValue()) {
            return;
        }
        zzdrd zza = zzesyVar.zze.zza();
        zza.zzb("action", "lat_ms");
        zza.zzb("lat_grp", "sig_lat_grp");
        zza.zzb("lat_id", String.valueOf(zzesvVar.zza()));
        zza.zzb("clat_ms", String.valueOf(elapsedRealtime));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcp)).booleanValue()) {
            synchronized (zzesyVar) {
                zzesyVar.zzg++;
            }
            zza.zzb("seq_num", com.google.android.gms.ads.internal.zzv.zzp().zzh().zzd());
            synchronized (zzesyVar) {
                if (zzesyVar.zzg == zzesyVar.zzb.size() && zzesyVar.zzf != 0) {
                    zzesyVar.zzg = 0;
                    String valueOf = String.valueOf(com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - zzesyVar.zzf);
                    if (zzesvVar.zza() > 39 && zzesvVar.zza() < 52) {
                        zza.zzb("lat_gmssg", valueOf);
                    } else {
                        zza.zzb("lat_clsg", valueOf);
                    }
                }
            }
        }
        zza.zzk();
    }

    public final com.google.common.util.concurrent.f zza(Object obj, Bundle bundle, boolean z10) {
        zzfgc zza = zzfgb.zza(this.zza, 8);
        zza.zzi();
        Set<zzesv> set = this.zzb;
        ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        zzbbz zzbbzVar = zzbci.zzlO;
        if (!((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).split(SchemaConstants.SEPARATOR_COMMA));
        }
        List list = arrayList2;
        this.zzf = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();
        Bundle bundle2 = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcq)).booleanValue() && bundle != null) {
            long currentTimeMillis = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
            if (obj instanceof zzcue) {
                bundle.putLong(zzdqm.CLIENT_SIGNALS_START.zza(), currentTimeMillis);
            } else {
                bundle.putLong(zzdqm.GMS_SIGNALS_START.zza(), currentTimeMillis);
            }
        }
        for (zzesv zzesvVar : set) {
            if (!list.contains(String.valueOf(zzesvVar.zza()))) {
                long elapsedRealtime = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();
                com.google.common.util.concurrent.f zzb = zzesvVar.zzb();
                zzb.addListener(new zzesw(this, elapsedRealtime, zzesvVar, bundle2), zzbzk.zzg);
                arrayList.add(zzb);
            }
        }
        com.google.common.util.concurrent.f zza2 = zzgbs.zzb(arrayList).zza(new zzesx(arrayList, obj, z10, bundle, bundle2), this.zzc);
        if (zzfgq.zza()) {
            zzfgm.zza(zza2, this.zzd, zza);
        }
        return zza2;
    }
}
