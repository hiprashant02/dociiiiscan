package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzxk extends zzxm {
    /* JADX INFO: Access modifiers changed from: protected */
    public zzxk(zzbm zzbmVar, int[] iArr, int i10, zzzd zzzdVar, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List list, zzdg zzdgVar) {
        super(zzbmVar, iArr, 0);
        zzfww.zzl(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ zzfww zzh(zzyo[] zzyoVarArr) {
        int i10;
        int i11;
        zzfww zzi;
        double d10;
        long j10;
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i10 = 2;
            i11 = 1;
            if (i13 >= 2) {
                break;
            }
            zzyo zzyoVar = zzyoVarArr[i13];
            if (zzyoVar != null && zzyoVar.zzb.length > 1) {
                int i14 = zzfww.zzd;
                zzfwt zzfwtVar = new zzfwt();
                zzfwtVar.zzf(new zzxi(0L, 0L));
                arrayList.add(zzfwtVar);
            } else {
                arrayList.add(null);
            }
            i13++;
        }
        long[][] jArr = new long[2];
        for (int i15 = 0; i15 < 2; i15++) {
            zzyo zzyoVar2 = zzyoVarArr[i15];
            if (zzyoVar2 == null) {
                jArr[i15] = new long[0];
            } else {
                int[] iArr = zzyoVar2.zzb;
                jArr[i15] = new long[iArr.length];
                for (int i16 = 0; i16 < iArr.length; i16++) {
                    long j11 = zzyoVar2.zza.zzb(iArr[i16]).zzj;
                    long[] jArr2 = jArr[i15];
                    if (j11 == -1) {
                        j11 = 0;
                    }
                    jArr2[i16] = j11;
                }
                Arrays.sort(jArr[i15]);
            }
        }
        int[] iArr2 = new int[2];
        long[] jArr3 = new long[2];
        for (int i17 = 0; i17 < 2; i17++) {
            long[] jArr4 = jArr[i17];
            if (jArr4.length == 0) {
                j10 = 0;
            } else {
                j10 = jArr4[0];
            }
            jArr3[i17] = j10;
        }
        zzi(arrayList, jArr3);
        zzfxh zza = zzfyc.zzc(zzfyh.zzc()).zzb(2).zza();
        int i18 = 0;
        while (i18 < i10) {
            int length = jArr[i18].length;
            if (length > i11) {
                double[] dArr = new double[length];
                int i19 = i12;
                while (true) {
                    long[] jArr5 = jArr[i18];
                    double d11 = 0.0d;
                    if (i19 >= jArr5.length) {
                        break;
                    }
                    long j12 = jArr5[i19];
                    if (j12 != -1) {
                        d11 = Math.log(j12);
                    }
                    dArr[i19] = d11;
                    i19++;
                }
                int i20 = length - 1;
                double d12 = dArr[i20] - dArr[i12];
                int i21 = i12;
                while (i21 < i20) {
                    double d13 = dArr[i21];
                    i21++;
                    double d14 = d13 + dArr[i21];
                    if (d12 == 0.0d) {
                        d10 = 1.0d;
                    } else {
                        d10 = ((d14 * 0.5d) - dArr[i12]) / d12;
                    }
                    zza.zzq(Double.valueOf(d10), Integer.valueOf(i18));
                    i12 = 0;
                }
            }
            i18++;
            i12 = 0;
            i10 = 2;
            i11 = 1;
        }
        zzfww zzl = zzfww.zzl(zza.zzr());
        for (int i22 = 0; i22 < zzl.size(); i22++) {
            int intValue = ((Integer) zzl.get(i22)).intValue();
            int i23 = iArr2[intValue] + 1;
            iArr2[intValue] = i23;
            jArr3[intValue] = jArr[intValue][i23];
            zzi(arrayList, jArr3);
        }
        for (int i24 = 0; i24 < 2; i24++) {
            if (arrayList.get(i24) != null) {
                long j13 = jArr3[i24];
                jArr3[i24] = j13 + j13;
            }
        }
        zzi(arrayList, jArr3);
        zzfwt zzfwtVar2 = new zzfwt();
        for (int i25 = 0; i25 < arrayList.size(); i25++) {
            zzfwt zzfwtVar3 = (zzfwt) arrayList.get(i25);
            if (zzfwtVar3 == null) {
                zzi = zzfww.zzn();
            } else {
                zzi = zzfwtVar3.zzi();
            }
            zzfwtVar2.zzf(zzi);
        }
        return zzfwtVar2.zzi();
    }

    private static void zzi(List list, long[] jArr) {
        long j10 = 0;
        for (int i10 = 0; i10 < 2; i10++) {
            j10 += jArr[i10];
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzfwt zzfwtVar = (zzfwt) list.get(i11);
            if (zzfwtVar != null) {
                zzfwtVar.zzf(new zzxi(j10, jArr[i11]));
            }
        }
    }
}
