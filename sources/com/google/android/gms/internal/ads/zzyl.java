package com.google.android.gms.internal.ads;

import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzyl extends zzyi {
    private final boolean zze;
    private final zzyb zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final boolean zzs;
    private final boolean zzt;
    private final int zzu;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00fa A[EDGE_INSN: B:142:0x00fa->B:77:0x00fa ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzyl(int r5, com.google.android.gms.internal.ads.zzbm r6, int r7, com.google.android.gms.internal.ads.zzyb r8, int r9, java.lang.String r10, int r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzyl.<init>(int, com.google.android.gms.internal.ads.zzbm, int, com.google.android.gms.internal.ads.zzyb, int, java.lang.String, int, boolean):void");
    }

    public static /* synthetic */ int zza(zzyl zzylVar, zzyl zzylVar2) {
        zzfyh zzfyhVar;
        zzfyh zza;
        if (!zzylVar.zze || !zzylVar.zzh) {
            zzfyhVar = zzyn.zzc;
            zza = zzfyhVar.zza();
        } else {
            zza = zzyn.zzc;
        }
        zzfwl zzj = zzfwl.zzj();
        boolean z10 = zzylVar.zzf.zzB;
        return zzj.zzc(Integer.valueOf(zzylVar.zzk), Integer.valueOf(zzylVar2.zzk), zza).zzc(Integer.valueOf(zzylVar.zzj), Integer.valueOf(zzylVar2.zzj), zza).zza();
    }

    public static /* synthetic */ int zzd(zzyl zzylVar, zzyl zzylVar2) {
        zzfwl zzc = zzfwl.zzj().zzd(zzylVar.zzh, zzylVar2.zzh).zzc(Integer.valueOf(zzylVar.zzm), Integer.valueOf(zzylVar2.zzm), zzfyh.zzc().zza()).zzb(zzylVar.zzn, zzylVar2.zzn).zzb(zzylVar.zzo, zzylVar2.zzo).zzd(zzylVar.zzp, zzylVar2.zzp).zzb(zzylVar.zzq, zzylVar2.zzq).zzd(zzylVar.zzi, zzylVar2.zzi).zzd(zzylVar.zze, zzylVar2.zze).zzd(zzylVar.zzg, zzylVar2.zzg).zzc(Integer.valueOf(zzylVar.zzl), Integer.valueOf(zzylVar2.zzl), zzfyh.zzc().zza());
        boolean z10 = zzylVar.zzs;
        zzfwl zzd = zzc.zzd(z10, zzylVar2.zzs);
        boolean z11 = zzylVar.zzt;
        zzfwl zzd2 = zzd.zzd(z11, zzylVar2.zzt);
        if (z10 && z11) {
            zzd2 = zzd2.zzb(zzylVar.zzu, zzylVar2.zzu);
        }
        return zzd2.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzyi
    public final int zzb() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzyi
    public final /* bridge */ /* synthetic */ boolean zzc(zzyi zzyiVar) {
        zzyl zzylVar = (zzyl) zzyiVar;
        if (Objects.equals(this.zzd.zzo, zzylVar.zzd.zzo)) {
            boolean z10 = this.zzf.zzJ;
            if (this.zzs == zzylVar.zzs && this.zzt == zzylVar.zzt) {
                return true;
            }
            return false;
        }
        return false;
    }
}
