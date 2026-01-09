package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzka extends zzg implements zzit {
    public static final /* synthetic */ int zzd = 0;
    private final zzdf zzA;
    private int zzB;
    private int zzC;
    private boolean zzD;
    private zzma zzE;
    private zzis zzF;
    private zzbd zzG;
    private zzat zzH;
    private Object zzI;
    private Surface zzJ;
    private int zzK;
    private zzel zzL;
    private zze zzM;
    private float zzN;
    private boolean zzO;
    private boolean zzP;
    private boolean zzQ;
    private int zzR;
    private zzat zzS;
    private zzlm zzT;
    private int zzU;
    private long zzV;
    private final zzje zzW;
    private zzwv zzX;
    final zzyw zzb;
    final zzbd zzc;
    private final zzdj zze = new zzdj(zzdg.zza);
    private final Context zzf;
    private final zzbh zzg;
    private final zzlu[] zzh;
    private final zzlu[] zzi;
    private final zzyv zzj;
    private final zzdq zzk;
    private final zzkn zzl;
    private final zzdw zzm;
    private final CopyOnWriteArraySet zzn;
    private final zzbj zzo;
    private final List zzp;
    private final boolean zzq;
    private final zzmg zzr;
    private final Looper zzs;
    private final zzzd zzt;
    private final zzdg zzu;
    private final zzjw zzv;
    private final zzjx zzw;
    private final zzme zzx;
    private final zzmf zzy;
    private final long zzz;

    static {
        zzaq.zzb("media3.exoplayer");
    }

    public zzka(zzir zzirVar, zzbh zzbhVar) {
        zzir zzirVar2;
        try {
            zzdx.zze("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.6.0] [" + zzeu.zzb + b9.i.f23668e);
            this.zzf = zzirVar.zza.getApplicationContext();
            this.zzr = (zzmg) zzirVar.zzh.apply(zzirVar.zzb);
            this.zzR = zzirVar.zzj;
            this.zzM = zzirVar.zzk;
            this.zzK = zzirVar.zzl;
            this.zzO = false;
            this.zzz = zzirVar.zzp;
            zzjw zzjwVar = new zzjw(this, null);
            this.zzv = zzjwVar;
            this.zzw = new zzjx(null);
            zzlu[] zzac = zzcdt.zzac(((zzik) zzirVar.zzc).zza.zza, new Handler(zzirVar.zzi), zzjwVar, zzjwVar, zzjwVar, zzjwVar);
            this.zzh = zzac;
            int length = zzac.length;
            this.zzi = new zzlu[2];
            int i10 = 0;
            while (true) {
                zzlu[] zzluVarArr = this.zzi;
                int length2 = zzluVarArr.length;
                if (i10 >= 2) {
                    break;
                }
                zzlu zzluVar = this.zzh[i10];
                zzluVarArr[i10] = null;
                i10++;
            }
            zzyv zzyvVar = (zzyv) zzirVar.zze.zza();
            this.zzj = zzyvVar;
            zzir.zza(((zzil) zzirVar.zzd).zza);
            zzzh zzh = zzzh.zzh(((zzio) zzirVar.zzg).zza);
            this.zzt = zzh;
            this.zzq = zzirVar.zzm;
            this.zzE = zzirVar.zzn;
            Looper looper = zzirVar.zzi;
            this.zzs = looper;
            zzdg zzdgVar = zzirVar.zzb;
            this.zzu = zzdgVar;
            this.zzg = zzbhVar;
            zzdw zzdwVar = new zzdw(looper, zzdgVar, new zzjd(this));
            this.zzm = zzdwVar;
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.zzn = copyOnWriteArraySet;
            this.zzp = new ArrayList();
            this.zzX = new zzwv(0);
            this.zzF = zzis.zza;
            int length3 = this.zzh.length;
            zzyw zzywVar = new zzyw(new zzly[2], new zzyp[2], zzbt.zza, null);
            this.zzb = zzywVar;
            this.zzo = new zzbj();
            zzbc zzbcVar = new zzbc();
            zzbcVar.zzc(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            zzyvVar.zzn();
            zzbcVar.zzd(29, true);
            zzbcVar.zzd(23, false);
            zzbcVar.zzd(25, false);
            zzbcVar.zzd(33, false);
            zzbcVar.zzd(26, false);
            zzbcVar.zzd(34, false);
            zzbd zze = zzbcVar.zze();
            this.zzc = zze;
            zzbc zzbcVar2 = new zzbc();
            zzbcVar2.zzb(zze);
            zzbcVar2.zza(4);
            zzbcVar2.zza(10);
            this.zzG = zzbcVar2.zze();
            this.zzk = zzdgVar.zzd(looper, null);
            zzje zzjeVar = new zzje(this);
            this.zzW = zzjeVar;
            this.zzT = zzlm.zzh(zzywVar);
            this.zzr.zzT(zzbhVar, looper);
            zzoz zzozVar = new zzoz(zzirVar.zzs);
            zzkn zzknVar = new zzkn(this.zzf, this.zzh, this.zzi, zzyvVar, zzywVar, (zzkr) zzirVar.zzf.zza(), zzh, 0, false, this.zzr, this.zzE, zzirVar.zzt, zzirVar.zzo, false, false, looper, zzdgVar, zzjeVar, zzozVar, null, this.zzF);
            this.zzl = zzknVar;
            Looper zze2 = zzknVar.zze();
            this.zzN = 1.0f;
            zzat zzatVar = zzat.zza;
            this.zzH = zzatVar;
            this.zzS = zzatVar;
            this.zzU = -1;
            int i11 = zzcv.zza;
            this.zzP = true;
            zzmg zzmgVar = this.zzr;
            zzmgVar.getClass();
            zzdwVar.zzb(zzmgVar);
            zzh.zzf(new Handler(looper), this.zzr);
            copyOnWriteArraySet.add(this.zzv);
            if (zzeu.zza >= 31) {
                zzirVar2 = zzirVar;
                zzdgVar.zzd(zzknVar.zze(), null).zzi(new zzjs(this.zzf, zzirVar2.zzq, this, zzozVar));
            } else {
                zzirVar2 = zzirVar;
            }
            zzdf zzdfVar = new zzdf(0, zze2, looper, zzdgVar, new zzjf(this));
            this.zzA = zzdfVar;
            zzdfVar.zzb(new zzjg(this));
            new zzhs(zzirVar2.zza, zze2, zzirVar2.zzi, this.zzv, zzdgVar);
            this.zzx = new zzme(zzirVar2.zza, zze2, zzdgVar);
            this.zzy = new zzmf(zzirVar2.zza, zze2, zzdgVar);
            int i12 = zzo.zza;
            zzcd zzcdVar = zzcd.zza;
            this.zzL = zzel.zza;
            zzknVar.zzq(this.zzM, false);
            zzac(1, 3, this.zzM);
            zzac(2, 4, Integer.valueOf(this.zzK));
            zzac(2, 5, 0);
            zzac(1, 9, Boolean.valueOf(this.zzO));
            zzac(2, 7, this.zzw);
            zzac(6, 8, this.zzw);
            zzac(-1, 16, Integer.valueOf(this.zzR));
        } finally {
            this.zze.zze();
        }
    }

    public static /* synthetic */ void zzI(zzka zzkaVar) {
        int i10 = zzeu.zza;
        zzkaVar.zzA.zzc(Integer.valueOf(zzcj.zzc(zzkaVar.zzf).generateAudioSessionId()));
    }

    public static /* synthetic */ void zzJ(zzka zzkaVar, zzkk zzkkVar) {
        boolean z10;
        long j10;
        boolean z11;
        int i10 = zzkaVar.zzB - zzkkVar.zzb;
        zzkaVar.zzB = i10;
        boolean z12 = true;
        if (zzkkVar.zzc) {
            zzkaVar.zzC = zzkkVar.zzd;
            zzkaVar.zzD = true;
        }
        if (i10 == 0) {
            zzbl zzblVar = zzkkVar.zza.zza;
            if (!zzkaVar.zzT.zza.zzo() && zzblVar.zzo()) {
                zzkaVar.zzU = -1;
                zzkaVar.zzV = 0L;
            }
            if (!zzblVar.zzo()) {
                List zzw = ((zzls) zzblVar).zzw();
                int size = zzw.size();
                List list = zzkaVar.zzp;
                if (size == list.size()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zzdc.zzf(z11);
                for (int i11 = 0; i11 < zzw.size(); i11++) {
                    ((zzjy) list.get(i11)).zzc((zzbl) zzw.get(i11));
                }
            }
            long j11 = -9223372036854775807L;
            if (zzkaVar.zzD) {
                if (zzkkVar.zza.zzb.equals(zzkaVar.zzT.zzb) && zzkkVar.zza.zzd == zzkaVar.zzT.zzs) {
                    z12 = false;
                }
                if (z12) {
                    if (!zzblVar.zzo() && !zzkkVar.zza.zzb.zzb()) {
                        zzlm zzlmVar = zzkkVar.zza;
                        zzuy zzuyVar = zzlmVar.zzb;
                        j10 = zzlmVar.zzd;
                        zzkaVar.zzV(zzblVar, zzuyVar, j10);
                    } else {
                        j10 = zzkkVar.zza.zzd;
                    }
                    z10 = z12;
                    j11 = j10;
                } else {
                    z10 = z12;
                }
            } else {
                z10 = false;
            }
            zzkaVar.zzD = false;
            zzkaVar.zzaf(zzkkVar.zza, 1, z10, zzkaVar.zzC, j11, -1, false);
        }
    }

    public static /* synthetic */ void zzK(zzka zzkaVar, int i10, int i11) {
        zzkaVar.zzah();
        Integer valueOf = Integer.valueOf(i11);
        zzkaVar.zzac(1, 10, valueOf);
        zzkaVar.zzac(2, 10, valueOf);
        zzjh zzjhVar = new zzjh(i11);
        zzdw zzdwVar = zzkaVar.zzm;
        zzdwVar.zzd(21, zzjhVar);
        zzdwVar.zzc();
    }

    public static /* bridge */ /* synthetic */ void zzO(zzka zzkaVar, SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zzkaVar.zzad(surface);
        zzkaVar.zzJ = surface;
    }

    private final int zzR(zzlm zzlmVar) {
        zzbl zzblVar = zzlmVar.zza;
        if (zzblVar.zzo()) {
            return this.zzU;
        }
        return zzblVar.zzn(zzlmVar.zzb.zza, this.zzo).zzc;
    }

    private final long zzS(zzlm zzlmVar) {
        zzuy zzuyVar = zzlmVar.zzb;
        if (zzuyVar.zzb()) {
            zzbl zzblVar = zzlmVar.zza;
            zzblVar.zzn(zzuyVar.zza, this.zzo);
            long j10 = zzlmVar.zzc;
            if (j10 == -9223372036854775807L) {
                long j11 = zzblVar.zze(zzR(zzlmVar), this.zza, 0L).zzl;
                return zzeu.zzv(0L);
            }
            return zzeu.zzv(0L) + zzeu.zzv(j10);
        }
        return zzeu.zzv(zzT(zzlmVar));
    }

    private final long zzT(zzlm zzlmVar) {
        zzbl zzblVar = zzlmVar.zza;
        if (zzblVar.zzo()) {
            return zzeu.zzs(this.zzV);
        }
        long j10 = zzlmVar.zzs;
        zzuy zzuyVar = zzlmVar.zzb;
        if (zzuyVar.zzb()) {
            return j10;
        }
        zzV(zzblVar, zzuyVar, j10);
        return j10;
    }

    private static long zzU(zzlm zzlmVar) {
        zzbk zzbkVar = new zzbk();
        zzbj zzbjVar = new zzbj();
        zzbl zzblVar = zzlmVar.zza;
        zzblVar.zzn(zzlmVar.zzb.zza, zzbjVar);
        long j10 = zzlmVar.zzc;
        if (j10 == -9223372036854775807L) {
            long j11 = zzblVar.zze(zzbjVar.zzc, zzbkVar, 0L).zzl;
            return 0L;
        }
        return j10;
    }

    private final long zzV(zzbl zzblVar, zzuy zzuyVar, long j10) {
        zzblVar.zzn(zzuyVar.zza, this.zzo);
        return j10;
    }

    private final Pair zzW(zzbl zzblVar, int i10, long j10) {
        if (zzblVar.zzo()) {
            this.zzU = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.zzV = j10;
            return null;
        }
        if (i10 == -1 || i10 >= zzblVar.zzc()) {
            i10 = zzblVar.zzg(false);
            long j11 = zzblVar.zze(i10, this.zza, 0L).zzl;
            j10 = zzeu.zzv(0L);
        }
        return zzblVar.zzl(this.zza, this.zzo, i10, zzeu.zzs(j10));
    }

    private static zzlm zzX(zzlm zzlmVar, int i10) {
        zzlm zzf = zzlmVar.zzf(i10);
        if (i10 != 1 && i10 != 4) {
            return zzf;
        }
        return zzf.zza(false);
    }

    private final zzlm zzY(zzlm zzlmVar, zzbl zzblVar, Pair pair) {
        boolean z10;
        zzuy zzuyVar;
        zzxd zzxdVar;
        zzyw zzywVar;
        List list;
        int i10;
        long j10;
        if (!zzblVar.zzo() && pair == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        zzdc.zzd(z10);
        zzbl zzblVar2 = zzlmVar.zza;
        long zzS = zzS(zzlmVar);
        zzlm zzg = zzlmVar.zzg(zzblVar);
        if (zzblVar.zzo()) {
            zzuy zzi = zzlm.zzi();
            long zzs = zzeu.zzs(this.zzV);
            zzlm zzb = zzg.zzc(zzi, zzs, zzs, zzs, 0L, zzxd.zza, this.zzb, zzfww.zzn()).zzb(zzi);
            zzb.zzq = zzb.zzs;
            return zzb;
        }
        zzuy zzuyVar2 = zzg.zzb;
        Object obj = zzuyVar2.zza;
        int i11 = zzeu.zza;
        boolean z11 = !obj.equals(pair.first);
        if (z11) {
            zzuyVar = new zzuy(pair.first, -1L);
        } else {
            zzuyVar = zzuyVar2;
        }
        long longValue = ((Long) pair.second).longValue();
        long zzs2 = zzeu.zzs(zzS);
        if (!zzblVar2.zzo()) {
            zzblVar2.zzn(obj, this.zzo);
        }
        if (!z11 && longValue >= zzs2) {
            if (i10 == 0) {
                int zza = zzblVar.zza(zzg.zzk.zza);
                if (zza != -1) {
                    zzbj zzbjVar = this.zzo;
                    if (zzblVar.zzd(zza, zzbjVar, false).zzc == zzblVar.zzn(zzuyVar.zza, zzbjVar).zzc) {
                        return zzg;
                    }
                }
                Object obj2 = zzuyVar.zza;
                zzbj zzbjVar2 = this.zzo;
                zzblVar.zzn(obj2, zzbjVar2);
                if (zzuyVar.zzb()) {
                    j10 = zzbjVar2.zzf(zzuyVar.zzb, zzuyVar.zzc);
                } else {
                    j10 = zzbjVar2.zzd;
                }
                zzlm zzb2 = zzg.zzc(zzuyVar, zzg.zzs, zzg.zzs, zzg.zzd, j10 - zzg.zzs, zzg.zzh, zzg.zzi, zzg.zzj).zzb(zzuyVar);
                zzb2.zzq = j10;
                return zzb2;
            }
            zzuy zzuyVar3 = zzuyVar;
            zzdc.zzf(!zzuyVar3.zzb());
            long max = Math.max(0L, zzg.zzr - (longValue - zzs2));
            long j11 = zzg.zzq;
            if (zzg.zzk.equals(zzuyVar2)) {
                j11 = longValue + max;
            }
            zzlm zzc = zzg.zzc(zzuyVar3, longValue, longValue, longValue, max, zzg.zzh, zzg.zzi, zzg.zzj);
            zzc.zzq = j11;
            return zzc;
        }
        zzuy zzuyVar4 = zzuyVar;
        zzdc.zzf(!zzuyVar4.zzb());
        if (z11) {
            zzxdVar = zzxd.zza;
        } else {
            zzxdVar = zzg.zzh;
        }
        zzxd zzxdVar2 = zzxdVar;
        if (z11) {
            zzywVar = this.zzb;
        } else {
            zzywVar = zzg.zzi;
        }
        zzyw zzywVar2 = zzywVar;
        if (z11) {
            list = zzfww.zzn();
        } else {
            list = zzg.zzj;
        }
        zzlm zzb3 = zzg.zzc(zzuyVar4, longValue, longValue, longValue, 0L, zzxdVar2, zzywVar2, list).zzb(zzuyVar4);
        zzb3.zzq = longValue;
        return zzb3;
    }

    private final zzlq zzZ(zzlp zzlpVar) {
        int zzR = zzR(this.zzT);
        zzbl zzblVar = this.zzT.zza;
        if (zzR == -1) {
            zzR = 0;
        }
        zzdg zzdgVar = this.zzu;
        zzkn zzknVar = this.zzl;
        return new zzlq(zzknVar, zzlpVar, zzblVar, zzR, zzdgVar, zzknVar.zze());
    }

    public final /* synthetic */ void zzaa(zzkk zzkkVar) {
        this.zzk.zzi(new zzjj(this, zzkkVar));
    }

    public final void zzab(int i10, int i11) {
        if (i10 == this.zzL.zzb() && i11 == this.zzL.zza()) {
            return;
        }
        this.zzL = new zzel(i10, i11);
        zzdw zzdwVar = this.zzm;
        zzdwVar.zzd(24, new zzja(i10, i11));
        zzdwVar.zzc();
        zzac(2, 14, new zzel(i10, i11));
    }

    private final void zzac(int i10, int i11, Object obj) {
        zzlu[] zzluVarArr = this.zzh;
        int length = zzluVarArr.length;
        for (int i12 = 0; i12 < 2; i12++) {
            zzlu zzluVar = zzluVarArr[i12];
            if (i10 == -1 || zzluVar.zzb() == i10) {
                zzlq zzZ = zzZ(zzluVar);
                zzZ.zzf(i11);
                zzZ.zze(obj);
                zzZ.zzd();
            }
        }
        zzlu[] zzluVarArr2 = this.zzi;
        int length2 = zzluVarArr2.length;
        for (int i13 = 0; i13 < 2; i13++) {
            zzlu zzluVar2 = zzluVarArr2[i13];
            if (zzluVar2 != null && (i10 == -1 || zzluVar2.zzb() == i10)) {
                zzlq zzZ2 = zzZ(zzluVar2);
                zzZ2.zzf(i11);
                zzZ2.zze(obj);
                zzZ2.zzd();
            }
        }
    }

    public final void zzad(Object obj) {
        long j10;
        Object obj2 = this.zzI;
        boolean z10 = false;
        if (obj2 != null && obj2 != obj) {
            z10 = true;
        }
        if (z10) {
            j10 = this.zzz;
        } else {
            j10 = -9223372036854775807L;
        }
        boolean zzv = this.zzl.zzv(obj, j10);
        if (z10) {
            Object obj3 = this.zzI;
            Surface surface = this.zzJ;
            if (obj3 == surface) {
                surface.release();
                this.zzJ = null;
            }
        }
        this.zzI = obj;
        if (!zzv) {
            zzae(zzii.zzd(new zzko(3), 1003));
        }
    }

    private final void zzae(zzii zziiVar) {
        zzlm zzlmVar = this.zzT;
        zzlm zzb = zzlmVar.zzb(zzlmVar.zzb);
        zzb.zzq = zzb.zzs;
        zzb.zzr = 0L;
        zzlm zzX = zzX(zzb, 1);
        if (zziiVar != null) {
            zzX = zzX.zze(zziiVar);
        }
        this.zzB++;
        this.zzl.zzt();
        zzaf(zzX, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:258:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x045a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0465 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x046f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x047f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x048b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x04a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x04b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x04c8  */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzaf(com.google.android.gms.internal.ads.zzlm r43, int r44, boolean r45, int r46, long r47, int r49, boolean r50) {
        /*
            Method dump skipped, instructions count: 1242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzka.zzaf(com.google.android.gms.internal.ads.zzlm, int, boolean, int, long, int, boolean):void");
    }

    private final void zzag() {
        int zzg = zzg();
        if (zzg != 2 && zzg != 3) {
            this.zzx.zza(false);
            this.zzy.zza(false);
            return;
        }
        zzah();
        boolean z10 = this.zzT.zzp;
        this.zzx.zza(zzv());
        this.zzy.zza(zzv());
    }

    private final void zzah() {
        IllegalStateException illegalStateException;
        this.zze.zzb();
        Looper looper = this.zzs;
        if (Thread.currentThread() != looper.getThread()) {
            Object[] objArr = {Thread.currentThread().getName(), looper.getThread().getName()};
            int i10 = zzeu.zza;
            String format = String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", objArr);
            if (!this.zzP) {
                if (this.zzQ) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                zzdx.zzg("ExoPlayerImpl", format, illegalStateException);
                this.zzQ = true;
                return;
            }
            throw new IllegalStateException(format);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzit
    public final void zzA() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzeu.zzb;
        String zza = zzaq.zza();
        zzdx.zze("ExoPlayerImpl", "Release " + hexString + " [AndroidXMedia3/1.6.0] [" + str + "] [" + zza + b9.i.f23668e);
        zzah();
        this.zzx.zza(false);
        this.zzy.zza(false);
        if (!this.zzl.zzu()) {
            zzdw zzdwVar = this.zzm;
            zzdwVar.zzd(10, new zzjb());
            zzdwVar.zzc();
        }
        this.zzm.zze();
        this.zzk.zzf(null);
        zzzd zzzdVar = this.zzt;
        zzmg zzmgVar = this.zzr;
        zzzdVar.zzg(zzmgVar);
        zzlm zzlmVar = this.zzT;
        boolean z10 = zzlmVar.zzp;
        zzlm zzX = zzX(zzlmVar, 1);
        this.zzT = zzX;
        zzlm zzb = zzX.zzb(zzX.zzb);
        this.zzT = zzb;
        zzb.zzq = zzb.zzs;
        this.zzT.zzr = 0L;
        zzmgVar.zzR();
        Surface surface = this.zzJ;
        if (surface != null) {
            surface.release();
            this.zzJ = null;
        }
        int i10 = zzcv.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzit
    public final void zzB(zzmj zzmjVar) {
        zzah();
        this.zzr.zzS(zzmjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzit
    public final void zzC(zzva zzvaVar) {
        boolean z10;
        zzah();
        List singletonList = Collections.singletonList(zzvaVar);
        zzah();
        zzah();
        zzR(this.zzT);
        zzl();
        this.zzB++;
        List list = this.zzp;
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i10 = size - 1; i10 >= 0; i10--) {
                list.remove(i10);
            }
            this.zzX = this.zzX.zzh(0, size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < singletonList.size(); i11++) {
            zzlj zzljVar = new zzlj((zzva) singletonList.get(i11), this.zzq);
            arrayList.add(zzljVar);
            list.add(i11, new zzjy(zzljVar.zzb, zzljVar.zza));
        }
        this.zzX = this.zzX.zzg(0, arrayList.size());
        zzls zzlsVar = new zzls(list, this.zzX);
        if (!zzlsVar.zzo() && zzlsVar.zzc() < 0) {
            throw new zzaa(zzlsVar, -1, -9223372036854775807L);
        }
        int zzg = zzlsVar.zzg(false);
        zzlm zzY = zzY(this.zzT, zzlsVar, zzW(zzlsVar, zzg, -9223372036854775807L));
        int i12 = zzY.zze;
        if (zzg != -1 && i12 != 1) {
            i12 = 4;
            if (!zzlsVar.zzo() && zzg < zzlsVar.zzc()) {
                i12 = 2;
            }
        }
        zzlm zzX = zzX(zzY, i12);
        this.zzl.zzw(arrayList, zzg, zzeu.zzs(-9223372036854775807L), this.zzX);
        if (!this.zzT.zzb.zza.equals(zzX.zzb.zza) && !this.zzT.zza.zzo()) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzaf(zzX, 0, z10, 4, zzT(zzX), -1, false);
    }

    public final zzii zzE() {
        zzah();
        return this.zzT.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzg
    public final void zzb(int i10, long j10, int i11, boolean z10) {
        boolean z11;
        zzah();
        if (i10 != -1) {
            if (i10 >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            zzdc.zzd(z11);
            zzbl zzblVar = this.zzT.zza;
            if (!zzblVar.zzo() && i10 >= zzblVar.zzc()) {
                return;
            }
            this.zzr.zzv();
            this.zzB++;
            if (zzx()) {
                zzdx.zzf("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                zzkk zzkkVar = new zzkk(this.zzT);
                zzkkVar.zza(1);
                this.zzW.zza.zzaa(zzkkVar);
                return;
            }
            zzlm zzlmVar = this.zzT;
            int i12 = zzlmVar.zze;
            if (i12 == 3 || (i12 == 4 && !zzblVar.zzo())) {
                zzlmVar = zzX(this.zzT, 2);
            }
            int zze = zze();
            zzlm zzY = zzY(zzlmVar, zzblVar, zzW(zzblVar, i10, j10));
            this.zzl.zzo(zzblVar, i10, zzeu.zzs(j10));
            zzaf(zzY, 0, true, 1, zzT(zzY), zze, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final int zzc() {
        zzah();
        if (zzx()) {
            return this.zzT.zzb.zzb;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final int zzd() {
        zzah();
        if (zzx()) {
            return this.zzT.zzb.zzc;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final int zze() {
        zzah();
        int zzR = zzR(this.zzT);
        if (zzR == -1) {
            return 0;
        }
        return zzR;
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final int zzf() {
        zzah();
        if (this.zzT.zza.zzo()) {
            return 0;
        }
        zzlm zzlmVar = this.zzT;
        return zzlmVar.zza.zza(zzlmVar.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final int zzg() {
        zzah();
        return this.zzT.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final int zzh() {
        zzah();
        return this.zzT.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final int zzi() {
        zzah();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final long zzj() {
        zzah();
        if (zzx()) {
            zzlm zzlmVar = this.zzT;
            if (zzlmVar.zzk.equals(zzlmVar.zzb)) {
                return zzeu.zzv(this.zzT.zzq);
            }
            return zzm();
        }
        zzah();
        if (this.zzT.zza.zzo()) {
            return this.zzV;
        }
        zzlm zzlmVar2 = this.zzT;
        long j10 = 0;
        if (zzlmVar2.zzk.zzd != zzlmVar2.zzb.zzd) {
            return zzeu.zzv(zzlmVar2.zza.zze(zze(), this.zza, 0L).zzm);
        }
        long j11 = zzlmVar2.zzq;
        if (this.zzT.zzk.zzb()) {
            zzlm zzlmVar3 = this.zzT;
            zzlmVar3.zza.zzn(zzlmVar3.zzk.zza, this.zzo).zzg(this.zzT.zzk.zzb);
        } else {
            j10 = j11;
        }
        zzlm zzlmVar4 = this.zzT;
        zzV(zzlmVar4.zza, zzlmVar4.zzk, j10);
        return zzeu.zzv(j10);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final long zzk() {
        zzah();
        return zzS(this.zzT);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final long zzl() {
        zzah();
        return zzeu.zzv(zzT(this.zzT));
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final long zzm() {
        zzah();
        if (!zzx()) {
            zzbl zzo = zzo();
            if (zzo.zzo()) {
                return -9223372036854775807L;
            }
            return zzeu.zzv(zzo.zze(zze(), this.zza, 0L).zzm);
        }
        zzlm zzlmVar = this.zzT;
        zzuy zzuyVar = zzlmVar.zzb;
        zzbl zzblVar = zzlmVar.zza;
        Object obj = zzuyVar.zza;
        zzbj zzbjVar = this.zzo;
        zzblVar.zzn(obj, zzbjVar);
        return zzeu.zzv(zzbjVar.zzf(zzuyVar.zzb, zzuyVar.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final long zzn() {
        zzah();
        return zzeu.zzv(this.zzT.zzr);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final zzbl zzo() {
        zzah();
        return this.zzT.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final zzbt zzp() {
        zzah();
        return this.zzT.zzi.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final void zzq() {
        int i10;
        zzah();
        zzlm zzlmVar = this.zzT;
        if (zzlmVar.zze != 1) {
            return;
        }
        zzlm zze = zzlmVar.zze(null);
        if (true != zze.zza.zzo()) {
            i10 = 2;
        } else {
            i10 = 4;
        }
        zzlm zzX = zzX(zze, i10);
        this.zzB++;
        this.zzl.zzn();
        zzaf(zzX, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final void zzr(boolean z10) {
        zzah();
        zzlm zzlmVar = this.zzT;
        int i10 = zzlmVar.zzn;
        int i11 = 0;
        if (i10 == 1) {
            if (!z10) {
                i10 = 1;
                i11 = 1;
            } else {
                i10 = 1;
            }
        }
        if (zzlmVar.zzl == z10 && i10 == i11 && zzlmVar.zzm == 1) {
            return;
        }
        this.zzB++;
        zzlm zzd2 = zzlmVar.zzd(z10, 1, i11);
        this.zzl.zzr(z10, 1, i11);
        zzaf(zzd2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final void zzs(Surface surface) {
        int i10;
        zzah();
        zzad(surface);
        if (surface == null) {
            i10 = 0;
        } else {
            i10 = -1;
        }
        zzab(i10, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final void zzt(float f10) {
        zzah();
        int i10 = zzeu.zza;
        float max = Math.max(0.0f, Math.min(f10, 1.0f));
        if (this.zzN == max) {
            return;
        }
        this.zzN = max;
        this.zzl.zzs(max);
        zzdw zzdwVar = this.zzm;
        zzdwVar.zzd(22, new zziz(max));
        zzdwVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final void zzu() {
        zzah();
        zzae(null);
        int i10 = zzcv.zza;
        zzfww zzn = zzfww.zzn();
        long j10 = this.zzT.zzs;
        zzfww.zzl(zzn);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final boolean zzv() {
        zzah();
        return this.zzT.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final boolean zzw() {
        zzah();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    public final boolean zzx() {
        zzah();
        return this.zzT.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzit
    public final int zzy() {
        zzah();
        int length = this.zzh.length;
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzit
    public final void zzz(zzmj zzmjVar) {
        this.zzr.zzu(zzmjVar);
    }
}
