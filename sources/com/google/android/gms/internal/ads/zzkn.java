package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzkn implements Handler.Callback, zzuv, zzyu, zzlk, zzif, zzlo, zzhv {
    private static final long zza = zzeu.zzv(10000);
    private zzlm zzA;
    private zzkk zzB;
    private boolean zzC;
    private boolean zzE;
    private boolean zzF;
    private boolean zzH;
    private boolean zzK;
    private int zzL;
    private zzkl zzM;
    private long zzN;
    private long zzO;
    private int zzP;
    private boolean zzQ;
    private zzii zzR;
    private zzis zzT;
    private boolean zzV;
    private final zzje zzX;
    private final zzib zzY;
    private final zzlz[] zzb;
    private final zzlx[] zzc;
    private final boolean[] zzd;
    private final zzyv zze;
    private final zzyw zzf;
    private final zzkr zzg;
    private final zzzd zzh;
    private final zzdq zzi;
    private final zzln zzj;
    private final Looper zzk;
    private final zzbk zzl;
    private final zzbj zzm;
    private final long zzn;
    private final zzig zzo;
    private final ArrayList zzp;
    private final zzdg zzq;
    private final zzkz zzr;
    private final zzll zzs;
    private final long zzt;
    private final zzoz zzu;
    private final zzmg zzv;
    private final zzdq zzw;
    private final boolean zzx;
    private final zzhw zzy;
    private zzma zzz;
    private long zzU = -9223372036854775807L;
    private int zzI = 0;
    private boolean zzJ = false;
    private boolean zzD = false;
    private float zzW = 1.0f;
    private long zzS = -9223372036854775807L;
    private long zzG = -9223372036854775807L;

    public zzkn(Context context, zzlu[] zzluVarArr, zzlu[] zzluVarArr2, zzyv zzyvVar, zzyw zzywVar, zzkr zzkrVar, zzzd zzzdVar, int i10, boolean z10, zzmg zzmgVar, zzma zzmaVar, zzib zzibVar, long j10, boolean z11, boolean z12, Looper looper, zzdg zzdgVar, zzje zzjeVar, zzoz zzozVar, zzln zzlnVar, zzis zzisVar) {
        this.zzX = zzjeVar;
        this.zze = zzyvVar;
        this.zzf = zzywVar;
        this.zzg = zzkrVar;
        this.zzh = zzzdVar;
        this.zzz = zzmaVar;
        this.zzY = zzibVar;
        this.zzt = j10;
        this.zzq = zzdgVar;
        this.zzu = zzozVar;
        this.zzT = zzisVar;
        this.zzv = zzmgVar;
        this.zzn = zzkrVar.zzb(zzozVar);
        zzkrVar.zzg(zzozVar);
        zzbl zzblVar = zzbl.zza;
        zzlm zzh = zzlm.zzh(zzywVar);
        this.zzA = zzh;
        this.zzB = new zzkk(zzh);
        int length = zzluVarArr.length;
        this.zzc = new zzlx[2];
        this.zzd = new boolean[2];
        zzlw zze = zzyvVar.zze();
        this.zzb = new zzlz[2];
        boolean z13 = false;
        for (int i11 = 0; i11 < 2; i11++) {
            zzluVarArr[i11].zzv(i11, zzozVar, zzdgVar);
            this.zzc[i11] = zzluVarArr[i11].zzm();
            this.zzc[i11].zzL(zze);
            zzlu zzluVar = zzluVarArr2[i11];
            if (zzluVar != null) {
                zzluVar.zzv(i11, zzozVar, zzdgVar);
                z13 = true;
            }
            this.zzb[i11] = new zzlz(zzluVarArr[i11], zzluVarArr2[i11], i11);
        }
        this.zzx = z13;
        this.zzo = new zzig(this, zzdgVar);
        this.zzp = new ArrayList();
        this.zzl = new zzbk();
        this.zzm = new zzbj();
        zzyvVar.zzr(this, zzzdVar);
        this.zzQ = true;
        zzdq zzd = zzdgVar.zzd(looper, null);
        this.zzw = zzd;
        this.zzr = new zzkz(zzmgVar, zzd, new zzkd(this), zzisVar);
        this.zzs = new zzll(this, zzmgVar, zzd, zzozVar);
        zzln zzlnVar2 = new zzln(null);
        this.zzj = zzlnVar2;
        Looper zza2 = zzlnVar2.zza();
        this.zzk = zza2;
        this.zzi = zzdgVar.zzd(zza2, this);
        this.zzy = new zzhw(context, zza2, this);
    }

    private final long zzA(long j10) {
        zzkw zzi = this.zzr.zzi();
        if (zzi == null) {
            return 0L;
        }
        return Math.max(0L, j10 - (this.zzN - zzi.zze()));
    }

    private final long zzB(zzuy zzuyVar, long j10, boolean z10) {
        boolean z11;
        zzkz zzkzVar = this.zzr;
        if (zzkzVar.zzj() != zzkzVar.zzn()) {
            z11 = true;
        } else {
            z11 = false;
        }
        return zzC(zzuyVar, j10, z11, z10);
    }

    private final long zzC(zzuy zzuyVar, long j10, boolean z10, boolean z11) {
        zzak();
        zzas(false, true);
        if (z11 || this.zzA.zze == 3) {
            zzag(2);
        }
        zzkz zzkzVar = this.zzr;
        zzkw zzj = zzkzVar.zzj();
        zzkw zzkwVar = zzj;
        while (zzkwVar != null && !zzuyVar.equals(zzkwVar.zzg.zza)) {
            zzkwVar = zzkwVar.zzg();
        }
        if (z10 || zzj != zzkwVar || (zzkwVar != null && zzkwVar.zze() + j10 < 0)) {
            zzH();
            if (zzkwVar != null) {
                while (zzkzVar.zzj() != zzkwVar) {
                    zzkzVar.zze();
                }
                zzkzVar.zza(zzkwVar);
                zzkwVar.zzq(1000000000000L);
                zzK();
                zzkwVar.zzh = true;
            }
        }
        zzG();
        if (zzkwVar != null) {
            zzkzVar.zza(zzkwVar);
            if (!zzkwVar.zze) {
                zzkwVar.zzg = zzkwVar.zzg.zzb(j10);
            } else if (zzkwVar.zzf) {
                zzuw zzuwVar = zzkwVar.zza;
                j10 = zzuwVar.zze(j10);
                zzuwVar.zzh(j10 - this.zzn, false);
            }
            zzaa(j10);
            zzR();
        } else {
            zzkzVar.zzs();
            zzaa(j10);
        }
        zzN(false);
        this.zzi.zzj(2);
        return j10;
    }

    private final Pair zzD(zzbl zzblVar) {
        long j10 = 0;
        if (zzblVar.zzo()) {
            return Pair.create(zzlm.zzi(), 0L);
        }
        int zzg = zzblVar.zzg(this.zzJ);
        zzbk zzbkVar = this.zzl;
        zzbj zzbjVar = this.zzm;
        Pair zzl = zzblVar.zzl(zzbkVar, zzbjVar, zzg, -9223372036854775807L);
        zzuy zzq = this.zzr.zzq(zzblVar, zzl.first, 0L);
        long longValue = ((Long) zzl.second).longValue();
        if (zzq.zzb()) {
            zzblVar.zzn(zzq.zza, zzbjVar);
            if (zzq.zzc == zzbjVar.zze(zzq.zzb)) {
                zzbjVar.zzh();
            }
        } else {
            j10 = longValue;
        }
        return Pair.create(zzq, Long.valueOf(j10));
    }

    private static Pair zzE(zzbl zzblVar, zzkl zzklVar, boolean z10, int i10, boolean z11, zzbk zzbkVar, zzbj zzbjVar) {
        zzbl zzblVar2;
        Pair zzl;
        zzbl zzblVar3 = zzklVar.zza;
        if (zzblVar.zzo()) {
            return null;
        }
        if (true == zzblVar3.zzo()) {
            zzblVar2 = zzblVar;
        } else {
            zzblVar2 = zzblVar3;
        }
        try {
            zzl = zzblVar2.zzl(zzbkVar, zzbjVar, zzklVar.zzb, zzklVar.zzc);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (zzblVar.equals(zzblVar2)) {
            return zzl;
        }
        if (zzblVar.zza(zzl.first) != -1) {
            if (zzblVar2.zzn(zzl.first, zzbjVar).zzf && zzblVar2.zze(zzbjVar.zzc, zzbkVar, 0L).zzn == zzblVar2.zza(zzl.first)) {
                return zzblVar.zzl(zzbkVar, zzbjVar, zzblVar.zzn(zzl.first, zzbjVar).zzc, zzklVar.zzc);
            }
            return zzl;
        }
        int zzd = zzd(zzbkVar, zzbjVar, i10, z11, zzl.first, zzblVar2, zzblVar);
        if (zzd != -1) {
            return zzblVar.zzl(zzbkVar, zzbjVar, zzd, -9223372036854775807L);
        }
        return null;
    }

    private final zzlm zzF(zzuy zzuyVar, long j10, long j11, long j12, boolean z10, int i10) {
        boolean z11;
        zzfww zzfwwVar;
        zzxd zzxdVar;
        zzyw zzywVar;
        zzxd zzh;
        zzyw zzi;
        zzfww zzn;
        int i11 = 0;
        if (!this.zzQ && j10 == this.zzA.zzs && zzuyVar.equals(this.zzA.zzb)) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.zzQ = z11;
        zzZ();
        zzlm zzlmVar = this.zzA;
        zzxd zzxdVar2 = zzlmVar.zzh;
        zzyw zzywVar2 = zzlmVar.zzi;
        List list = zzlmVar.zzj;
        if (this.zzs.zzj()) {
            zzkz zzkzVar = this.zzr;
            zzkw zzj = zzkzVar.zzj();
            if (zzj == null) {
                zzh = zzxd.zza;
            } else {
                zzh = zzj.zzh();
            }
            if (zzj == null) {
                zzi = this.zzf;
            } else {
                zzi = zzj.zzi();
            }
            zzyp[] zzypVarArr = zzi.zzc;
            zzfwt zzfwtVar = new zzfwt();
            boolean z12 = false;
            for (zzyp zzypVar : zzypVarArr) {
                if (zzypVar != null) {
                    zzav zzavVar = zzypVar.zze(0).zzl;
                    if (zzavVar == null) {
                        zzfwtVar.zzf(new zzav(-9223372036854775807L, new zzau[0]));
                    } else {
                        zzfwtVar.zzf(zzavVar);
                        z12 = true;
                    }
                }
            }
            if (z12) {
                zzn = zzfwtVar.zzi();
            } else {
                zzn = zzfww.zzn();
            }
            if (zzj != null) {
                zzkx zzkxVar = zzj.zzg;
                if (zzkxVar.zzc != j11) {
                    zzj.zzg = zzkxVar.zza(j11);
                }
            }
            zzkw zzj2 = zzkzVar.zzj();
            if (zzj2 != null) {
                zzyw zzi2 = zzj2.zzi();
                while (true) {
                    zzlz[] zzlzVarArr = this.zzb;
                    if (i11 >= 2) {
                        break;
                    }
                    if (zzi2.zzb(i11)) {
                        if (zzlzVarArr[i11].zzb() != 1) {
                            break;
                        }
                        int i12 = zzi2.zzb[i11].zzb;
                    }
                    i11++;
                }
            }
            zzfwwVar = zzn;
            zzxdVar = zzh;
            zzywVar = zzi;
        } else if (!zzuyVar.equals(this.zzA.zzb)) {
            zzywVar = this.zzf;
            zzxdVar = zzxd.zza;
            zzfwwVar = zzfww.zzn();
        } else {
            zzfwwVar = list;
            zzxdVar = zzxdVar2;
            zzywVar = zzywVar2;
        }
        if (z10) {
            this.zzB.zzc(i10);
        }
        return this.zzA.zzc(zzuyVar, j10, j11, j12, zzz(), zzxdVar, zzywVar, zzfwwVar);
    }

    private final void zzG() {
        if (this.zzx && zzau()) {
            zzlz[] zzlzVarArr = this.zzb;
            for (int i10 = 0; i10 < 2; i10++) {
                zzlz zzlzVar = zzlzVarArr[i10];
                int zza2 = zzlzVar.zza();
                zzlzVar.zzf(this.zzo);
                this.zzL -= zza2 - zzlzVar.zza();
            }
            this.zzU = -9223372036854775807L;
        }
    }

    private final void zzH() {
        int i10 = 0;
        while (true) {
            zzlz[] zzlzVarArr = this.zzb;
            if (i10 < 2) {
                int zza2 = zzlzVarArr[i10].zza();
                zzlzVarArr[i10].zze(this.zzo);
                zzV(i10, false);
                this.zzL -= zza2;
                i10++;
            } else {
                this.zzU = -9223372036854775807L;
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:677:0x0521, code lost:
        if (r1 != false) goto L324;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x037a A[LOOP:8: B:586:0x0378->B:587:0x037a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:590:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x0609 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:509:0x0225 -> B:510:0x0226). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzI() {
        /*
            Method dump skipped, instructions count: 1563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkn.zzI():void");
    }

    private final void zzJ(zzkw zzkwVar, int i10, boolean z10, long j10) {
        boolean z11;
        boolean z12;
        boolean z13;
        zzlz zzlzVar = this.zzb[i10];
        if (!zzlzVar.zzI()) {
            if (zzkwVar == this.zzr.zzj()) {
                z11 = true;
            } else {
                z11 = false;
            }
            zzyw zzi = zzkwVar.zzi();
            zzly zzlyVar = zzi.zzb[i10];
            zzyp zzypVar = zzi.zzc[i10];
            if (zzax() && this.zzA.zze == 3) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z10 && z12) {
                z13 = true;
            } else {
                z13 = false;
            }
            this.zzL++;
            zzlzVar.zzg(zzlyVar, zzypVar, zzkwVar.zzc[i10], this.zzN, z13, z11, j10, zzkwVar.zze(), zzkwVar.zzg.zza, this.zzo);
            zzlzVar.zzi(11, new zzkg(this), zzkwVar);
            if (z12 && z11) {
                zzlzVar.zzx();
            }
        }
    }

    private final void zzK() {
        zzL(new boolean[2], this.zzr.zzn().zzf());
    }

    private final void zzL(boolean[] zArr, long j10) {
        zzlz[] zzlzVarArr;
        zzkw zzn = this.zzr.zzn();
        zzyw zzi = zzn.zzi();
        int i10 = 0;
        while (true) {
            zzlzVarArr = this.zzb;
            if (i10 >= 2) {
                break;
            }
            if (!zzi.zzb(i10)) {
                zzlzVarArr[i10].zzp();
            }
            i10++;
        }
        for (int i11 = 0; i11 < 2; i11++) {
            if (zzi.zzb(i11) && !zzlzVarArr[i11].zzH(zzn)) {
                zzJ(zzn, i11, zArr[i11], j10);
            }
        }
    }

    private final void zzM(IOException iOException, int i10) {
        zzkz zzkzVar = this.zzr;
        zzii zzc = zzii.zzc(iOException, i10);
        zzkw zzj = zzkzVar.zzj();
        if (zzj != null) {
            zzc = zzc.zza(zzj.zzg.zza);
        }
        zzdx.zzd("ExoPlayerImplInternal", "Playback error", zzc);
        zzaj(false, false);
        this.zzA = this.zzA.zze(zzc);
    }

    private final void zzN(boolean z10) {
        zzuy zzuyVar;
        long zzc;
        zzkw zzi = this.zzr.zzi();
        if (zzi == null) {
            zzuyVar = this.zzA.zzb;
        } else {
            zzuyVar = zzi.zzg.zza;
        }
        boolean z11 = !this.zzA.zzk.equals(zzuyVar);
        if (z11) {
            this.zzA = this.zzA.zzb(zzuyVar);
        }
        zzlm zzlmVar = this.zzA;
        if (zzi == null) {
            zzc = zzlmVar.zzs;
        } else {
            zzc = zzi.zzc();
        }
        zzlmVar.zzq = zzc;
        this.zzA.zzr = zzz();
        if ((z11 || z10) && zzi != null && zzi.zze) {
            zzam(zzi.zzg.zza, zzi.zzh(), zzi.zzi());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:280:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0280 A[Catch: all -> 0x028d, TRY_LEAVE, TryCatch #3 {all -> 0x028d, blocks: (B:366:0x0278, B:368:0x0280), top: B:454:0x0278 }] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x038c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:441:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x03d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzO(com.google.android.gms.internal.ads.zzbl r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkn.zzO(com.google.android.gms.internal.ads.zzbl, boolean):void");
    }

    private final void zzP(zzbb zzbbVar, boolean z10) {
        zzQ(zzbbVar, zzbbVar.zzb, true, z10);
    }

    private final void zzQ(zzbb zzbbVar, float f10, boolean z10, boolean z11) {
        int i10;
        if (z10) {
            if (z11) {
                this.zzB.zza(1);
            }
            zzlm zzlmVar = this.zzA;
            this.zzA = new zzlm(zzlmVar.zza, zzlmVar.zzb, zzlmVar.zzc, zzlmVar.zzd, zzlmVar.zze, zzlmVar.zzf, zzlmVar.zzg, zzlmVar.zzh, zzlmVar.zzi, zzlmVar.zzj, zzlmVar.zzk, zzlmVar.zzl, zzlmVar.zzm, zzlmVar.zzn, zzbbVar, zzlmVar.zzq, zzlmVar.zzr, zzlmVar.zzs, zzlmVar.zzt, false);
        }
        float f11 = zzbbVar.zzb;
        zzkw zzj = this.zzr.zzj();
        while (true) {
            i10 = 0;
            if (zzj == null) {
                break;
            }
            zzyp[] zzypVarArr = zzj.zzi().zzc;
            int length = zzypVarArr.length;
            while (i10 < length) {
                zzyp zzypVar = zzypVarArr[i10];
                i10++;
            }
            zzj = zzj.zzg();
        }
        zzlz[] zzlzVarArr = this.zzb;
        while (i10 < 2) {
            zzlzVarArr[i10].zzt(f10, f11);
            i10++;
        }
    }

    private final void zzR() {
        long zze;
        long j10;
        long j11;
        zzkz zzkzVar;
        boolean zzh;
        zzkz zzkzVar2 = this.zzr;
        if (!zzaz(zzkzVar2.zzi())) {
            zzkzVar = zzkzVar2;
            zzh = false;
        } else {
            zzkw zzi = zzkzVar2.zzi();
            long zzA = zzA(zzi.zzd());
            if (zzi == zzkzVar2.zzj()) {
                zze = this.zzN;
                j10 = zzi.zze();
            } else {
                zze = this.zzN - zzi.zze();
                j10 = zzi.zzg.zzb;
            }
            long j12 = zze - j10;
            if (zzay(this.zzA.zza, zzi.zzg.zza)) {
                j11 = this.zzY.zzb();
            } else {
                j11 = -9223372036854775807L;
            }
            zzkzVar = zzkzVar2;
            zzkq zzkqVar = new zzkq(this.zzu, this.zzA.zza, zzi.zzg.zza, j12, zzA, this.zzo.zzc().zzb, this.zzA.zzl, this.zzF, j11, this.zzG);
            zzkr zzkrVar = this.zzg;
            zzh = zzkrVar.zzh(zzkqVar);
            zzkw zzj = zzkzVar.zzj();
            if (!zzh && zzj.zze && zzA < 500000 && this.zzn > 0) {
                zzj.zza.zzh(this.zzA.zzs, false);
                zzh = zzkrVar.zzh(zzkqVar);
            }
        }
        this.zzH = zzh;
        if (zzh) {
            zzkw zzi2 = zzkzVar.zzi();
            zzi2.getClass();
            zzks zzksVar = new zzks();
            zzksVar.zze(this.zzN - zzi2.zze());
            zzksVar.zzf(this.zzo.zzc().zzb);
            zzksVar.zzd(this.zzG);
            zzi2.zzk(new zzku(zzksVar, null));
        }
        zzal();
    }

    private final void zzS() {
        long j10;
        zzkz zzkzVar = this.zzr;
        zzkzVar.zzt();
        zzkw zzl = zzkzVar.zzl();
        if (zzl != null) {
            if (!zzl.zzd || zzl.zze) {
                zzuw zzuwVar = zzl.zza;
                if (!zzuwVar.zzp()) {
                    zzkr zzkrVar = this.zzg;
                    zzbl zzblVar = this.zzA.zza;
                    zzuy zzuyVar = zzl.zzg.zza;
                    if (zzl.zze) {
                        j10 = zzuwVar.zzb();
                    } else {
                        j10 = 0;
                    }
                    if (zzkrVar.zzi(zzblVar, zzuyVar, j10)) {
                        if (!zzl.zzd) {
                            zzl.zzm(this, zzl.zzg.zzb);
                            return;
                        }
                        zzks zzksVar = new zzks();
                        zzksVar.zze(this.zzN - zzl.zze());
                        zzksVar.zzf(this.zzo.zzc().zzb);
                        zzksVar.zzd(this.zzG);
                        zzl.zzk(new zzku(zzksVar, null));
                    }
                }
            }
        }
    }

    private final void zzT() {
        boolean z10;
        this.zzB.zzb(this.zzA);
        z10 = this.zzB.zze;
        if (z10) {
            zzje zzjeVar = this.zzX;
            zzjeVar.zza.zzaa(this.zzB);
            this.zzB = new zzkk(this.zzA);
        }
    }

    private final void zzU(int i10) {
        zzlz zzlzVar = this.zzb[i10];
        try {
            zzkw zzj = this.zzr.zzj();
            zzj.getClass();
            zzlzVar.zzm(zzj);
        } catch (IOException | RuntimeException e10) {
            zzlzVar.zzb();
            throw e10;
        }
    }

    private final void zzV(int i10, boolean z10) {
        boolean[] zArr = this.zzd;
        if (zArr[i10] != z10) {
            zArr[i10] = z10;
            this.zzw.zzi(new zzkc(this, i10, z10));
        }
    }

    private final void zzW() {
        zzyw zzywVar;
        boolean z10;
        boolean z11;
        boolean z12;
        zzig zzigVar = this.zzo;
        float f10 = zzigVar.zzc().zzb;
        zzkz zzkzVar = this.zzr;
        zzkw zzj = zzkzVar.zzj();
        zzkw zzn = zzkzVar.zzn();
        zzyw zzywVar2 = null;
        boolean z13 = true;
        while (zzj != null && zzj.zze) {
            zzlm zzlmVar = this.zzA;
            zzyw zzj2 = zzj.zzj(f10, zzlmVar.zza, zzlmVar.zzl);
            if (zzj == zzkzVar.zzj()) {
                zzywVar = zzj2;
            } else {
                zzywVar = zzywVar2;
            }
            zzyw zzi = zzj.zzi();
            boolean z14 = false;
            if (zzi != null) {
                zzyp[] zzypVarArr = zzj2.zzc;
                if (zzi.zzc.length == zzypVarArr.length) {
                    for (int i10 = 0; i10 < zzypVarArr.length; i10++) {
                        if (zzj2.zza(zzi, i10)) {
                        }
                    }
                    if (zzj != zzn) {
                        z14 = true;
                    }
                    z13 &= z14;
                    zzj = zzj.zzg();
                    zzywVar2 = zzywVar;
                }
            }
            int i11 = 2;
            if (z13) {
                zzkw zzj3 = zzkzVar.zzj();
                int zza2 = zzkzVar.zza(zzj3) & 1;
                zzlz[] zzlzVarArr = this.zzb;
                boolean[] zArr = new boolean[2];
                zzywVar.getClass();
                if (1 != zza2) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                long zzb = zzj3.zzb(zzywVar, this.zzA.zzs, z11, zArr);
                zzlm zzlmVar2 = this.zzA;
                if (zzlmVar2.zze != 4 && zzb != zzlmVar2.zzs) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zzlm zzlmVar3 = this.zzA;
                this.zzA = zzF(zzlmVar3.zzb, zzb, zzlmVar3.zzc, zzlmVar3.zzd, z12, 5);
                if (z12) {
                    zzaa(zzb);
                }
                zzG();
                i11 = 2;
                boolean[] zArr2 = new boolean[2];
                for (int i12 = 0; i12 < 2; i12++) {
                    int zza3 = zzlzVarArr[i12].zza();
                    zArr2[i12] = zzlzVarArr[i12].zzI();
                    zzlzVarArr[i12].zzj(zzj3.zzc[i12], zzigVar, this.zzN, zArr[i12]);
                    if (zza3 - zzlzVarArr[i12].zza() > 0) {
                        zzV(i12, false);
                    }
                    this.zzL -= zza3 - zzlzVarArr[i12].zza();
                }
                zzL(zArr2, this.zzN);
                z10 = true;
                zzj3.zzh = true;
            } else {
                zzkzVar.zza(zzj);
                if (zzj.zze) {
                    long max = Math.max(zzj.zzg.zzb, this.zzN - zzj.zze());
                    if (this.zzx && zzau() && zzkzVar.zzm() == zzj) {
                        zzG();
                    }
                    zzj.zza(zzj2, max, false);
                }
                z10 = true;
            }
            zzN(z10);
            if (this.zzA.zze != 4) {
                zzR();
                zzaq();
                this.zzi.zzj(i11);
                return;
            }
            return;
        }
    }

    private final void zzX() {
        zzW();
        zzad(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x008c, code lost:
        if (r2.equals(r34.zzA.zzb) == false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzY(boolean r35, boolean r36, boolean r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkn.zzY(boolean, boolean, boolean, boolean):void");
    }

    private final void zzZ() {
        zzkw zzj = this.zzr.zzj();
        boolean z10 = false;
        if (zzj != null && zzj.zzg.zzi && this.zzD) {
            z10 = true;
        }
        this.zzE = z10;
    }

    private static final void zzaA(zzlq zzlqVar) {
        zzlqVar.zzi();
        try {
            zzlqVar.zzc().zzu(zzlqVar.zza(), zzlqVar.zzg());
        } finally {
            zzlqVar.zzh(true);
        }
    }

    private final void zzaa(long j10) {
        zzkz zzkzVar;
        long zze;
        zzyp[] zzypVarArr;
        zzkw zzj = this.zzr.zzj();
        if (zzj == null) {
            zze = 1000000000000L;
        } else {
            zze = zzj.zze();
        }
        long j11 = j10 + zze;
        this.zzN = j11;
        this.zzo.zzf(j11);
        zzlz[] zzlzVarArr = this.zzb;
        for (int i10 = 0; i10 < 2; i10++) {
            zzlzVarArr[i10].zzq(zzj, this.zzN);
        }
        for (zzkw zzj2 = zzkzVar.zzj(); zzj2 != null; zzj2 = zzj2.zzg()) {
            for (zzyp zzypVar : zzj2.zzi().zzc) {
            }
        }
    }

    private final void zzab(zzbl zzblVar, zzbl zzblVar2) {
        if (zzblVar.zzo() && zzblVar2.zzo()) {
            return;
        }
        ArrayList arrayList = this.zzp;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
            return;
        }
        Object obj = ((zzkj) arrayList.get(size)).zzb;
        int i10 = zzeu.zza;
        throw null;
    }

    private final void zzac(long j10) {
        long j11;
        if (this.zzA.zze == 3 && !zzax()) {
            j11 = 1000;
        } else {
            j11 = zza;
        }
        this.zzi.zzk(2, j10 + j11);
    }

    private final void zzad(boolean z10) {
        zzuy zzuyVar = this.zzr.zzj().zzg.zza;
        long zzC = zzC(zzuyVar, this.zzA.zzs, true, false);
        if (zzC != this.zzA.zzs) {
            zzlm zzlmVar = this.zzA;
            this.zzA = zzF(zzuyVar, zzC, zzlmVar.zzc, zzlmVar.zzd, z10, 5);
        }
    }

    private final void zzae(zzbb zzbbVar) {
        this.zzi.zzg(16);
        this.zzo.zzg(zzbbVar);
    }

    private final void zzaf(boolean z10, int i10, boolean z11, int i11) {
        this.zzB.zza(z11 ? 1 : 0);
        zzao(z10, i10, i11);
    }

    private final void zzag(int i10) {
        zzlm zzlmVar = this.zzA;
        if (zzlmVar.zze != i10) {
            if (i10 != 2) {
                this.zzS = -9223372036854775807L;
            }
            this.zzA = zzlmVar.zzf(i10);
        }
    }

    private final void zzah(float f10) {
        this.zzW = f10;
        float zza2 = f10 * this.zzy.zza();
        int i10 = 0;
        while (true) {
            zzlz[] zzlzVarArr = this.zzb;
            if (i10 < 2) {
                zzlzVarArr[i10].zzw(zza2);
                i10++;
            } else {
                return;
            }
        }
    }

    private final void zzai() {
        zzkw zzj = this.zzr.zzj();
        if (zzj != null) {
            zzyw zzi = zzj.zzi();
            int i10 = 0;
            while (true) {
                zzlz[] zzlzVarArr = this.zzb;
                if (i10 < 2) {
                    if (zzi.zzb(i10)) {
                        zzlzVarArr[i10].zzx();
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    private final void zzaj(boolean z10, boolean z11) {
        boolean z12;
        if (!z10 && this.zzK) {
            z12 = false;
        } else {
            z12 = true;
        }
        zzY(z12, false, true, false);
        this.zzB.zza(z11 ? 1 : 0);
        this.zzg.zze(this.zzu);
        this.zzy.zzb(this.zzA.zzl, 1);
        zzag(1);
    }

    private final void zzak() {
        this.zzo.zzi();
        int i10 = 0;
        while (true) {
            zzlz[] zzlzVarArr = this.zzb;
            if (i10 < 2) {
                zzlzVarArr[i10].zzz();
                i10++;
            } else {
                return;
            }
        }
    }

    private final void zzal() {
        zzkw zzi = this.zzr.zzi();
        boolean z10 = true;
        if (!this.zzH && (zzi == null || !zzi.zza.zzp())) {
            z10 = false;
        }
        zzlm zzlmVar = this.zzA;
        if (z10 != zzlmVar.zzg) {
            this.zzA = zzlmVar.zza(z10);
        }
    }

    private final void zzam(zzuy zzuyVar, zzxd zzxdVar, zzyw zzywVar) {
        long zze;
        long j10;
        long j11;
        zzkz zzkzVar = this.zzr;
        zzkw zzi = zzkzVar.zzi();
        zzi.getClass();
        if (zzi == zzkzVar.zzj()) {
            zze = this.zzN;
            j10 = zzi.zze();
        } else {
            zze = this.zzN - zzi.zze();
            j10 = zzi.zzg.zzb;
        }
        long j12 = zze - j10;
        long zzA = zzA(zzi.zzc());
        if (zzay(this.zzA.zza, zzi.zzg.zza)) {
            j11 = this.zzY.zzb();
        } else {
            j11 = -9223372036854775807L;
        }
        this.zzg.zzf(new zzkq(this.zzu, this.zzA.zza, zzuyVar, j12, zzA, this.zzo.zzc().zzb, this.zzA.zzl, this.zzF, j11, this.zzG), zzxdVar, zzywVar.zzc);
    }

    private final void zzan() {
        zzlm zzlmVar = this.zzA;
        zzao(zzlmVar.zzl, zzlmVar.zzn, zzlmVar.zzm);
    }

    private final void zzao(boolean z10, int i10, int i11) {
        zzap(z10, this.zzy.zzb(z10, this.zzA.zze), i10, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x000e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzap(boolean r5, int r6, int r7, int r8) {
        /*
            r4 = this;
            r0 = -1
            r1 = 1
            r2 = 0
            if (r5 == 0) goto La
            if (r6 == r0) goto L9
            r5 = r1
            goto Lb
        L9:
            r6 = r0
        La:
            r5 = r2
        Lb:
            r3 = 2
            if (r6 != r0) goto L10
            r8 = r3
            goto L13
        L10:
            if (r8 != r3) goto L13
            r8 = r1
        L13:
            if (r6 != 0) goto L17
            r7 = r1
            goto L1a
        L17:
            if (r7 != r1) goto L1a
            r7 = r2
        L1a:
            com.google.android.gms.internal.ads.zzlm r6 = r4.zzA
            boolean r0 = r6.zzl
            if (r0 != r5) goto L28
            int r0 = r6.zzn
            if (r0 != r7) goto L28
            int r0 = r6.zzm
            if (r0 == r8) goto L7b
        L28:
            com.google.android.gms.internal.ads.zzlm r5 = r6.zzd(r5, r8, r7)
            r4.zzA = r5
            r4.zzas(r2, r2)
            com.google.android.gms.internal.ads.zzkz r5 = r4.zzr
            com.google.android.gms.internal.ads.zzkw r6 = r5.zzj()
        L37:
            if (r6 == 0) goto L4d
            com.google.android.gms.internal.ads.zzyw r7 = r6.zzi()
            com.google.android.gms.internal.ads.zzyp[] r7 = r7.zzc
            int r8 = r7.length
            r0 = r2
        L41:
            if (r0 >= r8) goto L48
            r1 = r7[r0]
            int r0 = r0 + 1
            goto L41
        L48:
            com.google.android.gms.internal.ads.zzkw r6 = r6.zzg()
            goto L37
        L4d:
            boolean r6 = r4.zzax()
            if (r6 != 0) goto L5f
            r4.zzak()
            r4.zzaq()
            long r6 = r4.zzN
            r5.zzu(r6)
            return
        L5f:
            com.google.android.gms.internal.ads.zzlm r5 = r4.zzA
            int r5 = r5.zze
            r6 = 3
            if (r5 != r6) goto L74
            com.google.android.gms.internal.ads.zzig r5 = r4.zzo
            r5.zzh()
            r4.zzai()
            com.google.android.gms.internal.ads.zzdq r5 = r4.zzi
            r5.zzj(r3)
            return
        L74:
            if (r5 != r3) goto L7b
            com.google.android.gms.internal.ads.zzdq r5 = r4.zzi
            r5.zzj(r3)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkn.zzap(boolean, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00b6 A[LOOP:0: B:104:0x00a6->B:111:0x00b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x00bf -> B:104:0x00a6). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzaq() {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkn.zzaq():void");
    }

    private final void zzar(zzbl zzblVar, zzuy zzuyVar, zzbl zzblVar2, zzuy zzuyVar2, long j10, boolean z10) {
        Object obj;
        zzbb zzbbVar;
        if (!zzay(zzblVar, zzuyVar)) {
            if (zzuyVar.zzb()) {
                zzbbVar = zzbb.zza;
            } else {
                zzbbVar = this.zzA.zzo;
            }
            if (!this.zzo.zzc().equals(zzbbVar)) {
                zzae(zzbbVar);
                zzQ(this.zzA.zzo, zzbbVar.zzb, false, false);
                return;
            }
            return;
        }
        Object obj2 = zzuyVar.zza;
        zzbj zzbjVar = this.zzm;
        int i10 = zzblVar.zzn(obj2, zzbjVar).zzc;
        zzbk zzbkVar = this.zzl;
        zzblVar.zze(i10, zzbkVar, 0L);
        zzib zzibVar = this.zzY;
        zzaj zzajVar = zzbkVar.zzj;
        int i11 = zzeu.zza;
        zzibVar.zzd(zzajVar);
        if (j10 != -9223372036854775807L) {
            zzibVar.zze(zzx(zzblVar, obj2, j10));
            return;
        }
        Object obj3 = zzbkVar.zzb;
        if (!zzblVar2.zzo()) {
            obj = zzblVar2.zze(zzblVar2.zzn(zzuyVar2.zza, zzbjVar).zzc, zzbkVar, 0L).zzb;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z10) {
            return;
        }
        zzibVar.zze(-9223372036854775807L);
    }

    private final void zzas(boolean z10, boolean z11) {
        this.zzF = z10;
        long j10 = -9223372036854775807L;
        if (z10 && !z11) {
            j10 = SystemClock.elapsedRealtime();
        }
        this.zzG = j10;
    }

    private final synchronized void zzat(zzfuo zzfuoVar, long j10) {
        long elapsedRealtime = SystemClock.elapsedRealtime() + j10;
        boolean z10 = false;
        while (!((Boolean) zzfuoVar.zza()).booleanValue() && j10 > 0) {
            try {
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = elapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private final boolean zzau() {
        if (!this.zzx) {
            return false;
        }
        zzlz[] zzlzVarArr = this.zzb;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zzlzVarArr[i10].zzF()) {
                return true;
            }
        }
        return false;
    }

    private final boolean zzav() {
        zzkw zzj = this.zzr.zzj();
        long j10 = zzj.zzg.zze;
        if (!zzj.zze) {
            return false;
        }
        if (j10 == -9223372036854775807L || this.zzA.zzs < j10) {
            return true;
        }
        if (zzax()) {
            return false;
        }
        return true;
    }

    private static boolean zzaw(zzlm zzlmVar, zzbj zzbjVar) {
        zzuy zzuyVar = zzlmVar.zzb;
        zzbl zzblVar = zzlmVar.zza;
        if (!zzblVar.zzo() && !zzblVar.zzn(zzuyVar.zza, zzbjVar).zzf) {
            return false;
        }
        return true;
    }

    private final boolean zzax() {
        zzlm zzlmVar = this.zzA;
        if (zzlmVar.zzl && zzlmVar.zzn == 0) {
            return true;
        }
        return false;
    }

    private final boolean zzay(zzbl zzblVar, zzuy zzuyVar) {
        if (!zzuyVar.zzb() && !zzblVar.zzo()) {
            int i10 = zzblVar.zzn(zzuyVar.zza, this.zzm).zzc;
            zzbk zzbkVar = this.zzl;
            zzblVar.zze(i10, zzbkVar, 0L);
            if (zzbkVar.zzb() && zzbkVar.zzi && zzbkVar.zzf != -9223372036854775807L) {
                return true;
            }
        }
        return false;
    }

    private static final boolean zzaz(zzkw zzkwVar) {
        if (zzkwVar != null) {
            try {
                if (!zzkwVar.zze) {
                    zzkwVar.zza.zzi();
                } else {
                    zzws[] zzwsVarArr = zzkwVar.zzc;
                    for (int i10 = 0; i10 < 2; i10++) {
                        zzws zzwsVar = zzwsVarArr[i10];
                        if (zzwsVar != null) {
                            zzwsVar.zzd();
                        }
                    }
                }
                if (zzkwVar.zzd() != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    static int zzd(zzbk zzbkVar, zzbj zzbjVar, int i10, boolean z10, Object obj, zzbl zzblVar, zzbl zzblVar2) {
        Object obj2 = zzblVar.zze(zzblVar.zzn(obj, zzbjVar).zzc, zzbkVar, 0L).zzb;
        for (int i11 = 0; i11 < zzblVar2.zzc(); i11++) {
            if (zzblVar2.zze(i11, zzbkVar, 0L).zzb.equals(obj2)) {
                return i11;
            }
        }
        int zza2 = zzblVar.zza(obj);
        int zzb = zzblVar.zzb();
        int i12 = zza2;
        int i13 = 0;
        int i14 = -1;
        while (true) {
            if (i13 >= zzb || i14 != -1) {
                break;
            }
            i12 = zzblVar.zzi(i12, zzbjVar, zzbkVar, i10, z10);
            if (i12 == -1) {
                i14 = -1;
                break;
            }
            i14 = zzblVar2.zza(zzblVar.zzf(i12));
            i13++;
        }
        if (i14 == -1) {
            return -1;
        }
        return zzblVar2.zzd(i14, zzbjVar, false).zzc;
    }

    public static /* synthetic */ zzkw zzf(zzkn zzknVar, zzkx zzkxVar, long j10) {
        zzze zzk = zzknVar.zzg.zzk();
        long j11 = zzknVar.zzT.zzb;
        zzyw zzywVar = zzknVar.zzf;
        zzll zzllVar = zzknVar.zzs;
        return new zzkw(zzknVar.zzc, j10, zzknVar.zze, zzk, zzllVar, zzkxVar, zzywVar, -9223372036854775807L);
    }

    public static /* synthetic */ void zzh(zzkn zzknVar, zzlq zzlqVar) {
        try {
            zzaA(zzlqVar);
        } catch (zzii e10) {
            zzdx.zzd("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    private final long zzx(zzbl zzblVar, Object obj, long j10) {
        long elapsedRealtime;
        int i10 = zzblVar.zzn(obj, this.zzm).zzc;
        zzbk zzbkVar = this.zzl;
        zzblVar.zze(i10, zzbkVar, 0L);
        if (zzbkVar.zzf == -9223372036854775807L || !zzbkVar.zzb() || !zzbkVar.zzi) {
            return -9223372036854775807L;
        }
        long j11 = zzbkVar.zzg;
        int i11 = zzeu.zza;
        if (j11 == -9223372036854775807L) {
            elapsedRealtime = System.currentTimeMillis();
        } else {
            elapsedRealtime = j11 + SystemClock.elapsedRealtime();
        }
        return zzeu.zzs(elapsedRealtime - zzbkVar.zzf) - j10;
    }

    private final long zzy(zzkw zzkwVar) {
        if (zzkwVar == null) {
            return 0L;
        }
        long zze = zzkwVar.zze();
        if (zzkwVar.zze) {
            int i10 = 0;
            while (true) {
                zzlz[] zzlzVarArr = this.zzb;
                if (i10 >= 2) {
                    break;
                }
                if (zzlzVarArr[i10].zzH(zzkwVar)) {
                    long zzd = zzlzVarArr[i10].zzd(zzkwVar);
                    if (zzd == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    zze = Math.max(zzd, zze);
                }
                i10++;
            }
        }
        return zze;
    }

    private final long zzz() {
        return zzA(this.zzA.zzq);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10;
        boolean z10;
        boolean z11;
        zzuy zzuyVar;
        int i11;
        zzkw zzn;
        int i12;
        zze zzeVar;
        boolean z12;
        long longValue;
        boolean z13;
        long j10;
        zzuy zzuyVar2;
        Throwable th2;
        long j11;
        long j12;
        boolean z14;
        long zzB;
        boolean z15;
        long j13;
        zzlm zzlmVar;
        int i13;
        zzlm zzF;
        boolean z16;
        boolean z17;
        boolean z18;
        int i14;
        List list;
        zzwv zzwvVar;
        List list2;
        zzwv zzwvVar2;
        int i15;
        long j14;
        List list3;
        zzwv zzwvVar3;
        boolean z19;
        int i16;
        try {
            zzeVar = null;
        } catch (zzaz e10) {
            if (e10.zzb == 1) {
                if (true != e10.zza) {
                    i12 = AuthApiStatusCodes.AUTH_API_SERVER_ERROR;
                } else {
                    i12 = 3001;
                }
            } else {
                i12 = 1000;
            }
            zzM(e10, i12);
        } catch (zzgf e11) {
            zzM(e11, e11.zza);
        } catch (zzii e12) {
            zzii zziiVar = e12;
            if (zziiVar.zzc == 1 && (zzn = this.zzr.zzn()) != null && zziiVar.zzh == null) {
                zziiVar = zziiVar.zza(zzn.zzg.zza);
            }
            if (zziiVar.zzi && (this.zzR == null || (i11 = zziiVar.zza) == 5004 || i11 == 5003)) {
                zzdx.zzg("ExoPlayerImplInternal", "Recoverable renderer error", zziiVar);
                zzii zziiVar2 = this.zzR;
                if (zziiVar2 != null) {
                    zziiVar2.addSuppressed(zziiVar);
                    zziiVar = this.zzR;
                } else {
                    this.zzR = zziiVar;
                }
                zzdq zzdqVar = this.zzi;
                zzdqVar.zzl(zzdqVar.zzc(25, zziiVar));
            } else {
                if (zziiVar.zzc == 1 && (zzuyVar = zziiVar.zzh) != null) {
                    int i17 = zziiVar.zze;
                    zzkz zzkzVar = this.zzr;
                    if (zzkzVar.zzm() != null && zzkzVar.zzm().zzg.zza.equals(zzuyVar) && this.zzb[i17].zzG(zzkzVar.zzm())) {
                        this.zzV = true;
                        zzG();
                        zzkw zzm = zzkzVar.zzm();
                        zzkw zzj = zzkzVar.zzj();
                        if (zzkzVar.zzj() != zzm) {
                            while (zzj != null && zzj.zzg() != zzm) {
                                zzj = zzj.zzg();
                            }
                        }
                        zzkzVar.zza(zzj);
                        if (this.zzA.zze != 4) {
                            zzR();
                            this.zzi.zzj(2);
                        }
                    }
                }
                zzii zziiVar3 = this.zzR;
                if (zziiVar3 != null) {
                    zziiVar3.addSuppressed(zziiVar);
                    zziiVar = this.zzR;
                }
                zzii zziiVar4 = zziiVar;
                zzdx.zzd("ExoPlayerImplInternal", "Playback error", zziiVar4);
                z10 = true;
                if (zziiVar4.zzc == 1) {
                    zzkz zzkzVar2 = this.zzr;
                    if (zzkzVar2.zzj() != zzkzVar2.zzn()) {
                        while (zzkzVar2.zzj() != zzkzVar2.zzn()) {
                            zzkzVar2.zze();
                        }
                        zzkw zzj2 = zzkzVar2.zzj();
                        zzj2.getClass();
                        zzT();
                        zzkx zzkxVar = zzj2.zzg;
                        zzuy zzuyVar3 = zzkxVar.zza;
                        long j15 = zzkxVar.zzb;
                        this.zzA = zzF(zzuyVar3, j15, zzkxVar.zzc, j15, true, 0);
                    }
                    z11 = false;
                    z10 = true;
                } else {
                    z11 = false;
                }
                zzaj(z10, z11);
                this.zzA = this.zzA.zze(zziiVar4);
            }
        } catch (zzrr e13) {
            zzM(e13, e13.zza);
        } catch (zzty e14) {
            zzM(e14, 1002);
        } catch (IOException e15) {
            zzM(e15, 2000);
        } catch (RuntimeException e16) {
            if (!(e16 instanceof IllegalStateException) && !(e16 instanceof IllegalArgumentException)) {
                i10 = 1000;
            } else {
                i10 = 1004;
            }
            zzii zzd = zzii.zzd(e16, i10);
            zzdx.zzd("ExoPlayerImplInternal", "Playback error", zzd);
            zzaj(true, false);
            this.zzA = this.zzA.zze(zzd);
        }
        switch (message.what) {
            case 1:
                if (message.arg1 != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                int i18 = message.arg2;
                zzaf(z12, i18 >> 4, true, i18 & 15);
                z10 = true;
                break;
            case 2:
                zzI();
                z10 = true;
                break;
            case 3:
                zzkl zzklVar = (zzkl) message.obj;
                this.zzB.zza(1);
                zzbl zzblVar = this.zzA.zza;
                int i19 = this.zzI;
                boolean z20 = this.zzJ;
                zzbk zzbkVar = this.zzl;
                zzbj zzbjVar = this.zzm;
                Pair zzE = zzE(zzblVar, zzklVar, true, i19, z20, zzbkVar, zzbjVar);
                long j16 = -9223372036854775807L;
                if (zzE == null) {
                    Pair zzD = zzD(this.zzA.zza);
                    long longValue2 = ((Long) zzD.second).longValue();
                    z13 = !this.zzA.zza.zzo();
                    j10 = -9223372036854775807L;
                    longValue = longValue2;
                    zzuyVar2 = (zzuy) zzD.first;
                } else {
                    Object obj = zzE.first;
                    longValue = ((Long) zzE.second).longValue();
                    int i20 = (zzklVar.zzc > (-9223372036854775807L) ? 1 : (zzklVar.zzc == (-9223372036854775807L) ? 0 : -1));
                    if (i20 != 0) {
                        j16 = longValue;
                    }
                    zzuy zzq = this.zzr.zzq(this.zzA.zza, obj, longValue);
                    if (zzq.zzb()) {
                        this.zzA.zza.zzn(zzq.zza, zzbjVar);
                        if (zzbjVar.zze(zzq.zzb) == zzq.zzc) {
                            zzbjVar.zzh();
                        }
                        j10 = j16;
                        z13 = true;
                        longValue = 0;
                    } else {
                        if (i20 == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        j10 = j16;
                    }
                    zzuyVar2 = zzq;
                }
                try {
                    if (this.zzA.zza.zzo()) {
                        this.zzM = zzklVar;
                    } else if (zzE == null) {
                        if (this.zzA.zze != 1) {
                            zzag(4);
                        }
                        zzY(false, true, false, true);
                    } else {
                        try {
                            if (zzuyVar2.equals(this.zzA.zzb)) {
                                zzkw zzj3 = this.zzr.zzj();
                                if (zzj3 != null && zzj3.zze && longValue != 0) {
                                    j12 = zzj3.zza.zza(longValue, this.zzz);
                                } else {
                                    j12 = longValue;
                                }
                                if (zzeu.zzv(j12) == zzeu.zzv(this.zzA.zzs) && ((i13 = (zzlmVar = this.zzA).zze) == 2 || i13 == 3)) {
                                    long j17 = zzlmVar.zzs;
                                    zzF = zzF(zzuyVar2, j17, j10, j17, z13, 2);
                                    this.zzA = zzF;
                                    z10 = true;
                                    break;
                                }
                            } else {
                                j12 = longValue;
                            }
                            zzlm zzlmVar2 = this.zzA;
                            zzbl zzblVar2 = zzlmVar2.zza;
                            zzar(zzblVar2, zzuyVar2, zzblVar2, zzlmVar2.zzb, j10, true);
                            j13 = zzB;
                            zzF = zzF(zzuyVar2, j13, j10, j13, z13, 2);
                            this.zzA = zzF;
                            z10 = true;
                        } catch (Throwable th3) {
                            j11 = zzB;
                            th2 = th3;
                            this.zzA = zzF(zzuyVar2, j11, j10, j11, z13, 2);
                            throw th2;
                        }
                        if (this.zzA.zze == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        zzB = zzB(zzuyVar2, j12, z14);
                        if (longValue != zzB) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z13 |= z15;
                    }
                    j13 = longValue;
                    zzF = zzF(zzuyVar2, j13, j10, j13, z13, 2);
                    this.zzA = zzF;
                    z10 = true;
                } catch (Throwable th4) {
                    th2 = th4;
                    j11 = longValue;
                }
                break;
            case 4:
                z16 = true;
                zzae((zzbb) message.obj);
                zzP(this.zzo.zzc(), true);
                z10 = z16;
                break;
            case 5:
                z16 = true;
                this.zzz = (zzma) message.obj;
                z10 = z16;
                break;
            case 6:
                z16 = true;
                zzaj(false, true);
                z10 = z16;
                break;
            case 7:
                try {
                    zzY(true, false, true, false);
                    int i21 = 0;
                    while (true) {
                        zzlz[] zzlzVarArr = this.zzb;
                        if (i21 < 2) {
                            this.zzc[i21].zzq();
                            zzlzVarArr[i21].zzn();
                            i21++;
                        } else {
                            this.zzg.zzd(this.zzu);
                            this.zzy.zzd();
                            this.zze.zzj();
                            zzag(1);
                            this.zzj.zzb();
                            synchronized (this) {
                                this.zzC = true;
                                notifyAll();
                            }
                            return true;
                        }
                    }
                } catch (Throwable th5) {
                    this.zzj.zzb();
                    synchronized (this) {
                        this.zzC = true;
                        notifyAll();
                        throw th5;
                    }
                }
            case 8:
                zzuw zzuwVar = (zzuw) message.obj;
                zzkz zzkzVar3 = this.zzr;
                if (zzkzVar3.zzy(zzuwVar)) {
                    zzkw zzi = zzkzVar3.zzi();
                    zzi.getClass();
                    if (!zzi.zze) {
                        float f10 = this.zzo.zzc().zzb;
                        zzlm zzlmVar3 = this.zzA;
                        zzi.zzl(f10, zzlmVar3.zza, zzlmVar3.zzl);
                    }
                    zzam(zzi.zzg.zza, zzi.zzh(), zzi.zzi());
                    if (zzi == zzkzVar3.zzj()) {
                        zzaa(zzi.zzg.zzb);
                        zzK();
                        zzi.zzh = true;
                        zzlm zzlmVar4 = this.zzA;
                        zzuy zzuyVar4 = zzlmVar4.zzb;
                        long j18 = zzi.zzg.zzb;
                        z16 = true;
                        this.zzA = zzF(zzuyVar4, j18, zzlmVar4.zzc, j18, false, 5);
                    } else {
                        z16 = true;
                    }
                    zzR();
                } else {
                    z16 = true;
                    zzkw zzk = zzkzVar3.zzk(zzuwVar);
                    if (zzk != null) {
                        zzdc.zzf(!zzk.zze);
                        float f11 = this.zzo.zzc().zzb;
                        zzlm zzlmVar5 = this.zzA;
                        zzk.zzl(f11, zzlmVar5.zza, zzlmVar5.zzl);
                        if (zzkzVar3.zzz(zzuwVar)) {
                            zzS();
                        }
                    }
                }
                z10 = z16;
                break;
            case 9:
                zzuw zzuwVar2 = (zzuw) message.obj;
                zzkz zzkzVar4 = this.zzr;
                if (zzkzVar4.zzy(zzuwVar2)) {
                    zzkzVar4.zzu(this.zzN);
                    zzR();
                } else if (zzkzVar4.zzz(zzuwVar2)) {
                    zzS();
                }
                z10 = true;
                break;
            case 10:
                zzW();
                z10 = true;
                break;
            case 11:
                int i22 = message.arg1;
                this.zzI = i22;
                int zzc = this.zzr.zzc(this.zzA.zza, i22);
                if ((zzc & 1) != 0) {
                    zzad(true);
                } else if ((zzc & 2) != 0) {
                    zzG();
                }
                zzN(false);
                z10 = true;
                break;
            case 12:
                if (message.arg1 != 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                this.zzJ = z17;
                int zzd2 = this.zzr.zzd(this.zzA.zza, z17);
                if ((zzd2 & 1) != 0) {
                    zzad(true);
                } else if ((zzd2 & 2) != 0) {
                    zzG();
                }
                zzN(false);
                z10 = true;
                break;
            case 13:
                if (message.arg1 != 0) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                AtomicBoolean atomicBoolean = (AtomicBoolean) message.obj;
                if (this.zzK != z18) {
                    this.zzK = z18;
                    if (!z18) {
                        zzlz[] zzlzVarArr2 = this.zzb;
                        for (int i23 = 0; i23 < 2; i23++) {
                            zzlzVarArr2[i23].zzp();
                        }
                    }
                }
                if (atomicBoolean != null) {
                    synchronized (this) {
                        atomicBoolean.set(true);
                        notifyAll();
                    }
                }
                z10 = true;
                break;
            case 14:
                zzlq zzlqVar = (zzlq) message.obj;
                if (zzlqVar.zzb() == this.zzk) {
                    zzaA(zzlqVar);
                    int i24 = this.zzA.zze;
                    if (i24 == 3 || i24 == 2) {
                        this.zzi.zzj(2);
                    }
                } else {
                    this.zzi.zzc(15, zzlqVar).zza();
                }
                z10 = true;
                break;
            case 15:
                zzlq zzlqVar2 = (zzlq) message.obj;
                Looper zzb = zzlqVar2.zzb();
                if (!zzb.getThread().isAlive()) {
                    zzdx.zzf("TAG", "Trying to send message on a dead thread.");
                    zzlqVar2.zzh(false);
                } else {
                    this.zzq.zzd(zzb, null).zzi(new zzkf(this, zzlqVar2));
                }
                z10 = true;
                break;
            case 16:
                zzP((zzbb) message.obj, false);
                z10 = true;
                break;
            case 17:
                zzkh zzkhVar = (zzkh) message.obj;
                this.zzB.zza(1);
                i14 = zzkhVar.zzb;
                if (i14 != -1) {
                    list2 = zzkhVar.zza;
                    zzwvVar2 = zzkhVar.zzd;
                    zzls zzlsVar = new zzls(list2, zzwvVar2);
                    i15 = zzkhVar.zzb;
                    j14 = zzkhVar.zzc;
                    this.zzM = new zzkl(zzlsVar, i15, j14);
                }
                zzll zzllVar = this.zzs;
                list = zzkhVar.zza;
                zzwvVar = zzkhVar.zzd;
                zzO(zzllVar.zzn(list, zzwvVar), false);
                z10 = true;
                break;
            case 18:
                zzkh zzkhVar2 = (zzkh) message.obj;
                int i25 = message.arg1;
                this.zzB.zza(1);
                zzll zzllVar2 = this.zzs;
                if (i25 == -1) {
                    i25 = zzllVar2.zza();
                }
                list3 = zzkhVar2.zza;
                zzwvVar3 = zzkhVar2.zzd;
                zzO(zzllVar2.zzk(i25, list3, zzwvVar3), false);
                z10 = true;
                break;
            case 19:
                this.zzB.zza(1);
                zzll zzllVar3 = this.zzs;
                int i26 = ((zzki) message.obj).zza;
                zzO(zzllVar3.zzl(0, 0, 0, null), false);
                z10 = true;
                break;
            case 20:
                this.zzB.zza(1);
                zzO(this.zzs.zzm(message.arg1, message.arg2, (zzwv) message.obj), false);
                z10 = true;
                break;
            case 21:
                this.zzB.zza(1);
                zzO(this.zzs.zzo((zzwv) message.obj), false);
                z10 = true;
                break;
            case 22:
                zzO(this.zzs.zzb(), true);
                z10 = true;
                break;
            case 23:
                if (message.arg1 != 0) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                this.zzD = z19;
                zzZ();
                if (this.zzE) {
                    zzkz zzkzVar5 = this.zzr;
                    if (zzkzVar5.zzn() != zzkzVar5.zzj()) {
                        zzad(true);
                        zzN(false);
                    }
                }
                z10 = true;
                break;
            case 24:
            default:
                return false;
            case 25:
                zzX();
                z10 = true;
                break;
            case 26:
                zzX();
                z10 = true;
                break;
            case 27:
                this.zzB.zza(1);
                zzO(this.zzs.zzc(message.arg1, message.arg2, (List) message.obj), false);
                z10 = true;
                break;
            case 28:
                zzis zzisVar = (zzis) message.obj;
                this.zzT = zzisVar;
                this.zzr.zzw(this.zzA.zza, zzisVar);
                z10 = true;
                break;
            case 29:
                this.zzB.zza(1);
                zzY(false, false, false, true);
                this.zzg.zzc(this.zzu);
                if (true != this.zzA.zza.zzo()) {
                    i16 = 2;
                } else {
                    i16 = 4;
                }
                zzag(i16);
                zzan();
                this.zzs.zzg(this.zzh.zze());
                this.zzi.zzj(2);
                z10 = true;
                break;
            case 30:
                Pair pair = (Pair) message.obj;
                Object obj2 = pair.first;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) pair.second;
                zzlz[] zzlzVarArr3 = this.zzb;
                for (int i27 = 0; i27 < 2; i27++) {
                    zzlzVarArr3[i27].zzv(obj2);
                }
                int i28 = this.zzA.zze;
                if (i28 == 3 || i28 == 2) {
                    this.zzi.zzj(2);
                }
                if (atomicBoolean2 != null) {
                    synchronized (this) {
                        atomicBoolean2.set(true);
                        notifyAll();
                    }
                }
                z10 = true;
                break;
            case 31:
                zze zzeVar2 = (zze) message.obj;
                int i29 = message.arg1;
                this.zze.zzk(zzeVar2);
                zzhw zzhwVar = this.zzy;
                if (i29 != 0) {
                    zzeVar = zzeVar2;
                }
                zzhwVar.zze(zzeVar);
                zzan();
                z10 = true;
                break;
            case 32:
                zzah(((Float) message.obj).floatValue());
                z10 = true;
                break;
            case 33:
                int i30 = message.arg1;
                zzlm zzlmVar6 = this.zzA;
                zzap(zzlmVar6.zzl, i30, zzlmVar6.zzn, zzlmVar6.zzm);
                z10 = true;
                break;
            case 34:
                zzah(this.zzW);
                z10 = true;
                break;
        }
        zzT();
        return z10;
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    public final void zza(int i10) {
        this.zzi.zzd(33, i10, 0).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    public final void zzb(float f10) {
        this.zzi.zzj(34);
    }

    @Override // com.google.android.gms.internal.ads.zzif
    public final void zzc(zzbb zzbbVar) {
        this.zzi.zzc(16, zzbbVar).zza();
    }

    public final Looper zze() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public final /* bridge */ /* synthetic */ void zzj(zzwu zzwuVar) {
        this.zzi.zzc(9, (zzuw) zzwuVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final void zzk() {
        zzdq zzdqVar = this.zzi;
        zzdqVar.zzg(2);
        zzdqVar.zzj(22);
    }

    @Override // com.google.android.gms.internal.ads.zzuv
    public final void zzl(zzuw zzuwVar) {
        this.zzi.zzc(8, zzuwVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzyu
    public final void zzm() {
        this.zzi.zzj(10);
    }

    public final void zzn() {
        this.zzi.zzb(29).zza();
    }

    public final void zzo(zzbl zzblVar, int i10, long j10) {
        this.zzi.zzc(3, new zzkl(zzblVar, i10, j10)).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final synchronized void zzp(zzlq zzlqVar) {
        if (!this.zzC && this.zzk.getThread().isAlive()) {
            this.zzi.zzc(14, zzlqVar).zza();
            return;
        }
        zzdx.zzf("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        zzlqVar.zzh(false);
    }

    public final void zzq(zze zzeVar, boolean z10) {
        this.zzi.zze(31, 0, 0, zzeVar).zza();
    }

    public final void zzr(boolean z10, int i10, int i11) {
        this.zzi.zzd(1, z10 ? 1 : 0, (i11 << 4) | 1).zza();
    }

    public final void zzs(float f10) {
        this.zzi.zzc(32, Float.valueOf(f10)).zza();
    }

    public final void zzt() {
        this.zzi.zzb(6).zza();
    }

    public final synchronized boolean zzu() {
        if (!this.zzC && this.zzk.getThread().isAlive()) {
            this.zzi.zzj(7);
            zzat(new zzkb(this), this.zzt);
            return this.zzC;
        }
        return true;
    }

    public final synchronized boolean zzv(Object obj, long j10) {
        if (!this.zzC && this.zzk.getThread().isAlive()) {
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            this.zzi.zzc(30, new Pair(obj, atomicBoolean)).zza();
            if (j10 != -9223372036854775807L) {
                zzat(new zzke(atomicBoolean), j10);
                return atomicBoolean.get();
            }
        }
        return true;
    }

    public final void zzw(List list, int i10, long j10, zzwv zzwvVar) {
        this.zzi.zzc(17, new zzkh(list, zzwvVar, i10, j10, null)).zza();
    }
}
