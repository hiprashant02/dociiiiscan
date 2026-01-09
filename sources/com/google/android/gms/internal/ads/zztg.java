package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zztg extends zzhx {
    private static final byte[] zzb = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private zzsz zzA;
    private int zzB;
    private boolean zzC;
    private boolean zzD;
    private boolean zzE;
    private boolean zzF;
    private boolean zzG;
    private long zzH;
    private long zzI;
    private int zzJ;
    private int zzK;
    private ByteBuffer zzL;
    private boolean zzM;
    private boolean zzN;
    private boolean zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private int zzS;
    private int zzT;
    private int zzU;
    private boolean zzV;
    private boolean zzW;
    private boolean zzX;
    private long zzY;
    private long zzZ;
    protected zzhy zza;
    private boolean zzaa;
    private boolean zzab;
    private boolean zzac;
    private zzte zzad;
    private long zzae;
    private boolean zzaf;
    private boolean zzag;
    private zzrz zzah;
    private zzrz zzai;
    private final zzsu zzc;
    private final zzti zzd;
    private final float zze;
    private final zzhn zzf;
    private final zzhn zzg;
    private final zzhn zzh;
    private final zzsn zzi;
    private final MediaCodec.BufferInfo zzj;
    private final ArrayDeque zzk;
    private final zzrm zzl;
    private zzz zzm;
    private zzz zzn;
    private zzlt zzo;
    private MediaCrypto zzp;
    private long zzq;
    private float zzr;
    private float zzs;
    private zzsw zzt;
    private zzz zzu;
    private MediaFormat zzv;
    private boolean zzw;
    private float zzx;
    private ArrayDeque zzy;
    private zztc zzz;

    public zztg(int i10, zzsu zzsuVar, zzti zztiVar, boolean z10, float f10) {
        super(i10);
        this.zzc = zzsuVar;
        zztiVar.getClass();
        this.zzd = zztiVar;
        this.zze = f10;
        this.zzf = new zzhn(0, 0);
        this.zzg = new zzhn(0, 0);
        this.zzh = new zzhn(2, 0);
        zzsn zzsnVar = new zzsn();
        this.zzi = zzsnVar;
        this.zzj = new MediaCodec.BufferInfo();
        this.zzr = 1.0f;
        this.zzs = 1.0f;
        this.zzq = -9223372036854775807L;
        this.zzk = new ArrayDeque();
        this.zzad = zzte.zza;
        zzsnVar.zzj(0);
        zzsnVar.zzc.order(ByteOrder.nativeOrder());
        this.zzl = new zzrm();
        this.zzx = -1.0f;
        this.zzB = 0;
        this.zzS = 0;
        this.zzJ = -1;
        this.zzK = -1;
        this.zzI = -9223372036854775807L;
        this.zzY = -9223372036854775807L;
        this.zzZ = -9223372036854775807L;
        this.zzae = -9223372036854775807L;
        this.zzH = -9223372036854775807L;
        this.zzT = 0;
        this.zzU = 0;
        this.zza = new zzhy();
    }

    public static boolean zzaQ(zzz zzzVar) {
        if (zzzVar.zzL != 0) {
            return false;
        }
        return true;
    }

    private final void zzaR() {
        this.zzK = -1;
        this.zzL = null;
    }

    private final void zzaS(zzte zzteVar) {
        this.zzad = zzteVar;
        if (zzteVar.zzd != -9223372036854775807L) {
            this.zzaf = true;
        }
    }

    private final void zzaT() {
        zzrz zzrzVar = this.zzai;
        zzrzVar.getClass();
        this.zzah = zzrzVar;
        this.zzT = 0;
        this.zzU = 0;
    }

    private final boolean zzaU() {
        if (this.zzV) {
            this.zzT = 1;
            if (this.zzD) {
                this.zzU = 3;
                return false;
            }
            this.zzU = 2;
        } else {
            zzaT();
        }
        return true;
    }

    private final boolean zzaV() {
        if (this.zzK >= 0) {
            return true;
        }
        return false;
    }

    private final boolean zzaW(long j10, long j11) {
        if (j11 >= j10) {
            return false;
        }
        zzz zzzVar = this.zzn;
        if (zzzVar == null || !Objects.equals(zzzVar.zzo, "audio/opus")) {
            return true;
        }
        if (zzadx.zzf(j10, j11)) {
            return false;
        }
        return true;
    }

    private final boolean zzaX(int i10) {
        zzkp zzk = zzk();
        zzhn zzhnVar = this.zzf;
        zzhnVar.zzb();
        int zzcU = zzcU(zzk, zzhnVar, i10 | 4);
        if (zzcU == -5) {
            zzac(zzk);
            return true;
        } else if (zzcU == -4 && zzhnVar.zzf()) {
            this.zzaa = true;
            zzai();
            return false;
        } else {
            return false;
        }
    }

    private final boolean zzaY(long j10) {
        if (this.zzq != -9223372036854775807L && zzi().zzb() - j10 >= this.zzq) {
            return false;
        }
        return true;
    }

    private final boolean zzaZ(zzz zzzVar) {
        int i10 = zzeu.zza;
        if (this.zzt != null && this.zzU != 3 && zzcT() != 0) {
            float f10 = this.zzs;
            zzzVar.getClass();
            float zzZ = zzZ(f10, zzzVar, zzT());
            float f11 = this.zzx;
            if (f11 != zzZ) {
                if (zzZ == -1.0f) {
                    zzae();
                    return false;
                } else if (f11 != -1.0f || zzZ > this.zze) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", zzZ);
                    zzsw zzswVar = this.zzt;
                    zzswVar.getClass();
                    zzswVar.zzq(bundle);
                    this.zzx = zzZ;
                }
            }
        }
        return true;
    }

    private final void zzad() {
        this.zzQ = false;
        this.zzi.zzb();
        this.zzh.zzb();
        this.zzP = false;
        this.zzO = false;
        this.zzl.zzb();
    }

    private final void zzae() {
        if (this.zzV) {
            this.zzT = 1;
            this.zzU = 3;
            return;
        }
        zzaG();
        zzaD();
    }

    private final void zzah() {
        try {
            zzsw zzswVar = this.zzt;
            zzdc.zzb(zzswVar);
            zzswVar.zzj();
        } finally {
            zzaH();
        }
    }

    private final void zzai() {
        int i10 = this.zzU;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    this.zzab = true;
                    zzaq();
                    return;
                }
                zzaG();
                zzaD();
                return;
            }
            zzah();
            zzaT();
            return;
        }
        zzah();
    }

    private final void zzao() {
        this.zzJ = -1;
        this.zzg.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhx
    public void zzC() {
        try {
            zzad();
            zzaG();
        } finally {
            this.zzai = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x003d, code lost:
        if (r7 >= r5) goto L17;
     */
    @Override // com.google.android.gms.internal.ads.zzhx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void zzF(com.google.android.gms.internal.ads.zzz[] r13, long r14, long r16, com.google.android.gms.internal.ads.zzuy r18) {
        /*
            r12 = this;
            r0 = r12
            com.google.android.gms.internal.ads.zzte r1 = r0.zzad
            long r1 = r1.zzd
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L27
            com.google.android.gms.internal.ads.zzte r1 = new com.google.android.gms.internal.ads.zzte
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.zzaS(r1)
            boolean r1 = r0.zzag
            if (r1 == 0) goto L5b
            r12.zzap()
            return
        L27:
            java.util.ArrayDeque r1 = r0.zzk
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L5c
            long r5 = r0.zzY
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L3f
            long r7 = r0.zzae
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 == 0) goto L5c
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 < 0) goto L5c
        L3f:
            com.google.android.gms.internal.ads.zzte r1 = new com.google.android.gms.internal.ads.zzte
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.zzaS(r1)
            com.google.android.gms.internal.ads.zzte r1 = r0.zzad
            long r1 = r1.zzd
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L5b
            r12.zzap()
        L5b:
            return
        L5c:
            com.google.android.gms.internal.ads.zzte r9 = new com.google.android.gms.internal.ads.zzte
            long r3 = r0.zzY
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztg.zzF(com.google.android.gms.internal.ads.zzz[], long, long, com.google.android.gms.internal.ads.zzuy):void");
    }

    @Override // com.google.android.gms.internal.ads.zzhx, com.google.android.gms.internal.ads.zzlu
    public void zzM(float f10, float f11) {
        this.zzr = f10;
        this.zzs = f11;
        zzaZ(this.zzu);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:23|24|25|(4:(2:27|(2:29|(9:31|32|33|(1:216)(1:39)|40|41|42|(1:44)(0)|45)(5:217|218|(1:224)|225|(1:229)(0)))(2:231|(6:233|40|41|42|(0)(0)|45)(2:234|(12:240|(1:242)|243|(1:245)(1:268)|246|(1:267)(1:250)|251|(1:257)|(1:259)(2:263|(1:265))|260|261|262)(2:238|239))))|273|274|(9:276|277|278|279|280|(1:282)(1:295)|(1:288)|289|(2:292|293)(5:291|41|42|(0)(0)|45))(2:301|302))|269|270|271|272) */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x00a5, code lost:
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x00a6, code lost:
        r15.zzab = true;
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:634:0x0295, code lost:
        r1 = r9;
        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:669:0x0318, code lost:
        if (r15.zzn != null) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:725:0x03e3, code lost:
        if (r4.zzG != false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:726:0x03e5, code lost:
        r4.zzW = true;
        r5.zzk(r4.zzJ, 0, 0, 0, 4);
        zzao();
     */
    /* JADX WARN: Code restructure failed: missing block: B:727:0x03f4, code lost:
        r4.zzT = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:728:0x03f6, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:827:0x058f, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:828:0x0590, code lost:
        r3 = r13;
        r4 = r15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:698:0x039a A[LOOP:0: B:604:0x022a->B:698:0x039a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:848:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:854:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:859:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:863:0x05f9  */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v72 */
    /* JADX WARN: Type inference failed for: r3v73 */
    @Override // com.google.android.gms.internal.ads.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void zzV(long r28, long r30) {
        /*
            Method dump skipped, instructions count: 1558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztg.zzV(long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzlu
    public boolean zzW() {
        return this.zzab;
    }

    @Override // com.google.android.gms.internal.ads.zzlu
    public boolean zzX() {
        if (this.zzm == null) {
            return false;
        }
        if (zzS() || zzaV()) {
            return true;
        }
        if (this.zzI == -9223372036854775807L || zzi().zzb() >= this.zzI) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzlx
    public final int zzY(zzz zzzVar) {
        try {
            return zzaa(this.zzd, zzzVar);
        } catch (zztn e10) {
            throw zzcW(e10, zzzVar, false, IronSourceConstants.NT_INSTANCE_LOAD);
        }
    }

    protected float zzZ(float f10, zzz zzzVar, zzz[] zzzVarArr) {
        throw null;
    }

    protected zzsy zzaA(Throwable th2, zzsz zzszVar) {
        return new zzsy(th2, zzszVar);
    }

    public final zzsz zzaB() {
        return this.zzA;
    }

    public final void zzaC() {
        this.zzag = true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(42:41|42|43|44|(1:46)|47|(2:49|(1:51))|52|53|54|(51:162|163|164|165|166|167|168|(3:170|171|172)(1:374)|173|174|175|(1:177)|178|(1:180)|181|(6:333|334|335|(7:339|(1:341)(2:345|(1:347)(2:348|(1:350)(2:351|(1:353)(2:354|(1:356)(3:357|358|344)))))|342|343|344|336|337)|359|360)(1:183)|184|185|186|(1:190)|191|192|193|194|(5:202|203|204|205|206)|210|(1:216)|217|(1:219)|220|(1:222)|223|(1:225)|226|(1:228)|229|(1:231)|232|233|(1:235)|236|(5:238|(1:240)|241|(1:243)|244)|245|(33:247|(1:249)|250|(1:252)|253|(1:255)|256|(1:258)|259|(1:261)|262|(1:264)|265|(1:267)|268|(1:270)|271|(1:273)|274|(1:276)|277|(1:279)|280|(1:282)|283|(1:285)|286|(1:288)|289|(1:291)|292|(1:294)|295)|296|(3:298|(2:300|(2:302|(2:304|(2:306|(1:308)(3:310|311|313))(1:314))(1:315))(1:316))(1:317)|309)|318|319|320|321|322)(1:56)|57|58|59|(2:63|(22:71|72|(1:141)(1:76)|77|(1:140)(1:81)|82|(16:84|(1:86)|87|88|89|90|(1:92)|93|94|95|96|97|98|99|101|102)|(14:139|88|89|90|(0)|93|94|95|96|97|98|99|101|102)|87|88|89|90|(0)|93|94|95|96|97|98|99|101|102))|142|(2:148|(25:156|72|(1:74)|141|77|(1:79)|140|82|(0)|(6:120|122|124|126|128|130)|132|139|88|89|90|(0)|93|94|95|96|97|98|99|101|102))|157|72|(0)|141|77|(0)|140|82|(0)|(0)|132|139|88|89|90|(0)|93|94|95|96|97|98|99|101|102) */
    /* JADX WARN: Code restructure failed: missing block: B:769:0x0587, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:770:0x0588, code lost:
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:777:0x059c, code lost:
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:722:0x04d8 A[Catch: Exception -> 0x058a, TryCatch #3 {Exception -> 0x058a, blocks: (B:691:0x0461, B:693:0x046d, B:695:0x0475, B:697:0x047f, B:699:0x0487, B:701:0x048f, B:720:0x04d2, B:722:0x04d8, B:726:0x04e3, B:728:0x04e9, B:732:0x04f4, B:734:0x04fa, B:759:0x0551, B:761:0x0558, B:763:0x055f, B:764:0x056c, B:739:0x0507, B:741:0x050f, B:743:0x0517, B:745:0x051f, B:747:0x0527, B:749:0x052f, B:751:0x0537, B:753:0x0541, B:755:0x054b, B:706:0x049d, B:708:0x04a5, B:710:0x04ad, B:712:0x04b7, B:714:0x04bf, B:716:0x04c7), top: B:810:0x0461 }] */
    /* JADX WARN: Removed duplicated region for block: B:728:0x04e9 A[Catch: Exception -> 0x058a, TryCatch #3 {Exception -> 0x058a, blocks: (B:691:0x0461, B:693:0x046d, B:695:0x0475, B:697:0x047f, B:699:0x0487, B:701:0x048f, B:720:0x04d2, B:722:0x04d8, B:726:0x04e3, B:728:0x04e9, B:732:0x04f4, B:734:0x04fa, B:759:0x0551, B:761:0x0558, B:763:0x055f, B:764:0x056c, B:739:0x0507, B:741:0x050f, B:743:0x0517, B:745:0x051f, B:747:0x0527, B:749:0x052f, B:751:0x0537, B:753:0x0541, B:755:0x054b, B:706:0x049d, B:708:0x04a5, B:710:0x04ad, B:712:0x04b7, B:714:0x04bf, B:716:0x04c7), top: B:810:0x0461 }] */
    /* JADX WARN: Removed duplicated region for block: B:734:0x04fa A[Catch: Exception -> 0x058a, TryCatch #3 {Exception -> 0x058a, blocks: (B:691:0x0461, B:693:0x046d, B:695:0x0475, B:697:0x047f, B:699:0x0487, B:701:0x048f, B:720:0x04d2, B:722:0x04d8, B:726:0x04e3, B:728:0x04e9, B:732:0x04f4, B:734:0x04fa, B:759:0x0551, B:761:0x0558, B:763:0x055f, B:764:0x056c, B:739:0x0507, B:741:0x050f, B:743:0x0517, B:745:0x051f, B:747:0x0527, B:749:0x052f, B:751:0x0537, B:753:0x0541, B:755:0x054b, B:706:0x049d, B:708:0x04a5, B:710:0x04ad, B:712:0x04b7, B:714:0x04bf, B:716:0x04c7), top: B:810:0x0461 }] */
    /* JADX WARN: Removed duplicated region for block: B:739:0x0507 A[Catch: Exception -> 0x058a, TryCatch #3 {Exception -> 0x058a, blocks: (B:691:0x0461, B:693:0x046d, B:695:0x0475, B:697:0x047f, B:699:0x0487, B:701:0x048f, B:720:0x04d2, B:722:0x04d8, B:726:0x04e3, B:728:0x04e9, B:732:0x04f4, B:734:0x04fa, B:759:0x0551, B:761:0x0558, B:763:0x055f, B:764:0x056c, B:739:0x0507, B:741:0x050f, B:743:0x0517, B:745:0x051f, B:747:0x0527, B:749:0x052f, B:751:0x0537, B:753:0x0541, B:755:0x054b, B:706:0x049d, B:708:0x04a5, B:710:0x04ad, B:712:0x04b7, B:714:0x04bf, B:716:0x04c7), top: B:810:0x0461 }] */
    /* JADX WARN: Removed duplicated region for block: B:763:0x055f A[Catch: Exception -> 0x058a, TryCatch #3 {Exception -> 0x058a, blocks: (B:691:0x0461, B:693:0x046d, B:695:0x0475, B:697:0x047f, B:699:0x0487, B:701:0x048f, B:720:0x04d2, B:722:0x04d8, B:726:0x04e3, B:728:0x04e9, B:732:0x04f4, B:734:0x04fa, B:759:0x0551, B:761:0x0558, B:763:0x055f, B:764:0x056c, B:739:0x0507, B:741:0x050f, B:743:0x0517, B:745:0x051f, B:747:0x0527, B:749:0x052f, B:751:0x0537, B:753:0x0541, B:755:0x054b, B:706:0x049d, B:708:0x04a5, B:710:0x04ad, B:712:0x04b7, B:714:0x04bf, B:716:0x04c7), top: B:810:0x0461 }] */
    /* JADX WARN: Removed duplicated region for block: B:785:0x05c5 A[Catch: zztc -> 0x05f6, TryCatch #11 {zztc -> 0x05f6, blocks: (B:783:0x05a8, B:785:0x05c5, B:787:0x05ce, B:791:0x05df, B:792:0x05e1, B:786:0x05c8, B:793:0x05e2, B:795:0x05e8, B:796:0x05f5), top: B:824:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:786:0x05c8 A[Catch: zztc -> 0x05f6, TryCatch #11 {zztc -> 0x05f6, blocks: (B:783:0x05a8, B:785:0x05c5, B:787:0x05ce, B:791:0x05df, B:792:0x05e1, B:786:0x05c8, B:793:0x05e2, B:795:0x05e8, B:796:0x05f5), top: B:824:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:789:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x05df A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.media.MediaCrypto, com.google.android.gms.internal.ads.zztf] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzaD() {
        /*
            Method dump skipped, instructions count: 1542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztg.zzaD():void");
    }

    public void zzaE(long j10) {
        this.zzae = j10;
        while (true) {
            ArrayDeque arrayDeque = this.zzk;
            if (!arrayDeque.isEmpty() && j10 >= ((zzte) arrayDeque.peek()).zzb) {
                zzte zzteVar = (zzte) arrayDeque.poll();
                zzteVar.getClass();
                zzaS(zzteVar);
                zzap();
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.zzrz, android.media.MediaCrypto, com.google.android.gms.internal.ads.zzsw] */
    public final void zzaG() {
        try {
            zzsw zzswVar = this.zzt;
            if (zzswVar != null) {
                zzswVar.zzm();
                this.zza.zzb++;
                zzsz zzszVar = this.zzA;
                zzszVar.getClass();
                zzam(zzszVar.zza);
            }
        } finally {
            this.zzt = null;
            this.zzp = null;
            this.zzah = null;
            zzaI();
        }
    }

    public void zzaH() {
        zzao();
        zzaR();
        this.zzI = -9223372036854775807L;
        this.zzW = false;
        this.zzH = -9223372036854775807L;
        this.zzV = false;
        this.zzE = false;
        this.zzF = false;
        this.zzM = false;
        this.zzN = false;
        this.zzY = -9223372036854775807L;
        this.zzZ = -9223372036854775807L;
        this.zzae = -9223372036854775807L;
        this.zzT = 0;
        this.zzU = 0;
        this.zzS = this.zzR ? 1 : 0;
    }

    protected final void zzaI() {
        zzaH();
        this.zzy = null;
        this.zzA = null;
        this.zzu = null;
        this.zzv = null;
        this.zzw = false;
        this.zzX = false;
        this.zzx = -1.0f;
        this.zzB = 0;
        this.zzC = false;
        this.zzD = false;
        this.zzG = false;
        this.zzR = false;
        this.zzS = 0;
    }

    public final boolean zzaJ() {
        boolean zzaK = zzaK();
        if (zzaK) {
            zzaD();
        }
        return zzaK;
    }

    protected final boolean zzaK() {
        if (this.zzt == null) {
            return false;
        }
        int i10 = this.zzU;
        if (i10 != 3 && ((!this.zzC || this.zzX) && (!this.zzD || !this.zzW))) {
            if (i10 == 2) {
                int i11 = zzeu.zza;
                try {
                    zzaT();
                } catch (zzii e10) {
                    zzdx.zzg("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
                    zzaG();
                    return true;
                }
            }
            zzah();
            return false;
        }
        zzaG();
        return true;
    }

    public final boolean zzaL() {
        return this.zzO;
    }

    public final boolean zzaM(zzz zzzVar) {
        if (this.zzai == null && zzas(zzzVar)) {
            return true;
        }
        return false;
    }

    protected boolean zzaN(zzz zzzVar) {
        return true;
    }

    protected boolean zzaO(zzhn zzhnVar) {
        return false;
    }

    protected boolean zzaP(zzsz zzszVar) {
        return true;
    }

    protected abstract int zzaa(zzti zztiVar, zzz zzzVar);

    protected zzhz zzab(zzsz zzszVar, zzz zzzVar, zzz zzzVar2) {
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0077, code lost:
        if (zzaU() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x00a3, code lost:
        if (zzaU() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x00b6, code lost:
        if (zzaU() == false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.gms.internal.ads.zzhz zzac(com.google.android.gms.internal.ads.zzkp r13) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztg.zzac(com.google.android.gms.internal.ads.zzkp):com.google.android.gms.internal.ads.zzhz");
    }

    protected abstract zzst zzaf(zzsz zzszVar, zzz zzzVar, MediaCrypto mediaCrypto, float f10);

    protected abstract List zzag(zzti zztiVar, zzz zzzVar, boolean z10);

    protected void zzaj(zzhn zzhnVar) {
        throw null;
    }

    protected void zzak(Exception exc) {
        throw null;
    }

    protected void zzal(String str, zzst zzstVar, long j10, long j11) {
        throw null;
    }

    protected void zzam(String str) {
        throw null;
    }

    protected void zzan(zzz zzzVar, MediaFormat mediaFormat) {
        throw null;
    }

    protected void zzaq() {
        throw null;
    }

    protected abstract boolean zzar(long j10, long j11, zzsw zzswVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, zzz zzzVar);

    protected boolean zzas(zzz zzzVar) {
        return false;
    }

    public final float zzat() {
        return this.zzr;
    }

    protected int zzau(zzhn zzhnVar) {
        return 0;
    }

    public final long zzav() {
        return this.zzad.zzd;
    }

    public final long zzaw() {
        return this.zzad.zzc;
    }

    public final zzlt zzay() {
        return this.zzo;
    }

    public final zzsw zzaz() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.ads.zzhx, com.google.android.gms.internal.ads.zzlx
    public final int zze() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzhx, com.google.android.gms.internal.ads.zzlp
    public void zzu(int i10, Object obj) {
        if (i10 == 11) {
            zzlt zzltVar = (zzlt) obj;
            zzltVar.getClass();
            this.zzo = zzltVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhx
    public void zzx() {
        this.zzm = null;
        zzaS(zzte.zza);
        this.zzk.clear();
        zzaK();
    }

    @Override // com.google.android.gms.internal.ads.zzhx
    public void zzy(boolean z10, boolean z11) {
        this.zza = new zzhy();
    }

    @Override // com.google.android.gms.internal.ads.zzhx
    public void zzz(long j10, boolean z10) {
        this.zzaa = false;
        this.zzab = false;
        if (this.zzO) {
            this.zzi.zzb();
            this.zzh.zzb();
            this.zzP = false;
            this.zzl.zzb();
        } else {
            zzaJ();
        }
        zzeq zzeqVar = this.zzad.zze;
        if (zzeqVar.zza() > 0) {
            this.zzac = true;
        }
        zzeqVar.zze();
        this.zzk.clear();
    }

    protected void zzap() {
    }

    protected void zzaF(zzhn zzhnVar) {
    }
}
