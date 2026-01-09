package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzxx extends zzyi implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final String zzg;
    private final zzyb zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final boolean zzu;
    private final boolean zzv;
    private final boolean zzw;

    /* JADX WARN: Removed duplicated region for block: B:120:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0141 A[EDGE_INSN: B:121:0x0141->B:87:0x0141 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fe A[LOOP:1: B:67:0x00fb->B:69:0x00fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzxx(int r8, com.google.android.gms.internal.ads.zzbm r9, int r10, com.google.android.gms.internal.ads.zzyb r11, int r12, boolean r13, com.google.android.gms.internal.ads.zzftx r14, int r15) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzxx.<init>(int, com.google.android.gms.internal.ads.zzbm, int, com.google.android.gms.internal.ads.zzyb, int, boolean, com.google.android.gms.internal.ads.zzftx, int):void");
    }

    @Override // java.lang.Comparable
    /* renamed from: zza */
    public final int compareTo(zzxx zzxxVar) {
        zzfyh zzfyhVar;
        zzfyh zza;
        boolean z10 = this.zzf;
        if (!z10 || !this.zzi) {
            zzfyhVar = zzyn.zzc;
            zza = zzfyhVar.zza();
        } else {
            zza = zzyn.zzc;
        }
        zzfwl zzc = zzfwl.zzj().zzd(this.zzi, zzxxVar.zzi).zzc(Integer.valueOf(this.zzk), Integer.valueOf(zzxxVar.zzk), zzfyh.zzc().zza()).zzb(this.zzj, zzxxVar.zzj).zzb(this.zzl, zzxxVar.zzl).zzd(this.zzp, zzxxVar.zzp).zzd(this.zzm, zzxxVar.zzm).zzc(Integer.valueOf(this.zzn), Integer.valueOf(zzxxVar.zzn), zzfyh.zzc().zza()).zzb(this.zzo, zzxxVar.zzo).zzd(z10, zzxxVar.zzf).zzc(Integer.valueOf(this.zzt), Integer.valueOf(zzxxVar.zzt), zzfyh.zzc().zza());
        boolean z11 = this.zzh.zzB;
        zzfwl zzc2 = zzc.zzd(this.zzu, zzxxVar.zzu).zzd(this.zzv, zzxxVar.zzv).zzd(this.zzw, zzxxVar.zzw).zzc(Integer.valueOf(this.zzq), Integer.valueOf(zzxxVar.zzq), zza).zzc(Integer.valueOf(this.zzr), Integer.valueOf(zzxxVar.zzr), zza);
        if (Objects.equals(this.zzg, zzxxVar.zzg)) {
            zzc2 = zzc2.zzc(Integer.valueOf(this.zzs), Integer.valueOf(zzxxVar.zzs), zza);
        }
        return zzc2.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzyi
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzyi
    public final /* bridge */ /* synthetic */ boolean zzc(zzyi zzyiVar) {
        String str;
        int i10;
        zzxx zzxxVar = (zzxx) zzyiVar;
        boolean z10 = this.zzh.zzN;
        zzz zzzVar = this.zzd;
        int i11 = zzzVar.zzE;
        if (i11 != -1) {
            zzz zzzVar2 = zzxxVar.zzd;
            if (i11 == zzzVar2.zzE && (str = zzzVar.zzo) != null && TextUtils.equals(str, zzzVar2.zzo) && (i10 = zzzVar.zzF) != -1 && i10 == zzzVar2.zzF && this.zzu == zzxxVar.zzu && this.zzv == zzxxVar.zzv) {
                return true;
            }
            return false;
        }
        return false;
    }
}
