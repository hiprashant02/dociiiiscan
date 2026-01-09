package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzesb implements zzesv {
    public static final /* synthetic */ int zzb = 0;
    private static final zzesc zzc = new zzesc(new JSONArray().toString(), new Bundle());
    final String zza;
    private final zzgcd zzd;
    private final ScheduledExecutorService zze;
    private final zzein zzf;
    private final Context zzg;
    private final zzfbp zzh;
    private final zzeij zzi;
    private final zzdou zzj;
    private final zzdtk zzk;
    private final int zzl;

    public zzesb(zzgcd zzgcdVar, ScheduledExecutorService scheduledExecutorService, String str, zzein zzeinVar, Context context, zzfbp zzfbpVar, zzeij zzeijVar, zzdou zzdouVar, zzdtk zzdtkVar, int i10) {
        this.zzd = zzgcdVar;
        this.zze = scheduledExecutorService;
        this.zza = str;
        this.zzf = zzeinVar;
        this.zzg = context;
        this.zzh = zzfbpVar;
        this.zzi = zzeijVar;
        this.zzj = zzdouVar;
        this.zzk = zzdtkVar;
        this.zzl = i10;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzc(zzesb zzesbVar) {
        String str;
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkY)).booleanValue()) {
            str = zzesbVar.zzh.zzf.toLowerCase(Locale.ROOT);
        } else {
            str = zzesbVar.zzh.zzf;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzbP)).booleanValue()) {
            bundle = zzesbVar.zzk.zzg();
        } else {
            bundle = new Bundle();
        }
        ArrayList arrayList = new ArrayList();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzbY)).booleanValue()) {
            zzein zzeinVar = zzesbVar.zzf;
            for (Map.Entry entry : ((zzfwz) zzeinVar.zzb(zzesbVar.zza, str)).entrySet()) {
                String str2 = (String) entry.getKey();
                arrayList.add(zzesbVar.zzg(str2, (List) entry.getValue(), zzesbVar.zzf(str2), true, true));
            }
            zzesbVar.zzi(arrayList, zzeinVar.zzc());
        } else {
            zzesbVar.zzi(arrayList, zzesbVar.zzf.zza(zzesbVar.zza, str));
        }
        return zzgbs.zzb(arrayList).zza(new zzerw(arrayList, bundle), zzesbVar.zzd);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:1|(2:3|(3:5|(2:7|(1:9)(1:12))(3:13|(1:15)|(2:17|(1:19)(1:20))(1:21))|10))|22|23|(0)(0)|10) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x002b, code lost:
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x002c, code lost:
        com.google.android.gms.ads.internal.util.zze.zzb("Couldn't create RTB adapter : ", r13);
        r13 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ com.google.common.util.concurrent.f zzd(com.google.android.gms.internal.ads.zzesb r8, java.lang.String r9, java.util.List r10, android.os.Bundle r11, boolean r12, boolean r13) {
        /*
            com.google.android.gms.internal.ads.zzbzp r7 = new com.google.android.gms.internal.ads.zzbzp
            r7.<init>()
            r0 = 0
            if (r13 == 0) goto L24
            com.google.android.gms.internal.ads.zzbbz r13 = com.google.android.gms.internal.ads.zzbci.zzbQ
            com.google.android.gms.internal.ads.zzbcg r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r13 = r1.zzb(r13)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L24
            com.google.android.gms.internal.ads.zzeij r13 = r8.zzi
            r13.zzb(r9)
            com.google.android.gms.internal.ads.zzbqx r13 = r13.zza(r9)
            goto L32
        L24:
            com.google.android.gms.internal.ads.zzdou r13 = r8.zzj     // Catch: android.os.RemoteException -> L2b
            com.google.android.gms.internal.ads.zzbqx r13 = r13.zzb(r9)     // Catch: android.os.RemoteException -> L2b
            goto L32
        L2b:
            r13 = move-exception
            java.lang.String r1 = "Couldn't create RTB adapter : "
            com.google.android.gms.ads.internal.util.zze.zzb(r1, r13)
            r13 = r0
        L32:
            if (r13 != 0) goto L4c
            com.google.android.gms.internal.ads.zzbbz r8 = com.google.android.gms.internal.ads.zzbci.zzbG
            com.google.android.gms.internal.ads.zzbcg r10 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r8 = r10.zzb(r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L4b
            com.google.android.gms.internal.ads.zzeiq.zzb(r9, r7)
            goto Lb8
        L4b:
            throw r0
        L4c:
            com.google.android.gms.internal.ads.zzeiq r6 = new com.google.android.gms.internal.ads.zzeiq
            com.google.android.gms.common.util.Clock r0 = com.google.android.gms.ads.internal.zzv.zzC()
            long r4 = r0.elapsedRealtime()
            r0 = r6
            r1 = r9
            r2 = r13
            r3 = r7
            r0.<init>(r1, r2, r3, r4)
            com.google.android.gms.internal.ads.zzbbz r9 = com.google.android.gms.internal.ads.zzbci.zzbL
            com.google.android.gms.internal.ads.zzbcg r0 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r9 = r0.zzb(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L8b
            java.util.concurrent.ScheduledExecutorService r9 = r8.zze
            com.google.android.gms.internal.ads.zzesa r0 = new com.google.android.gms.internal.ads.zzesa
            r0.<init>(r6)
            com.google.android.gms.internal.ads.zzbbz r1 = com.google.android.gms.internal.ads.zzbci.zzbE
            com.google.android.gms.internal.ads.zzbcg r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r9.schedule(r0, r1, r3)
        L8b:
            if (r12 == 0) goto Lb5
            com.google.android.gms.internal.ads.zzbbz r9 = com.google.android.gms.internal.ads.zzbci.zzbS
            com.google.android.gms.internal.ads.zzbcg r12 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r9 = r12.zzb(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lb1
            com.google.android.gms.internal.ads.zzgcd r9 = r8.zzd
            com.google.android.gms.internal.ads.zzerx r12 = new com.google.android.gms.internal.ads.zzerx
            r0 = r12
            r1 = r8
            r2 = r13
            r3 = r11
            r4 = r10
            r5 = r6
            r6 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.zza(r12)
            goto Lb8
        Lb1:
            r8.zzh(r13, r11, r10, r6)
            goto Lb8
        Lb5:
            r6.zzd()
        Lb8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzesb.zzd(com.google.android.gms.internal.ads.zzesb, java.lang.String, java.util.List, android.os.Bundle, boolean, boolean):com.google.common.util.concurrent.f");
    }

    public static /* synthetic */ void zze(zzesb zzesbVar, zzbqx zzbqxVar, Bundle bundle, List list, zzeiq zzeiqVar, zzbzp zzbzpVar) {
        try {
            zzesbVar.zzh(zzbqxVar, bundle, list, zzeiqVar);
        } catch (RemoteException e10) {
            zzbzpVar.zzd(e10);
        }
    }

    private final Bundle zzf(String str) {
        Bundle bundle = this.zzh.zzd.zzm;
        if (bundle != null) {
            return bundle.getBundle(str);
        }
        return null;
    }

    private final zzgbj zzg(String str, List list, Bundle bundle, boolean z10, boolean z11) {
        zzery zzeryVar = new zzery(this, str, list, bundle, z10, z11);
        zzgcd zzgcdVar = this.zzd;
        zzgbj zzE = zzgbj.zzE(zzgbs.zzk(zzeryVar, zzgcdVar));
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzbL)).booleanValue()) {
            zzE = (zzgbj) zzgbs.zzo(zzE, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzbE)).longValue(), TimeUnit.MILLISECONDS, this.zze);
        }
        return (zzgbj) zzgbs.zze(zzE, Throwable.class, new zzerz(str), zzgcdVar);
    }

    private final void zzh(zzbqx zzbqxVar, Bundle bundle, List list, zzeiq zzeiqVar) {
        zzbqxVar.zzh(ObjectWrapper.wrap(this.zzg), this.zza, bundle, (Bundle) list.get(0), this.zzh.zze, zzeiqVar);
    }

    private final void zzi(List list, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            zzeir zzeirVar = (zzeir) entry.getValue();
            String str = zzeirVar.zza;
            list.add(zzg(str, Collections.singletonList(zzeirVar.zze), zzf(str), zzeirVar.zzb, zzeirVar.zzc));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 32;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        if (this.zzl == 2) {
            return zzgbs.zzh(zzc);
        }
        zzfbp zzfbpVar = this.zzh;
        if (zzfbpVar.zzr) {
            if (!Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzbR)).split(SchemaConstants.SEPARATOR_COMMA)).contains(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzc(zzfbpVar.zzd)))) {
                return zzgbs.zzh(zzc);
            }
        }
        return zzgbs.zzk(new zzerv(this), this.zzd);
    }
}
