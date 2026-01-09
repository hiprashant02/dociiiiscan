package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbji {
    public static final zzbjj zza = new zzbig();
    public static final zzbjj zzb = new zzbii();
    public static final zzbjj zzc = new zzbil();
    public static final zzbjj zzd = new zzbja();
    public static final zzbjj zze = new zzbjb();
    public static final zzbjj zzf = new zzbim();
    public static final zzbjj zzg = new zzbjc();
    public static final zzbjj zzh = new zzbjd();
    public static final zzbjj zzi = new zzbij();
    public static final zzbjj zzj = new zzbje();
    public static final zzbjj zzk = new zzbjf();
    public static final zzbjj zzl = new zzccg();
    public static final zzbjj zzm = new zzcch();
    public static final zzbjj zzn = new zzbic();
    public static final zzbjz zzo = new zzbjz();
    public static final zzbjj zzp = new zzbjg();
    public static final zzbjj zzq = new zzbjh();
    public static final zzbjj zzr = new zzbin();
    public static final zzbjj zzs = new zzbio();
    public static final zzbjj zzt = new zzbip();
    public static final zzbjj zzu = new zzbiq();
    public static final zzbjj zzv = new zzbir();
    public static final zzbjj zzw = new zzbis();
    public static final zzbjj zzx = new zzbit();
    public static final zzbjj zzy = new zzbiu();
    public static final zzbjj zzz = new zzbiv();
    public static final zzbjj zzA = new zzbiw();
    public static final zzbjj zzB = new zzbiy();
    public static final zzbjj zzC = new zzbiz();

    public static com.google.common.util.concurrent.f zza(zzcel zzcelVar, String str) {
        Uri parse = Uri.parse(str);
        try {
            zzauy zzI = zzcelVar.zzI();
            zzfbt zzS = zzcelVar.zzS();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzmc)).booleanValue() && zzS != null) {
                if (zzI != null && zzI.zzf(parse)) {
                    parse = zzS.zza(parse, zzcelVar.getContext(), zzcelVar.zzF(), zzcelVar.zzi());
                }
            } else if (zzI != null && zzI.zzf(parse)) {
                parse = zzI.zza(parse, zzcelVar.getContext(), zzcelVar.zzF(), zzcelVar.zzi());
            }
        } catch (zzauz unused) {
            String concat = "Unable to append parameter to URL: ".concat(str);
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(concat);
        }
        Map hashMap = new HashMap();
        if (zzcelVar.zzD() != null) {
            hashMap = zzcelVar.zzD().zzaw;
        }
        String zzb2 = zzbxy.zzb(parse, zzcelVar.getContext(), hashMap);
        long longValue = ((Long) zzbeh.zze.zze()).longValue();
        if (longValue > 0 && longValue <= 251310000) {
            zzgbj zzE = zzgbj.zzE(zzcelVar.zzT());
            zzbid zzbidVar = new zzbid();
            zzgcd zzgcdVar = zzbzk.zzg;
            return (zzgbj) zzgbs.zze((zzgbj) zzgbs.zzm((zzgbj) zzgbs.zze(zzE, Throwable.class, zzbidVar, zzgcdVar), new zzbie(zzb2), zzgcdVar), Throwable.class, new zzbif(zzb2), zzgcdVar);
        }
        return zzgbs.zzh(zzb2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:(3:10|11|12)|(12:50|51|15|(10:17|(1:19)|20|(1:22)|23|(1:25)|26|(1:28)|29|(2:31|(1:33)))|34|35|36|(1:38)|39|40|42|43)|14|15|(0)|34|35|36|(0)|39|40|42|43|8) */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00cc, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x00cd, code lost:
        com.google.android.gms.ads.internal.zzv.zzp().zzw(r0, r8.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x00e1, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x00e2, code lost:
        r0 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh("Error constructing openable urls response.", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void zzb(com.google.android.gms.internal.ads.zzcfs r16, java.util.Map r17) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbji.zzb(com.google.android.gms.internal.ads.zzcfs, java.util.Map):void");
    }

    public static void zzc(Map map, zzddc zzddcVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkP)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("1") && zzddcVar != null) {
            zzddcVar.zzdd();
        }
    }
}
