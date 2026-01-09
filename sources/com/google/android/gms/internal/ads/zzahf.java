package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzahf implements zzadc {
    private static final byte[] zza = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] zzb;
    private static final byte[] zzc;
    private static final byte[] zzd;
    private static final UUID zze;
    private static final Map zzf;
    private long zzA;
    private boolean zzB;
    private zzahd zzC;
    private boolean zzD;
    private int zzE;
    private long zzF;
    private boolean zzG;
    private long zzH;
    private long zzI;
    private long zzJ;
    private zzdy zzK;
    private zzdy zzL;
    private boolean zzM;
    private boolean zzN;
    private int zzO;
    private long zzP;
    private long zzQ;
    private int zzR;
    private int zzS;
    private int[] zzT;
    private int zzU;
    private int zzV;
    private int zzW;
    private int zzX;
    private boolean zzY;
    private long zzZ;
    private int zzaa;
    private int zzab;
    private int zzac;
    private boolean zzad;
    private boolean zzae;
    private boolean zzaf;
    private int zzag;
    private byte zzah;
    private boolean zzai;
    private zzadf zzaj;
    private final zzaha zzak;
    private final zzahh zzg;
    private final SparseArray zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final zzajy zzk;
    private final zzek zzl;
    private final zzek zzm;
    private final zzek zzn;
    private final zzek zzo;
    private final zzek zzp;
    private final zzek zzq;
    private final zzek zzr;
    private final zzek zzs;
    private final zzek zzt;
    private final zzek zzu;
    private ByteBuffer zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        int i10 = zzeu.zza;
        zzb = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        zzc = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        zzd = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        zze = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", Integer.valueOf((int) SubsamplingScaleImageView.ORIENTATION_180));
        hashMap.put("htc_video_rotA-270", Integer.valueOf((int) SubsamplingScaleImageView.ORIENTATION_270));
        zzf = Collections.unmodifiableMap(hashMap);
    }

    @Deprecated
    public zzahf() {
        this(new zzaha(), 2, zzajy.zza);
    }

    private final int zzp(zzadd zzaddVar, zzahd zzahdVar, int i10, boolean z10) {
        int i11;
        if ("S_TEXT/UTF8".equals(zzahdVar.zzc)) {
            zzx(zzaddVar, zza, i10);
            int i12 = this.zzab;
            zzw();
            return i12;
        } else if ("S_TEXT/ASS".equals(zzahdVar.zzc)) {
            zzx(zzaddVar, zzc, i10);
            int i13 = this.zzab;
            zzw();
            return i13;
        } else if ("S_TEXT/WEBVTT".equals(zzahdVar.zzc)) {
            zzx(zzaddVar, zzd, i10);
            int i14 = this.zzab;
            zzw();
            return i14;
        } else {
            zzaei zzaeiVar = zzahdVar.zzX;
            boolean z11 = true;
            if (!this.zzad) {
                if (zzahdVar.zzh) {
                    this.zzW &= -1073741825;
                    int i15 = 128;
                    if (!this.zzae) {
                        zzek zzekVar = this.zzn;
                        zzaddVar.zzi(zzekVar.zzN(), 0, 1);
                        this.zzaa++;
                        if ((zzekVar.zzN()[0] & 128) != 128) {
                            this.zzah = zzekVar.zzN()[0];
                            this.zzae = true;
                        } else {
                            throw zzaz.zza("Extension bit is set in signal byte", null);
                        }
                    }
                    byte b10 = this.zzah;
                    if ((b10 & 1) == 1) {
                        int i16 = b10 & 2;
                        this.zzW |= 1073741824;
                        if (!this.zzai) {
                            zzek zzekVar2 = this.zzs;
                            zzaddVar.zzi(zzekVar2.zzN(), 0, 8);
                            this.zzaa += 8;
                            this.zzai = true;
                            zzek zzekVar3 = this.zzn;
                            if (i16 != 2) {
                                i15 = 0;
                            }
                            zzekVar3.zzN()[0] = (byte) (i15 | 8);
                            zzekVar3.zzL(0);
                            zzaeiVar.zzs(zzekVar3, 1, 1);
                            this.zzab++;
                            zzekVar2.zzL(0);
                            zzaeiVar.zzs(zzekVar2, 8, 1);
                            this.zzab += 8;
                        }
                        if (i16 == 2) {
                            if (!this.zzaf) {
                                zzek zzekVar4 = this.zzn;
                                zzaddVar.zzi(zzekVar4.zzN(), 0, 1);
                                this.zzaa++;
                                zzekVar4.zzL(0);
                                this.zzag = zzekVar4.zzm();
                                this.zzaf = true;
                            }
                            int i17 = this.zzag * 4;
                            zzek zzekVar5 = this.zzn;
                            zzekVar5.zzI(i17);
                            zzaddVar.zzi(zzekVar5.zzN(), 0, i17);
                            this.zzaa += i17;
                            int i18 = (this.zzag >> 1) + 1;
                            int i19 = (i18 * 6) + 2;
                            ByteBuffer byteBuffer = this.zzv;
                            if (byteBuffer == null || byteBuffer.capacity() < i19) {
                                this.zzv = ByteBuffer.allocate(i19);
                            }
                            this.zzv.position(0);
                            this.zzv.putShort((short) i18);
                            int i20 = 0;
                            int i21 = 0;
                            while (true) {
                                i11 = this.zzag;
                                if (i20 >= i11) {
                                    break;
                                }
                                int zzp = zzekVar5.zzp();
                                int i22 = zzp - i21;
                                if (i20 % 2 == 0) {
                                    this.zzv.putShort((short) i22);
                                } else {
                                    this.zzv.putInt(i22);
                                }
                                i20++;
                                i21 = zzp;
                            }
                            int i23 = (i10 - this.zzaa) - i21;
                            if ((i11 & 1) == 1) {
                                this.zzv.putInt(i23);
                            } else {
                                this.zzv.putShort((short) i23);
                                this.zzv.putInt(0);
                            }
                            zzek zzekVar6 = this.zzt;
                            zzekVar6.zzJ(this.zzv.array(), i19);
                            zzaeiVar.zzs(zzekVar6, i19, 1);
                            this.zzab += i19;
                        }
                    }
                } else {
                    byte[] bArr = zzahdVar.zzi;
                    if (bArr != null) {
                        this.zzq.zzJ(bArr, bArr.length);
                    }
                }
                if (!"A_OPUS".equals(zzahdVar.zzc) ? zzahdVar.zzg > 0 : z10) {
                    this.zzW |= 268435456;
                    this.zzu.zzI(0);
                    int zzd2 = (this.zzq.zzd() + i10) - this.zzaa;
                    zzek zzekVar7 = this.zzn;
                    zzekVar7.zzI(4);
                    zzekVar7.zzN()[0] = (byte) ((zzd2 >> 24) & LoaderCallbackInterface.INIT_FAILED);
                    zzekVar7.zzN()[1] = (byte) ((zzd2 >> 16) & LoaderCallbackInterface.INIT_FAILED);
                    zzekVar7.zzN()[2] = (byte) ((zzd2 >> 8) & LoaderCallbackInterface.INIT_FAILED);
                    zzekVar7.zzN()[3] = (byte) (zzd2 & LoaderCallbackInterface.INIT_FAILED);
                    zzaeiVar.zzs(zzekVar7, 4, 2);
                    this.zzab += 4;
                }
                this.zzad = true;
            }
            zzek zzekVar8 = this.zzq;
            int zzd3 = i10 + zzekVar8.zzd();
            if (!"V_MPEG4/ISO/AVC".equals(zzahdVar.zzc) && !"V_MPEGH/ISO/HEVC".equals(zzahdVar.zzc)) {
                if (zzahdVar.zzU != null) {
                    if (zzekVar8.zzd() != 0) {
                        z11 = false;
                    }
                    zzdc.zzf(z11);
                    zzahdVar.zzU.zzd(zzaddVar);
                }
                while (true) {
                    int i24 = this.zzaa;
                    if (i24 >= zzd3) {
                        break;
                    }
                    int zzq = zzq(zzaddVar, zzaeiVar, zzd3 - i24);
                    this.zzaa += zzq;
                    this.zzab += zzq;
                }
            } else {
                zzek zzekVar9 = this.zzm;
                byte[] zzN = zzekVar9.zzN();
                zzN[0] = 0;
                zzN[1] = 0;
                zzN[2] = 0;
                int i25 = zzahdVar.zzY;
                int i26 = 4 - i25;
                while (this.zzaa < zzd3) {
                    int i27 = this.zzac;
                    if (i27 == 0) {
                        int min = Math.min(i25, zzekVar8.zza());
                        zzaddVar.zzi(zzN, i26 + min, i25 - min);
                        if (min > 0) {
                            zzekVar8.zzH(zzN, i26, min);
                        }
                        this.zzaa += i25;
                        zzekVar9.zzL(0);
                        this.zzac = zzekVar9.zzp();
                        zzek zzekVar10 = this.zzl;
                        zzekVar10.zzL(0);
                        zzaeiVar.zzr(zzekVar10, 4);
                        this.zzab += 4;
                    } else {
                        int zzq2 = zzq(zzaddVar, zzaeiVar, i27);
                        this.zzaa += zzq2;
                        this.zzab += zzq2;
                        this.zzac -= zzq2;
                    }
                }
            }
            if ("A_VORBIS".equals(zzahdVar.zzc)) {
                zzek zzekVar11 = this.zzo;
                zzekVar11.zzL(0);
                zzaeiVar.zzr(zzekVar11, 4);
                this.zzab += 4;
            }
            int i28 = this.zzab;
            zzw();
            return i28;
        }
    }

    private final int zzq(zzadd zzaddVar, zzaei zzaeiVar, int i10) {
        zzek zzekVar = this.zzq;
        int zza2 = zzekVar.zza();
        if (zza2 > 0) {
            int min = Math.min(i10, zza2);
            zzaeiVar.zzr(zzekVar, min);
            return min;
        }
        return zzaeiVar.zzf(zzaddVar, i10, false);
    }

    private final long zzr(long j10) {
        long j11 = this.zzy;
        if (j11 != -9223372036854775807L) {
            return zzeu.zzu(j10, j11, 1000L, RoundingMode.DOWN);
        }
        throw zzaz.zza("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private final void zzs(int i10) {
        if (this.zzK != null && this.zzL != null) {
            return;
        }
        throw zzaz.zza("Element " + i10 + " must be in a Cues", null);
    }

    private final void zzt(int i10) {
        if (this.zzC != null) {
            return;
        }
        throw zzaz.zza("Element " + i10 + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d8 A[EDGE_INSN: B:61:0x00d8->B:51:0x00d8 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzu(com.google.android.gms.internal.ads.zzahd r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahf.zzu(com.google.android.gms.internal.ads.zzahd, long, int, int, int):void");
    }

    private final void zzv(zzadd zzaddVar, int i10) {
        zzek zzekVar = this.zzn;
        if (zzekVar.zzd() >= i10) {
            return;
        }
        if (zzekVar.zzb() < i10) {
            int zzb2 = zzekVar.zzb();
            zzekVar.zzF(Math.max(zzb2 + zzb2, i10));
        }
        zzaddVar.zzi(zzekVar.zzN(), zzekVar.zzd(), i10 - zzekVar.zzd());
        zzekVar.zzK(i10);
    }

    private final void zzw() {
        this.zzaa = 0;
        this.zzab = 0;
        this.zzac = 0;
        this.zzad = false;
        this.zzae = false;
        this.zzaf = false;
        this.zzag = 0;
        this.zzah = (byte) 0;
        this.zzai = false;
        this.zzq.zzI(0);
    }

    private final void zzx(zzadd zzaddVar, byte[] bArr, int i10) {
        int length = bArr.length;
        int i11 = length + i10;
        zzek zzekVar = this.zzr;
        if (zzekVar.zzb() < i11) {
            byte[] copyOf = Arrays.copyOf(bArr, i11 + i10);
            zzekVar.zzJ(copyOf, copyOf.length);
        } else {
            System.arraycopy(bArr, 0, zzekVar.zzN(), 0, length);
        }
        zzaddVar.zzi(zzekVar.zzN(), length, i10);
        zzekVar.zzL(0);
        zzekVar.zzK(i11);
    }

    private static byte[] zzy(long j10, String str, long j11) {
        boolean z10;
        if (j10 != -9223372036854775807L) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdc.zzd(z10);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (i10 * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (i11 * 60000000);
        int i12 = (int) (j13 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (i12 * 1000000)) / j11)));
        int i13 = zzeu.zza;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    private static int[] zzz(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        int length = iArr.length;
        if (length >= i10) {
            return iArr;
        }
        return new int[Math.max(length + length, i10)];
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final int zzb(zzadd zzaddVar, zzady zzadyVar) {
        int i10 = 0;
        this.zzN = false;
        while (!this.zzN) {
            if (this.zzak.zzc(zzaddVar)) {
                long zzf2 = zzaddVar.zzf();
                if (this.zzG) {
                    this.zzI = zzf2;
                    zzadyVar.zza = this.zzH;
                    this.zzG = false;
                    return 1;
                } else if (this.zzD) {
                    long j10 = this.zzI;
                    if (j10 != -1) {
                        zzadyVar.zza = j10;
                        this.zzI = -1L;
                        return 1;
                    }
                }
            } else {
                while (true) {
                    SparseArray sparseArray = this.zzh;
                    if (i10 < sparseArray.size()) {
                        zzahd zzahdVar = (zzahd) sparseArray.valueAt(i10);
                        zzahd.zzd(zzahdVar);
                        zzaej zzaejVar = zzahdVar.zzU;
                        if (zzaejVar != null) {
                            zzaejVar.zza(zzahdVar.zzX, zzahdVar.zzj);
                        }
                        i10++;
                    } else {
                        return -1;
                    }
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final /* synthetic */ List zzd() {
        return zzfww.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final void zze(zzadf zzadfVar) {
        if (this.zzj) {
            zzadfVar = new zzakb(zzadfVar, this.zzk);
        }
        this.zzaj = zzadfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final void zzf(long j10, long j11) {
        this.zzJ = -9223372036854775807L;
        int i10 = 0;
        this.zzO = 0;
        this.zzak.zzb();
        this.zzg.zze();
        zzw();
        while (true) {
            SparseArray sparseArray = this.zzh;
            if (i10 < sparseArray.size()) {
                zzaej zzaejVar = ((zzahd) sparseArray.valueAt(i10)).zzU;
                if (zzaejVar != null) {
                    zzaejVar.zzb();
                }
                i10++;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0255, code lost:
        throw com.google.android.gms.internal.ads.zzaz.zza("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzh(int r24, int r25, com.google.android.gms.internal.ads.zzadd r26) {
        /*
            Method dump skipped, instructions count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahf.zzh(int, int, com.google.android.gms.internal.ads.zzadd):void");
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final boolean zzi(zzadd zzaddVar) {
        return new zzahg().zza(zzaddVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01db, code lost:
        if (r1.equals("V_MPEGH/ISO/HEVC") != false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzj(int r19) {
        /*
            Method dump skipped, instructions count: 1128
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahf.zzj(int):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzk(int i10, double d10) {
        if (i10 != 181) {
            if (i10 != 17545) {
                switch (i10) {
                    case 21969:
                        zzt(i10);
                        this.zzC.zzE = (float) d10;
                        return;
                    case 21970:
                        zzt(i10);
                        this.zzC.zzF = (float) d10;
                        return;
                    case 21971:
                        zzt(i10);
                        this.zzC.zzG = (float) d10;
                        return;
                    case 21972:
                        zzt(i10);
                        this.zzC.zzH = (float) d10;
                        return;
                    case 21973:
                        zzt(i10);
                        this.zzC.zzI = (float) d10;
                        return;
                    case 21974:
                        zzt(i10);
                        this.zzC.zzJ = (float) d10;
                        return;
                    case 21975:
                        zzt(i10);
                        this.zzC.zzK = (float) d10;
                        return;
                    case 21976:
                        zzt(i10);
                        this.zzC.zzL = (float) d10;
                        return;
                    case 21977:
                        zzt(i10);
                        this.zzC.zzM = (float) d10;
                        return;
                    case 21978:
                        zzt(i10);
                        this.zzC.zzN = (float) d10;
                        return;
                    default:
                        switch (i10) {
                            case 30323:
                                zzt(i10);
                                this.zzC.zzt = (float) d10;
                                return;
                            case 30324:
                                zzt(i10);
                                this.zzC.zzu = (float) d10;
                                return;
                            case 30325:
                                zzt(i10);
                                this.zzC.zzv = (float) d10;
                                return;
                            default:
                                return;
                        }
                }
            }
            this.zzz = (long) d10;
            return;
        }
        zzt(i10);
        this.zzC.zzR = (int) d10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzl(int i10, long j10) {
        if (i10 != 20529) {
            if (i10 != 20530) {
                boolean z10 = false;
                switch (i10) {
                    case MRAID_JS_WRITE_FAILED_VALUE:
                        zzt(i10);
                        this.zzC.zze = (int) j10;
                        return;
                    case PRIVACY_URL_ERROR_VALUE:
                        if (j10 == 1) {
                            z10 = true;
                        }
                        zzt(i10);
                        this.zzC.zzW = z10;
                        return;
                    case 155:
                        this.zzQ = zzr(j10);
                        return;
                    case 159:
                        zzt(i10);
                        this.zzC.zzP = (int) j10;
                        return;
                    case 176:
                        zzt(i10);
                        this.zzC.zzm = (int) j10;
                        return;
                    case 179:
                        zzs(i10);
                        this.zzK.zzc(zzr(j10));
                        return;
                    case 186:
                        zzt(i10);
                        this.zzC.zzn = (int) j10;
                        return;
                    case AD_RESPONSE_EMPTY_VALUE:
                        zzt(i10);
                        this.zzC.zzd = (int) j10;
                        return;
                    case 231:
                        this.zzJ = zzr(j10);
                        return;
                    case 238:
                        this.zzX = (int) j10;
                        return;
                    case 241:
                        if (!this.zzM) {
                            zzs(i10);
                            this.zzL.zzc(j10);
                            this.zzM = true;
                            return;
                        }
                        return;
                    case 251:
                        this.zzY = true;
                        return;
                    case 16871:
                        zzt(i10);
                        zzahd.zzb(this.zzC, (int) j10);
                        return;
                    case 16980:
                        if (j10 != 3) {
                            throw zzaz.zza("ContentCompAlgo " + j10 + " not supported", null);
                        }
                        return;
                    case 17029:
                        if (j10 < 1 || j10 > 2) {
                            throw zzaz.zza("DocTypeReadVersion " + j10 + " not supported", null);
                        }
                        return;
                    case 17143:
                        if (j10 != 1) {
                            throw zzaz.zza("EBMLReadVersion " + j10 + " not supported", null);
                        }
                        return;
                    case 18401:
                        if (j10 != 5) {
                            throw zzaz.zza("ContentEncAlgo " + j10 + " not supported", null);
                        }
                        return;
                    case 18408:
                        if (j10 != 1) {
                            throw zzaz.zza("AESSettingsCipherMode " + j10 + " not supported", null);
                        }
                        return;
                    case 21420:
                        this.zzF = j10 + this.zzx;
                        return;
                    case 21432:
                        int i11 = (int) j10;
                        zzt(i10);
                        if (i11 != 0) {
                            if (i11 != 1) {
                                if (i11 != 3) {
                                    if (i11 == 15) {
                                        this.zzC.zzx = 3;
                                        return;
                                    }
                                    return;
                                }
                                this.zzC.zzx = 1;
                                return;
                            }
                            this.zzC.zzx = 2;
                            return;
                        }
                        this.zzC.zzx = 0;
                        return;
                    case 21680:
                        zzt(i10);
                        this.zzC.zzp = (int) j10;
                        return;
                    case 21682:
                        zzt(i10);
                        this.zzC.zzr = (int) j10;
                        return;
                    case 21690:
                        zzt(i10);
                        this.zzC.zzq = (int) j10;
                        return;
                    case 21930:
                        if (j10 == 1) {
                            z10 = true;
                        }
                        zzt(i10);
                        this.zzC.zzV = z10;
                        return;
                    case 21938:
                        zzt(i10);
                        zzahd zzahdVar = this.zzC;
                        zzahdVar.zzy = true;
                        zzahdVar.zzo = (int) j10;
                        return;
                    case 21998:
                        zzt(i10);
                        this.zzC.zzg = (int) j10;
                        return;
                    case 22186:
                        zzt(i10);
                        this.zzC.zzS = j10;
                        return;
                    case 22203:
                        zzt(i10);
                        this.zzC.zzT = j10;
                        return;
                    case 25188:
                        zzt(i10);
                        this.zzC.zzQ = (int) j10;
                        return;
                    case 30114:
                        this.zzZ = j10;
                        return;
                    case 30321:
                        int i12 = (int) j10;
                        zzt(i10);
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 != 2) {
                                    if (i12 == 3) {
                                        this.zzC.zzs = 3;
                                        return;
                                    }
                                    return;
                                }
                                this.zzC.zzs = 2;
                                return;
                            }
                            this.zzC.zzs = 1;
                            return;
                        }
                        this.zzC.zzs = 0;
                        return;
                    case 2352003:
                        zzt(i10);
                        this.zzC.zzf = (int) j10;
                        return;
                    case 2807729:
                        this.zzy = j10;
                        return;
                    default:
                        switch (i10) {
                            case 21945:
                                int i13 = (int) j10;
                                zzt(i10);
                                if (i13 != 1) {
                                    if (i13 == 2) {
                                        this.zzC.zzB = 1;
                                        return;
                                    }
                                    return;
                                }
                                this.zzC.zzB = 2;
                                return;
                            case 21946:
                                zzt(i10);
                                int zzb2 = zzk.zzb((int) j10);
                                if (zzb2 != -1) {
                                    this.zzC.zzA = zzb2;
                                    return;
                                }
                                return;
                            case 21947:
                                zzt(i10);
                                this.zzC.zzy = true;
                                int zza2 = zzk.zza((int) j10);
                                if (zza2 != -1) {
                                    this.zzC.zzz = zza2;
                                    return;
                                }
                                return;
                            case 21948:
                                zzt(i10);
                                this.zzC.zzC = (int) j10;
                                return;
                            case 21949:
                                zzt(i10);
                                this.zzC.zzD = (int) j10;
                                return;
                            default:
                                return;
                        }
                }
            } else if (j10 != 1) {
                throw zzaz.zza("ContentEncodingScope " + j10 + " not supported", null);
            }
        } else if (j10 == 0) {
        } else {
            throw zzaz.zza("ContentEncodingOrder " + j10 + " not supported", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzm(int i10, long j10, long j11) {
        zzdc.zzb(this.zzaj);
        if (i10 != 160) {
            if (i10 != 174) {
                if (i10 != 187) {
                    if (i10 != 19899) {
                        if (i10 != 20533) {
                            if (i10 != 21968) {
                                if (i10 != 408125543) {
                                    if (i10 != 475249515) {
                                        if (i10 == 524531317 && !this.zzD) {
                                            if (this.zzi && this.zzH != -1) {
                                                this.zzG = true;
                                                return;
                                            }
                                            this.zzaj.zzP(new zzaea(this.zzA, 0L));
                                            this.zzD = true;
                                            return;
                                        }
                                        return;
                                    }
                                    this.zzK = new zzdy(32);
                                    this.zzL = new zzdy(32);
                                    return;
                                }
                                long j12 = this.zzx;
                                if (j12 != -1 && j12 != j10) {
                                    throw zzaz.zza("Multiple Segment elements not supported", null);
                                }
                                this.zzx = j10;
                                this.zzw = j11;
                                return;
                            }
                            zzt(i10);
                            this.zzC.zzy = true;
                            return;
                        }
                        zzt(i10);
                        this.zzC.zzh = true;
                        return;
                    }
                    this.zzE = -1;
                    this.zzF = -1L;
                    return;
                }
                this.zzM = false;
                return;
            }
            zzahd zzahdVar = new zzahd();
            this.zzC = zzahdVar;
            zzahdVar.zza = this.zzB;
            return;
        }
        this.zzY = false;
        this.zzZ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzn(int i10, String str) {
        if (i10 != 134) {
            if (i10 != 17026) {
                if (i10 != 21358) {
                    if (i10 != 2274716) {
                        return;
                    }
                    zzt(i10);
                    zzahd.zzc(this.zzC, str);
                    return;
                }
                zzt(i10);
                this.zzC.zzb = str;
                return;
            } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                throw zzaz.zza("DocType " + str + " not supported", null);
            } else {
                this.zzB = Objects.equals(str, "webm");
                return;
            }
        }
        zzt(i10);
        this.zzC.zzc = str;
    }

    zzahf(zzaha zzahaVar, int i10, zzajy zzajyVar) {
        this.zzx = -1L;
        this.zzy = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzA = -9223372036854775807L;
        this.zzH = -1L;
        this.zzI = -1L;
        this.zzJ = -9223372036854775807L;
        this.zzak = zzahaVar;
        zzahaVar.zza(new zzahc(this, null));
        this.zzk = zzajyVar;
        this.zzi = 1 == ((i10 & 1) ^ 1);
        this.zzj = (i10 & 2) == 0;
        this.zzg = new zzahh();
        this.zzh = new SparseArray();
        this.zzn = new zzek(4);
        this.zzo = new zzek(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzp = new zzek(4);
        this.zzl = new zzek(zzfq.zza);
        this.zzm = new zzek(4);
        this.zzq = new zzek();
        this.zzr = new zzek();
        this.zzs = new zzek(8);
        this.zzt = new zzek();
        this.zzu = new zzek();
        this.zzT = new int[1];
    }

    public zzahf(zzajy zzajyVar, int i10) {
        this(new zzaha(), 0, zzajyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final /* synthetic */ zzadc zzc() {
        return this;
    }
}
