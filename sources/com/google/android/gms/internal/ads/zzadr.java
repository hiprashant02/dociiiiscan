package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzadr {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final float zzj;
    public final int zzk;
    public final String zzl;
    public final zzfn zzm;

    private zzadr(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, float f10, int i20, String str, zzfn zzfnVar) {
        this.zza = list;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = i14;
        this.zze = i15;
        this.zzf = i16;
        this.zzg = i17;
        this.zzh = i18;
        this.zzi = i19;
        this.zzj = f10;
        this.zzk = i20;
        this.zzl = str;
        this.zzm = zzfnVar;
    }

    public static zzadr zza(zzek zzekVar) {
        return zzc(zzekVar, false, null);
    }

    public static zzadr zzb(zzek zzekVar, zzfn zzfnVar) {
        return zzc(zzekVar, true, zzfnVar);
    }

    private static zzadr zzc(zzek zzekVar, boolean z10, zzfn zzfnVar) {
        boolean z11;
        String str;
        List singletonList;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        zzfj zzfjVar;
        int max;
        boolean z12;
        int max2;
        int i15;
        int i16;
        int i17;
        int i18 = 4;
        boolean z13 = true;
        try {
            if (z10) {
                zzekVar.zzM(4);
            } else {
                zzekVar.zzM(21);
            }
            int zzm = zzekVar.zzm() & 3;
            int zzm2 = zzekVar.zzm();
            int zzc = zzekVar.zzc();
            int i19 = 0;
            int i20 = 0;
            for (int i21 = 0; i21 < zzm2; i21++) {
                zzekVar.zzM(1);
                int zzq = zzekVar.zzq();
                for (int i22 = 0; i22 < zzq; i22++) {
                    int zzq2 = zzekVar.zzq();
                    i20 += zzq2 + 4;
                    zzekVar.zzM(zzq2);
                }
            }
            zzekVar.zzL(zzc);
            byte[] bArr = new byte[i20];
            zzfn zzfnVar2 = zzfnVar;
            int i23 = 0;
            float f10 = 1.0f;
            int i24 = -1;
            int i25 = -1;
            int i26 = -1;
            int i27 = -1;
            int i28 = -1;
            int i29 = -1;
            int i30 = -1;
            int i31 = -1;
            int i32 = -1;
            int i33 = -1;
            String str2 = null;
            int i34 = 0;
            while (i34 < zzm2) {
                int zzm3 = zzekVar.zzm() & 63;
                int zzq3 = zzekVar.zzq();
                int i35 = i19;
                zzfn zzfnVar3 = zzfnVar2;
                while (i35 < zzq3) {
                    try {
                        int zzq4 = zzekVar.zzq();
                        int i36 = zzm2;
                        System.arraycopy(zzfq.zza, i19, bArr, i23, i18);
                        int i37 = i23 + 4;
                        System.arraycopy(zzekVar.zzN(), zzekVar.zzc(), bArr, i37, zzq4);
                        int i38 = 32;
                        if (zzm3 == 32) {
                            if (i35 == 0) {
                                zzfnVar3 = zzfq.zze(bArr, i37, i37 + zzq4);
                                i35 = i19;
                                i10 = zzq3;
                                i11 = zzm3;
                                i23 = i37 + zzq4;
                                zzekVar.zzM(zzq4);
                                i35++;
                                zzm2 = i36;
                                zzq3 = i10;
                                zzm3 = i11;
                                i18 = 4;
                            }
                        } else {
                            i38 = zzm3;
                        }
                        if (i38 == 33) {
                            if (i35 == 0) {
                                zzfk zzd = zzfq.zzd(bArr, i37, i37 + zzq4, zzfnVar3);
                                int i39 = zzd.zza + 1;
                                int i40 = zzd.zze;
                                int i41 = zzd.zzf;
                                i27 = zzd.zzc + 8;
                                int i42 = zzd.zzd + 8;
                                int i43 = zzd.zzi;
                                int i44 = zzd.zzj;
                                int i45 = zzd.zzk;
                                float f11 = zzd.zzg;
                                int i46 = zzd.zzh;
                                zzff zzffVar = zzd.zzb;
                                if (zzffVar != null) {
                                    i15 = i46;
                                    i16 = i41;
                                    i10 = zzq3;
                                    i11 = zzm3;
                                    i17 = i40;
                                    str2 = zzdh.zzd(zzffVar.zza, zzffVar.zzb, zzffVar.zzc, zzffVar.zzd, zzffVar.zze, zzffVar.zzf);
                                } else {
                                    i15 = i46;
                                    i16 = i41;
                                    i10 = zzq3;
                                    i11 = zzm3;
                                    i17 = i40;
                                }
                                i24 = i39;
                                i25 = i17;
                                i19 = 0;
                                i28 = i42;
                                i26 = i16;
                                i33 = i15;
                                f10 = f11;
                                i31 = i45;
                                i30 = i44;
                                i29 = i43;
                                i23 = i37 + zzq4;
                                zzekVar.zzM(zzq4);
                                i35++;
                                zzm2 = i36;
                                zzq3 = i10;
                                zzm3 = i11;
                                i18 = 4;
                            } else {
                                i10 = zzq3;
                                i11 = zzm3;
                                i13 = i35;
                                i14 = i24;
                            }
                        } else {
                            i10 = zzq3;
                            i11 = zzm3;
                            if (i38 == 39 && i35 == 0) {
                                int i47 = i37 + 2;
                                int i48 = (i37 + zzq4) - 1;
                                while (true) {
                                    byte b10 = bArr[i48];
                                    if (b10 == 0) {
                                        if (i48 <= i47) {
                                            break;
                                        }
                                        i48--;
                                    } else if (b10 != 0 && i48 > i47) {
                                        zzfr zzfrVar = new zzfr(bArr, i47, i48 + 1);
                                        while (zzfrVar.zzg(16)) {
                                            int zza = zzfrVar.zza(8);
                                            int i49 = 0;
                                            while (zza == 255) {
                                                i49 += LoaderCallbackInterface.INIT_FAILED;
                                                zza = zzfrVar.zza(8);
                                            }
                                            int i50 = i49 + zza;
                                            int zza2 = zzfrVar.zza(8);
                                            int i51 = 0;
                                            while (zza2 == 255) {
                                                i51 += LoaderCallbackInterface.INIT_FAILED;
                                                zza2 = zzfrVar.zza(8);
                                            }
                                            int i52 = i51 + zza2;
                                            if (i52 == 0 || !zzfrVar.zzg(i52)) {
                                                break;
                                            } else if (i50 == 176) {
                                                int zzc2 = zzfrVar.zzc();
                                                boolean zzh = zzfrVar.zzh();
                                                if (zzh) {
                                                    i12 = zzfrVar.zzc();
                                                } else {
                                                    i12 = 0;
                                                }
                                                int zzc3 = zzfrVar.zzc();
                                                int i53 = 0;
                                                int i54 = -1;
                                                int i55 = -1;
                                                int i56 = -1;
                                                int i57 = -1;
                                                int i58 = -1;
                                                int i59 = -1;
                                                while (i53 <= zzc3) {
                                                    i54 = zzfrVar.zzc();
                                                    i55 = zzfrVar.zzc();
                                                    i13 = i35;
                                                    int zza3 = zzfrVar.zza(6);
                                                    if (zza3 != 63) {
                                                        if (zza3 == 0) {
                                                            i14 = i24;
                                                            max = Math.max(0, zzc2 - 30);
                                                        } else {
                                                            i14 = i24;
                                                            max = Math.max(0, (zza3 + zzc2) - 31);
                                                        }
                                                        i57 = zzfrVar.zza(max);
                                                        if (zzh) {
                                                            int zza4 = zzfrVar.zza(6);
                                                            if (zza4 != 63) {
                                                                if (zza4 == 0) {
                                                                    z12 = zzh;
                                                                    max2 = Math.max(0, i12 - 30);
                                                                } else {
                                                                    z12 = zzh;
                                                                    max2 = Math.max(0, (zza4 + i12) - 31);
                                                                }
                                                                i59 = zzfrVar.zza(max2);
                                                                i58 = zza4;
                                                            }
                                                        } else {
                                                            z12 = zzh;
                                                        }
                                                        if (zzfrVar.zzh()) {
                                                            zzfrVar.zzf(10);
                                                        }
                                                        i53++;
                                                        i56 = zza3;
                                                        i35 = i13;
                                                        zzh = z12;
                                                        i24 = i14;
                                                    }
                                                }
                                                i13 = i35;
                                                i14 = i24;
                                                zzfjVar = new zzfj(zzc2, i12, zzc3 + 1, i54, i55, i56, i57, i58, i59);
                                            }
                                        }
                                    }
                                }
                                i13 = i35;
                                i14 = i24;
                                zzfjVar = null;
                                if (zzfjVar != null && zzfnVar3 != null) {
                                    i19 = 0;
                                    if (zzfjVar.zza == ((zzfd) zzfnVar3.zza.get(0)).zzb) {
                                        i35 = i13;
                                        i24 = i14;
                                        i32 = 4;
                                        i23 = i37 + zzq4;
                                        zzekVar.zzM(zzq4);
                                        i35++;
                                        zzm2 = i36;
                                        zzq3 = i10;
                                        zzm3 = i11;
                                        i18 = 4;
                                    } else {
                                        i32 = 5;
                                        i35 = i13;
                                        i24 = i14;
                                        i23 = i37 + zzq4;
                                        zzekVar.zzM(zzq4);
                                        i35++;
                                        zzm2 = i36;
                                        zzq3 = i10;
                                        zzm3 = i11;
                                        i18 = 4;
                                    }
                                }
                            }
                            i13 = i35;
                            i14 = i24;
                        }
                        i19 = 0;
                        i35 = i13;
                        i24 = i14;
                        i23 = i37 + zzq4;
                        zzekVar.zzM(zzq4);
                        i35++;
                        zzm2 = i36;
                        zzq3 = i10;
                        zzm3 = i11;
                        i18 = 4;
                    } catch (ArrayIndexOutOfBoundsException e10) {
                        e = e10;
                        z11 = true;
                        if (z11 != z10) {
                            str = "HEVC config";
                        } else {
                            str = "L-HEVC config";
                        }
                        throw zzaz.zza("Error parsing".concat(str), e);
                    }
                }
                i34++;
                zzfnVar2 = zzfnVar3;
                i18 = 4;
                z13 = true;
            }
            if (i20 == 0) {
                singletonList = Collections.emptyList();
            } else {
                singletonList = Collections.singletonList(bArr);
            }
            return new zzadr(singletonList, zzm + 1, i24, i25, i26, i27, i28, i29, i30, i31, i32, f10, i33, str2, zzfnVar2);
        } catch (ArrayIndexOutOfBoundsException e11) {
            e = e11;
            z11 = z13;
        }
    }
}
