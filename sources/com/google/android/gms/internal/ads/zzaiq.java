package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzaiq implements zzadc, zzaeb {
    private long zzA;
    private int zzB;
    private zzagt zzC;
    private final zzajy zza;
    private final int zzb;
    private final zzek zzc;
    private final zzek zzd;
    private final zzek zze;
    private final zzek zzf;
    private final ArrayDeque zzg;
    private final zzaiu zzh;
    private final List zzi;
    private zzfww zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private int zzn;
    private zzek zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private boolean zzu;
    private long zzv;
    private zzadf zzw;
    private zzaip[] zzx;
    private long[][] zzy;
    private int zzz;

    @Deprecated
    public zzaiq() {
        this(zzajy.zza, 16);
    }

    private static int zzj(int i10) {
        if (i10 != 1751476579) {
            if (i10 != 1903435808) {
                return 0;
            }
            return 1;
        }
        return 2;
    }

    private static int zzk(zzaiz zzaizVar, long j10) {
        int zza = zzaizVar.zza(j10);
        if (zza == -1) {
            return zzaizVar.zzb(j10);
        }
        return zza;
    }

    private static long zzl(zzaiz zzaizVar, long j10, long j11) {
        int zzk = zzk(zzaizVar, j10);
        if (zzk == -1) {
            return j11;
        }
        return Math.min(zzaizVar.zzc[zzk], j11);
    }

    private final void zzm() {
        this.zzk = 0;
        this.zzn = 0;
    }

    private final void zzn(long j10) {
        zzav zzavVar;
        boolean z10;
        zzav zzavVar2;
        boolean z11;
        long j11;
        List list;
        int i10;
        int i11;
        zzadq zzadqVar;
        zzav zzavVar3;
        int i12;
        ArrayList arrayList;
        int i13;
        while (true) {
            ArrayDeque arrayDeque = this.zzg;
            if (arrayDeque.isEmpty() || ((zzex) arrayDeque.peek()).zza != j10) {
                break;
            }
            zzex zzexVar = (zzex) arrayDeque.pop();
            if (zzexVar.zzd == 1836019574) {
                zzex zza = zzexVar.zza(1835365473);
                new ArrayList();
                if (zza != null) {
                    zzavVar = zzaie.zzb(zza);
                } else {
                    zzavVar = null;
                }
                ArrayList arrayList2 = new ArrayList();
                if (this.zzB == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zzadq zzadqVar2 = new zzadq();
                zzey zzb = zzexVar.zzb(1969517665);
                if (zzb != null) {
                    zzav zzc = zzaie.zzc(zzb);
                    zzadqVar2.zzb(zzc);
                    zzavVar2 = zzc;
                } else {
                    zzavVar2 = null;
                }
                zzey zzb2 = zzexVar.zzb(1836476516);
                zzb2.getClass();
                zzav zzavVar4 = new zzav(-9223372036854775807L, zzaie.zzd(zzb2.zza));
                int i14 = this.zzb;
                if (1 != (i14 & 1)) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                ArrayList arrayList3 = arrayList2;
                boolean z12 = z11;
                zzadq zzadqVar3 = zzadqVar2;
                List zzf = zzaie.zzf(zzexVar, zzadqVar2, -9223372036854775807L, null, z12, z10, new zzaio());
                String zza2 = zzain.zza(zzf);
                long j12 = -9223372036854775807L;
                int i15 = 0;
                int i16 = 0;
                int i17 = -1;
                while (true) {
                    j11 = 0;
                    if (i15 >= zzf.size()) {
                        break;
                    }
                    zzaiz zzaizVar = (zzaiz) zzf.get(i15);
                    int i18 = zzaizVar.zzb;
                    if (i18 == 0) {
                        list = zzf;
                        i10 = i16;
                        zzadqVar = zzadqVar3;
                        arrayList = arrayList3;
                    } else {
                        zzaiw zzaiwVar = zzaizVar.zza;
                        zzadf zzadfVar = this.zzw;
                        int i19 = i16 + 1;
                        list = zzf;
                        int i20 = zzaiwVar.zzb;
                        zzaip zzaipVar = new zzaip(zzaiwVar, zzaizVar, zzadfVar.zzw(i16, i20));
                        long j13 = zzaiwVar.zze;
                        if (j13 == -9223372036854775807L) {
                            j13 = zzaizVar.zzh;
                        }
                        i10 = i19;
                        zzaei zzaeiVar = zzaipVar.zzc;
                        zzaeiVar.zzl(j13);
                        long max = Math.max(j12, j13);
                        zzz zzzVar = zzaiwVar.zzg;
                        if ("audio/true-hd".equals(zzzVar.zzo)) {
                            i11 = zzaizVar.zze * 16;
                        } else {
                            i11 = zzaizVar.zze + 30;
                        }
                        zzx zzb3 = zzzVar.zzb();
                        zzb3.zzT(i11);
                        if (i20 == 2) {
                            int i21 = zzzVar.zzf;
                            if ((i14 & 8) != 0) {
                                if (i17 == -1) {
                                    i13 = 1;
                                } else {
                                    i13 = 2;
                                }
                                i21 |= i13;
                            }
                            if (zzzVar.zzx == -1.0f && j13 > 0) {
                                zzb3.zzK(i18 / (((float) j13) / 1000000.0f));
                            }
                            zzb3.zzab(i21);
                            i20 = 2;
                        }
                        if (i20 == 1 && zzadqVar3.zza()) {
                            zzadqVar = zzadqVar3;
                            zzb3.zzI(zzadqVar.zza);
                            zzb3.zzJ(zzadqVar.zzb);
                        } else {
                            zzadqVar = zzadqVar3;
                        }
                        List list2 = this.zzi;
                        zzav[] zzavVarArr = new zzav[3];
                        if (list2.isEmpty()) {
                            i12 = 0;
                            zzavVar3 = null;
                        } else {
                            zzavVar3 = new zzav(list2);
                            i12 = 0;
                        }
                        zzavVarArr[i12] = zzavVar3;
                        zzavVarArr[1] = zzavVar2;
                        zzavVarArr[2] = zzavVar4;
                        zzav zzavVar5 = new zzav(-9223372036854775807L, new zzau[i12]);
                        if (zzavVar != null) {
                            for (int i22 = 0; i22 < zzavVar.zza(); i22++) {
                                zzau zzb4 = zzavVar.zzb(i22);
                                if (zzb4 instanceof zzew) {
                                    zzew zzewVar = (zzew) zzb4;
                                    if (zzewVar.zza.equals("com.android.capture.fps")) {
                                        if (i20 == 2) {
                                            zzavVar5 = zzavVar5.zzc(zzewVar);
                                        }
                                    } else {
                                        zzavVar5 = zzavVar5.zzc(zzewVar);
                                    }
                                }
                            }
                        }
                        for (int i23 = 0; i23 < 3; i23++) {
                            zzavVar5 = zzavVar5.zzd(zzavVarArr[i23]);
                        }
                        if (zzavVar5.zza() > 0) {
                            zzb3.zzW(zzavVar5);
                        }
                        zzb3.zzE(zza2);
                        zzaeiVar.zzm(zzb3.zzaj());
                        if (i20 == 2 && i17 == -1) {
                            i17 = arrayList3.size();
                        }
                        arrayList = arrayList3;
                        arrayList.add(zzaipVar);
                        j12 = max;
                    }
                    i15++;
                    zzadqVar3 = zzadqVar;
                    arrayList3 = arrayList;
                    zzf = list;
                    i16 = i10;
                }
                this.zzz = i17;
                this.zzA = j12;
                zzaip[] zzaipVarArr = (zzaip[]) arrayList3.toArray(new zzaip[0]);
                this.zzx = zzaipVarArr;
                int length = zzaipVarArr.length;
                long[][] jArr = new long[length];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i24 = 0; i24 < zzaipVarArr.length; i24++) {
                    jArr[i24] = new long[zzaipVarArr[i24].zzb.zzb];
                    jArr2[i24] = zzaipVarArr[i24].zzb.zzf[0];
                }
                int i25 = 0;
                while (i25 < zzaipVarArr.length) {
                    long j14 = Long.MAX_VALUE;
                    int i26 = -1;
                    for (int i27 = 0; i27 < zzaipVarArr.length; i27++) {
                        if (!zArr[i27]) {
                            long j15 = jArr2[i27];
                            if (j15 <= j14) {
                                i26 = i27;
                                j14 = j15;
                            }
                        }
                    }
                    int i28 = iArr[i26];
                    long[] jArr3 = jArr[i26];
                    jArr3[i28] = j11;
                    zzaiz zzaizVar2 = zzaipVarArr[i26].zzb;
                    j11 += zzaizVar2.zzd[i28];
                    int i29 = i28 + 1;
                    iArr[i26] = i29;
                    if (i29 < jArr3.length) {
                        jArr2[i26] = zzaizVar2.zzf[i29];
                    } else {
                        zArr[i26] = true;
                        i25++;
                    }
                }
                this.zzy = jArr;
                this.zzw.zzG();
                this.zzw.zzP(this);
                arrayDeque.clear();
                this.zzk = 2;
            } else if (!arrayDeque.isEmpty()) {
                ((zzex) arrayDeque.peek()).zzc(zzexVar);
            }
        }
        if (this.zzk != 2) {
            zzm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaeb
    public final long zza() {
        return this.zzA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x042d, code lost:
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0152  */
    @Override // com.google.android.gms.internal.ads.zzadc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(com.google.android.gms.internal.ads.zzadd r31, com.google.android.gms.internal.ads.zzady r32) {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaiq.zzb(com.google.android.gms.internal.ads.zzadd, com.google.android.gms.internal.ads.zzady):int");
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final /* synthetic */ List zzd() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final void zze(zzadf zzadfVar) {
        if ((this.zzb & 16) == 0) {
            zzadfVar = new zzakb(zzadfVar, this.zza);
        }
        this.zzw = zzadfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final void zzf(long j10, long j11) {
        zzaip[] zzaipVarArr;
        this.zzg.clear();
        this.zzn = 0;
        this.zzp = -1;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = false;
        if (j10 == 0) {
            if (this.zzk != 3) {
                zzm();
                return;
            }
            this.zzh.zzb();
            this.zzi.clear();
            return;
        }
        for (zzaip zzaipVar : this.zzx) {
            zzaiz zzaizVar = zzaipVar.zzb;
            int zza = zzaizVar.zza(j11);
            if (zza == -1) {
                zza = zzaizVar.zzb(j11);
            }
            zzaipVar.zze = zza;
            zzaej zzaejVar = zzaipVar.zzd;
            if (zzaejVar != null) {
                zzaejVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaeb
    public final zzadz zzg(long j10) {
        long j11;
        long j12;
        long j13;
        long j14;
        int zzb;
        long j15 = j10;
        zzaip[] zzaipVarArr = this.zzx;
        if (zzaipVarArr.length == 0) {
            zzaec zzaecVar = zzaec.zza;
            return new zzadz(zzaecVar, zzaecVar);
        }
        int i10 = this.zzz;
        if (i10 != -1) {
            zzaiz zzaizVar = zzaipVarArr[i10].zzb;
            int zzk = zzk(zzaizVar, j15);
            if (zzk == -1) {
                zzaec zzaecVar2 = zzaec.zza;
                return new zzadz(zzaecVar2, zzaecVar2);
            }
            long[] jArr = zzaizVar.zzf;
            long j16 = jArr[zzk];
            long[] jArr2 = zzaizVar.zzc;
            j11 = jArr2[zzk];
            if (j16 < j15 && zzk < zzaizVar.zzb - 1 && (zzb = zzaizVar.zzb(j15)) != -1 && zzb != zzk) {
                j14 = jArr[zzb];
                j13 = jArr2[zzb];
            } else {
                j14 = -9223372036854775807L;
                j13 = -1;
            }
            j12 = j14;
            j15 = j16;
        } else {
            j11 = Long.MAX_VALUE;
            j12 = -9223372036854775807L;
            j13 = -1;
        }
        int i11 = 0;
        while (true) {
            zzaip[] zzaipVarArr2 = this.zzx;
            if (i11 >= zzaipVarArr2.length) {
                break;
            }
            if (i11 != this.zzz) {
                zzaiz zzaizVar2 = zzaipVarArr2[i11].zzb;
                long zzl = zzl(zzaizVar2, j15, j11);
                if (j12 != -9223372036854775807L) {
                    j13 = zzl(zzaizVar2, j12, j13);
                }
                j11 = zzl;
            }
            i11++;
        }
        zzaec zzaecVar3 = new zzaec(j15, j11);
        if (j12 == -9223372036854775807L) {
            return new zzadz(zzaecVar3, zzaecVar3);
        }
        return new zzadz(zzaecVar3, new zzaec(j12, j13));
    }

    @Override // com.google.android.gms.internal.ads.zzaeb
    public final boolean zzh() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final boolean zzi(zzadd zzaddVar) {
        boolean z10;
        zzfww zzn;
        if ((this.zzb & 2) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzaef zzb = zzaiv.zzb(zzaddVar, z10);
        if (zzb != null) {
            zzn = zzfww.zzo(zzb);
        } else {
            zzn = zzfww.zzn();
        }
        this.zzj = zzn;
        if (zzb == null) {
            return true;
        }
        return false;
    }

    public zzaiq(zzajy zzajyVar, int i10) {
        this.zza = zzajyVar;
        this.zzb = i10;
        this.zzj = zzfww.zzn();
        this.zzk = (i10 & 4) != 0 ? 3 : 0;
        this.zzh = new zzaiu();
        this.zzi = new ArrayList();
        this.zzf = new zzek(16);
        this.zzg = new ArrayDeque();
        this.zzc = new zzek(zzfq.zza);
        this.zzd = new zzek(6);
        this.zze = new zzek();
        this.zzp = -1;
        this.zzw = zzadf.zza;
        this.zzx = new zzaip[0];
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final /* synthetic */ zzadc zzc() {
        return this;
    }
}
