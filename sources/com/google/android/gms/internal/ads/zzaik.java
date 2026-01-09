package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzaik implements zzadc {
    private static final byte[] zza = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final zzz zzb;
    private long zzA;
    private zzaij zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private boolean zzF;
    private boolean zzG;
    private zzadf zzH;
    private zzaei[] zzI;
    private zzaei[] zzJ;
    private boolean zzK;
    private final zzajy zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzek zzg;
    private final zzek zzh;
    private final zzek zzi;
    private final byte[] zzj;
    private final zzek zzk;
    private final zzafz zzl;
    private final zzek zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzfu zzp;
    private zzfww zzq;
    private int zzr;
    private int zzs;
    private long zzt;
    private int zzu;
    private zzek zzv;
    private long zzw;
    private int zzx;
    private long zzy;
    private long zzz;

    static {
        zzx zzxVar = new zzx();
        zzxVar.zzad("application/x-emsg");
        zzb = zzxVar.zzaj();
    }

    @Deprecated
    public zzaik() {
        this(zzajy.zza, 32, null, null, zzfww.zzn(), null);
    }

    private static int zzg(int i10) {
        if (i10 >= 0) {
            return i10;
        }
        throw zzaz.zza("Unexpected negative value: " + i10, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.gms.internal.ads.zzs zzh(java.util.List r18) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaik.zzh(java.util.List):com.google.android.gms.internal.ads.zzs");
    }

    private final void zzj() {
        this.zzr = 0;
        this.zzu = 0;
    }

    private static void zzk(zzek zzekVar, int i10, zzaiy zzaiyVar) {
        boolean z10;
        zzekVar.zzL(i10 + 8);
        int zzg = zzekVar.zzg();
        int i11 = zzaie.zza;
        int i12 = zzg & 16777215;
        if ((i12 & 1) == 0) {
            if ((i12 & 2) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            int zzp = zzekVar.zzp();
            if (zzp == 0) {
                Arrays.fill(zzaiyVar.zzl, 0, zzaiyVar.zze, false);
                return;
            }
            int i13 = zzaiyVar.zze;
            if (zzp == i13) {
                Arrays.fill(zzaiyVar.zzl, 0, zzp, z10);
                zzaiyVar.zza(zzekVar.zza());
                zzek zzekVar2 = zzaiyVar.zzn;
                zzekVar.zzH(zzekVar2.zzN(), 0, zzekVar2.zzd());
                zzekVar2.zzL(0);
                zzaiyVar.zzo = false;
                return;
            }
            throw zzaz.zza("Senc sample count " + zzp + " is different from fragment sample count" + i13, null);
        }
        throw zzaz.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:484:0x033e, code lost:
        if ((com.google.android.gms.internal.ads.zzeu.zzu(r36, 1000000, r9.zzd, java.math.RoundingMode.DOWN) + com.google.android.gms.internal.ads.zzeu.zzu(r0[0], 1000000, r9.zzc, java.math.RoundingMode.DOWN)) < r9.zze) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:659:0x06fe, code lost:
        zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:660:0x0701, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0370  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzl(long r53) {
        /*
            Method dump skipped, instructions count: 1794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaik.zzl(long):void");
    }

    private static final zzaif zzm(SparseArray sparseArray, int i10) {
        if (sparseArray.size() == 1) {
            return (zzaif) sparseArray.valueAt(0);
        }
        zzaif zzaifVar = (zzaif) sparseArray.get(i10);
        zzaifVar.getClass();
        return zzaifVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:476:0x0095, code lost:
        r6 = "video/avc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x009c, code lost:
        if (r36.zzr != 3) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x009e, code lost:
        r36.zzC = r2.zzb();
        r3 = r2.zzd.zza.zzg.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x00b0, code lost:
        if (java.util.Objects.equals(r3, "video/avc") != false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x00b2, code lost:
        java.util.Objects.equals(r3, "video/hevc");
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x00b5, code lost:
        r36.zzF = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x00bb, code lost:
        if (r2.zzf >= r2.zzi) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x00bd, code lost:
        r37.zzk(r36.zzC);
        r1 = r2.zzf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x00c6, code lost:
        if (r1 != null) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x00c9, code lost:
        r3 = r2.zzb;
        r5 = r3.zzn;
        r1 = r1.zzd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x00cf, code lost:
        if (r1 == 0) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x00d1, code lost:
        r5.zzM(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x00da, code lost:
        if (r3.zzb(r2.zzf) == false) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x00dc, code lost:
        r5.zzM(r5.zzq() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x00e8, code lost:
        if (r2.zzl() != false) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x00ea, code lost:
        r36.zzB = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x00ec, code lost:
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x00f5, code lost:
        if (r2.zzd.zza.zzh != 1) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x00f7, code lost:
        r36.zzC -= 8;
        r37.zzk(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x010e, code lost:
        if ("audio/ac4".equals(r2.zzd.zza.zzg.zzo) == false) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x0110, code lost:
        r36.zzD = r2.zzc(r36.zzC, 7);
        r3 = r36.zzC;
        r11 = r36.zzk;
        com.google.android.gms.internal.ads.zzacf.zzc(r3, r11);
        r2.zza.zzr(r11, 7);
        r3 = r36.zzD + 7;
        r36.zzD = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x012b, code lost:
        r3 = r2.zzc(r36.zzC, 0);
        r36.zzD = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0133, code lost:
        r36.zzC += r3;
        r36.zzr = 4;
        r36.zzE = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x013d, code lost:
        r3 = r2.zzd.zza;
        r7 = r2.zza;
        r11 = r2.zze();
        r14 = r3.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x0149, code lost:
        if (r14 != 0) goto L367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x014b, code lost:
        r3 = r36.zzD;
        r4 = r36.zzC;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x014f, code lost:
        if (r3 >= r4) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x0151, code lost:
        r36.zzD += r7.zzf(r37, r4 - r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x015c, code lost:
        r15 = r36.zzh;
        r13 = r15.zzN();
        r13[0] = 0;
        r13[1] = 0;
        r13[2] = 0;
        r8 = 4 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x0170, code lost:
        if (r36.zzD >= r36.zzC) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x0172, code lost:
        r4 = r36.zzE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x0174, code lost:
        if (r4 != 0) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x0179, code lost:
        if (r36.zzJ.length > 0) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x017d, code lost:
        if (r36.zzF != false) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0180, code lost:
        r4 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x0182, code lost:
        r4 = com.google.android.gms.internal.ads.zzfq.zzb(r3.zzg);
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x0191, code lost:
        if ((r14 + r4) <= (r36.zzC - r36.zzD)) goto L415;
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0193, code lost:
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x0195, code lost:
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x0197, code lost:
        r37.zzi(r13, r8, r14 + r4);
        r15.zzL(0);
        r10 = r15.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x01a4, code lost:
        if (r10 < 0) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x01a6, code lost:
        r36.zzE = r10 - r4;
        r10 = r36.zzg;
        r10.zzL(0);
        r7.zzr(r10, 4);
        r36.zzD += 4;
        r36.zzC += r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x01bf, code lost:
        if (r36.zzJ.length <= 0) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x01c1, code lost:
        if (r4 <= 0) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x01c3, code lost:
        r10 = r3.zzg;
        r20 = r13[4];
        r9 = com.google.android.gms.internal.ads.zzfq.zza;
        r9 = r10.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x01cf, code lost:
        if (java.util.Objects.equals(r9, r6) != false) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x01d1, code lost:
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x01d9, code lost:
        if (com.google.android.gms.internal.ads.zzay.zzg(r10.zzk, r6) == false) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x01dc, code lost:
        r22 = r6;
        r6 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x01e0, code lost:
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x01e2, code lost:
        r22 = r6;
        r6 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x01e7, code lost:
        if ((r20 & 31) == 6) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x01ed, code lost:
        if (java.util.Objects.equals(r9, "video/hevc") != false) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x01f5, code lost:
        if (com.google.android.gms.internal.ads.zzay.zzg(r10.zzk, "video/hevc") == false) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x01fd, code lost:
        if (((r20 & 126) >> 1) != 39) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x01ff, code lost:
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:545:0x0201, code lost:
        r22 = r6;
        r21 = r8;
        r6 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x0206, code lost:
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:547:0x0207, code lost:
        r36.zzG = r8;
        r7.zzr(r15, r4);
        r36.zzD += r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x0211, code lost:
        if (r4 <= 0) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x0215, code lost:
        if (r36.zzF != false) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x021e, code lost:
        if (com.google.android.gms.internal.ads.zzfq.zzj(r13, 4, r4, r3.zzg) == false) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x0220, code lost:
        r36.zzF = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:554:0x0223, code lost:
        r8 = r21;
        r6 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:556:0x0231, code lost:
        throw com.google.android.gms.internal.ads.zzaz.zza("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x0232, code lost:
        r22 = r6;
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x0239, code lost:
        if (r36.zzG == false) goto L431;
     */
    /* JADX WARN: Code restructure failed: missing block: B:559:0x023b, code lost:
        r8 = r36.zzi;
        r8.zzI(r4);
        r37.zzi(r8.zzN(), 0, r36.zzE);
        r7.zzr(r8, r36.zzE);
        r4 = r36.zzE;
        r6 = com.google.android.gms.internal.ads.zzfq.zzc(r8.zzN(), r8.zzd());
        r8.zzL(0);
        r8.zzK(r6);
        r6 = r3.zzg.zzq;
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x0268, code lost:
        if (r6 != (-1)) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x026a, code lost:
        r6 = r36.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0270, code lost:
        if (r6.zza() == 0) goto L423;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x0272, code lost:
        r6.zze(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x0276, code lost:
        r9 = r36.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x027c, code lost:
        if (r9.zza() == r6) goto L423;
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x027e, code lost:
        r9.zze(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x0281, code lost:
        r6 = r36.zzp;
        r6.zzb(r11, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x028c, code lost:
        if ((r2.zza() & 4) == 0) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x028e, code lost:
        r6.zzd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x0292, code lost:
        r4 = r7.zzf(r37, r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x0297, code lost:
        r36.zzD += r4;
        r36.zzE -= r4;
        r8 = r21;
        r6 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x02a6, code lost:
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x02a9, code lost:
        r1 = r2.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x02af, code lost:
        if (r36.zzF != false) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x02b1, code lost:
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x02b4, code lost:
        r22 = r1;
        r1 = r2.zzf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x02ba, code lost:
        if (r1 == null) goto L366;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x02bc, code lost:
        r25 = r1.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x02c1, code lost:
        r25 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x02c3, code lost:
        r7.zzt(r11, r22, r36.zzC, 0, r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x02d0, code lost:
        r1 = r36.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x02d6, code lost:
        if (r1.isEmpty() != false) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:583:0x02d8, code lost:
        r1 = (com.google.android.gms.internal.ads.zzaii) r1.removeFirst();
        r3 = r36.zzx;
        r13 = r1.zzc;
        r36.zzx = r3 - r13;
        r3 = r1.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x02e9, code lost:
        if (r1.zzb == false) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x02eb, code lost:
        r3 = r3 + r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x02ec, code lost:
        r14 = r3;
        r1 = r36.zzI;
        r3 = r1.length;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x02f1, code lost:
        if (r10 >= r3) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x02f3, code lost:
        r1[r10].zzt(r14, 1, r13, r36.zzx, null);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x030a, code lost:
        if (r2.zzl() != false) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:591:0x030c, code lost:
        r36.zzB = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:592:0x030f, code lost:
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:593:0x0310, code lost:
        r36.zzr = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x0313, code lost:
        return 0;
     */
    @Override // com.google.android.gms.internal.ads.zzadc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(com.google.android.gms.internal.ads.zzadd r37, com.google.android.gms.internal.ads.zzady r38) {
        /*
            Method dump skipped, instructions count: 1959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaik.zzb(com.google.android.gms.internal.ads.zzadd, com.google.android.gms.internal.ads.zzady):int");
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final /* synthetic */ List zzd() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final void zze(zzadf zzadfVar) {
        int i10;
        int i11 = this.zzd;
        if ((i11 & 32) == 0) {
            zzadfVar = new zzakb(zzadfVar, this.zzc);
        }
        this.zzH = zzadfVar;
        zzj();
        zzaei[] zzaeiVarArr = new zzaei[2];
        this.zzI = zzaeiVarArr;
        int i12 = 100;
        int i13 = 0;
        if ((i11 & 4) != 0) {
            zzaeiVarArr[0] = this.zzH.zzw(100, 5);
            i10 = 1;
            i12 = 101;
        } else {
            i10 = 0;
        }
        zzaei[] zzaeiVarArr2 = (zzaei[]) zzeu.zzQ(this.zzI, i10);
        this.zzI = zzaeiVarArr2;
        for (zzaei zzaeiVar : zzaeiVarArr2) {
            zzaeiVar.zzm(zzb);
        }
        List list = this.zze;
        this.zzJ = new zzaei[list.size()];
        while (i13 < this.zzJ.length) {
            zzaei zzw = this.zzH.zzw(i12, 3);
            zzw.zzm((zzz) list.get(i13));
            this.zzJ[i13] = zzw;
            i13++;
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final void zzf(long j10, long j11) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((zzaij) sparseArray.valueAt(i10)).zzi();
        }
        this.zzo.clear();
        this.zzx = 0;
        this.zzp.zzc();
        this.zzy = j11;
        this.zzn.clear();
        zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final boolean zzi(zzadd zzaddVar) {
        zzfww zzn;
        zzaef zza2 = zzaiv.zza(zzaddVar);
        if (zza2 != null) {
            zzn = zzfww.zzo(zza2);
        } else {
            zzn = zzfww.zzn();
        }
        this.zzq = zzn;
        if (zza2 == null) {
            return true;
        }
        return false;
    }

    public zzaik(zzajy zzajyVar, int i10, zzer zzerVar, zzaiw zzaiwVar, List list, zzaei zzaeiVar) {
        this.zzc = zzajyVar;
        this.zzd = i10;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzafz();
        this.zzm = new zzek(16);
        this.zzg = new zzek(zzfq.zza);
        this.zzh = new zzek(6);
        this.zzi = new zzek();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzek(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzq = zzfww.zzn();
        this.zzz = -9223372036854775807L;
        this.zzy = -9223372036854775807L;
        this.zzA = -9223372036854775807L;
        this.zzH = zzadf.zza;
        this.zzI = new zzaei[0];
        this.zzJ = new zzaei[0];
        this.zzp = new zzfu(new zzaih(this));
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final /* synthetic */ zzadc zzc() {
        return this;
    }
}
