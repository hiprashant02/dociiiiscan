package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzakm implements zzaka {
    private static final byte[] zza = {0, 7, 8, 15};
    private static final byte[] zzb = {0, 119, -120, -1};
    private static final byte[] zzc = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private final Paint zzd;
    private final Paint zze;
    private final Canvas zzf;
    private final zzakf zzg;
    private final zzake zzh;
    private final zzakl zzi;
    private Bitmap zzj;

    public zzakm(List list) {
        zzek zzekVar = new zzek((byte[]) list.get(0));
        int zzq = zzekVar.zzq();
        int zzq2 = zzekVar.zzq();
        Paint paint = new Paint();
        this.zzd = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.zze = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.zzf = new Canvas();
        this.zzg = new zzakf(719, 575, 0, 719, 0, 575);
        this.zzh = new zzake(0, zzg(), zzh(), zzi());
        this.zzi = new zzakl(zzq, zzq2);
    }

    private static int zzb(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    private static zzake zzc(zzej zzejVar, int i10) {
        int[] iArr;
        int zzd;
        int i11;
        int zzd2;
        int zzd3;
        int i12 = 8;
        int zzd4 = zzejVar.zzd(8);
        zzejVar.zzn(8);
        int[] zzg = zzg();
        int[] zzh = zzh();
        int[] zzi = zzi();
        int i13 = i10 - 2;
        while (i13 > 0) {
            int zzd5 = zzejVar.zzd(i12);
            int zzd6 = zzejVar.zzd(i12);
            int i14 = i13 - 2;
            if ((zzd6 & 128) != 0) {
                iArr = zzg;
            } else if ((zzd6 & 64) != 0) {
                iArr = zzh;
            } else {
                iArr = zzi;
            }
            if ((zzd6 & 1) != 0) {
                zzd2 = zzejVar.zzd(i12);
                zzd3 = zzejVar.zzd(i12);
                zzd = zzejVar.zzd(i12);
                i11 = zzejVar.zzd(i12);
                i13 = i14 - 4;
            } else {
                int zzd7 = zzejVar.zzd(2) << 6;
                i13 = i14 - 2;
                zzd = zzejVar.zzd(4) << 4;
                i11 = zzd7;
                zzd2 = zzejVar.zzd(6) << 2;
                zzd3 = zzejVar.zzd(4) << 4;
            }
            if (zzd2 == 0) {
                i11 = 255;
            }
            if (zzd2 == 0) {
                zzd = 0;
            }
            if (zzd2 == 0) {
                zzd3 = 0;
            }
            double d10 = zzd2;
            int i15 = zzeu.zza;
            double d11 = zzd3 - 128;
            double d12 = zzd - 128;
            iArr[zzd5] = zzb((byte) (255 - (i11 & LoaderCallbackInterface.INIT_FAILED)), Math.max(0, Math.min((int) (d10 + (1.402d * d11)), (int) LoaderCallbackInterface.INIT_FAILED)), Math.max(0, Math.min((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), (int) LoaderCallbackInterface.INIT_FAILED)), Math.max(0, Math.min((int) (d10 + (d12 * 1.772d)), (int) LoaderCallbackInterface.INIT_FAILED)));
            zzd4 = zzd4;
            i12 = 8;
        }
        return new zzake(zzd4, zzg, zzh, zzi);
    }

    private static zzakg zzd(zzej zzejVar) {
        byte[] bArr;
        int zzd = zzejVar.zzd(16);
        zzejVar.zzn(4);
        int zzd2 = zzejVar.zzd(2);
        boolean zzp = zzejVar.zzp();
        zzejVar.zzn(1);
        byte[] bArr2 = zzeu.zzc;
        if (zzd2 == 1) {
            zzejVar.zzn(zzejVar.zzd(8) * 16);
        } else if (zzd2 == 0) {
            int zzd3 = zzejVar.zzd(16);
            int zzd4 = zzejVar.zzd(16);
            if (zzd3 > 0) {
                bArr2 = new byte[zzd3];
                zzejVar.zzi(bArr2, 0, zzd3);
            }
            if (zzd4 > 0) {
                bArr = new byte[zzd4];
                zzejVar.zzi(bArr, 0, zzd4);
                return new zzakg(zzd, zzp, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new zzakg(zzd, zzp, bArr2, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0228 A[LOOP:3: B:88:0x0172->B:119:0x0228, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0181  */
    /* JADX WARN: Type inference failed for: r2v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zze(byte[] r24, int[] r25, int r26, int r27, int r28, android.graphics.Paint r29, android.graphics.Canvas r30) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakm.zze(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    private static byte[] zzf(int i10, int i11, zzej zzejVar) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) zzejVar.zzd(i11);
        }
        return bArr;
    }

    private static int[] zzg() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] zzh() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i15 = 1; i15 < 16; i15++) {
            int i16 = i15 & 4;
            int i17 = i15 & 2;
            int i18 = i15 & 1;
            if (i15 < 8) {
                if (1 != i18) {
                    i12 = 0;
                } else {
                    i12 = 255;
                }
                if (i17 != 0) {
                    i13 = 255;
                } else {
                    i13 = 0;
                }
                if (i16 != 0) {
                    i14 = 255;
                } else {
                    i14 = 0;
                }
                iArr[i15] = zzb(LoaderCallbackInterface.INIT_FAILED, i12, i13, i14);
            } else {
                int i19 = 127;
                if (1 != i18) {
                    i10 = 0;
                } else {
                    i10 = 127;
                }
                if (i17 != 0) {
                    i11 = 127;
                } else {
                    i11 = 0;
                }
                if (i16 == 0) {
                    i19 = 0;
                }
                iArr[i15] = zzb(LoaderCallbackInterface.INIT_FAILED, i10, i11, i19);
            }
        }
        return iArr;
    }

    private static int[] zzi() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i28 = 0; i28 < 256; i28++) {
            int i29 = LoaderCallbackInterface.INIT_FAILED;
            if (i28 < 8) {
                int i30 = i28 & 2;
                int i31 = i28 & 4;
                if (1 != (i28 & 1)) {
                    i26 = 0;
                } else {
                    i26 = 255;
                }
                if (i30 != 0) {
                    i27 = 255;
                } else {
                    i27 = 0;
                }
                if (i31 == 0) {
                    i29 = 0;
                }
                iArr[i28] = zzb(63, i26, i27, i29);
            } else {
                int i32 = i28 & Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                int i33 = 170;
                int i34 = 85;
                if (i32 != 0) {
                    if (i32 != 8) {
                        int i35 = 43;
                        if (i32 != 128) {
                            if (i32 == 136) {
                                int i36 = i28 & 16;
                                int i37 = i28 & 32;
                                int i38 = i28 & 2;
                                int i39 = i28 & 64;
                                int i40 = i28 & 4;
                                if (1 != (i28 & 1)) {
                                    i22 = 0;
                                } else {
                                    i22 = 43;
                                }
                                if (i36 != 0) {
                                    i23 = 85;
                                } else {
                                    i23 = 0;
                                }
                                if (i38 != 0) {
                                    i24 = 43;
                                } else {
                                    i24 = 0;
                                }
                                if (i37 != 0) {
                                    i25 = 85;
                                } else {
                                    i25 = 0;
                                }
                                if (i40 == 0) {
                                    i35 = 0;
                                }
                                if (i39 == 0) {
                                    i34 = 0;
                                }
                                iArr[i28] = zzb(LoaderCallbackInterface.INIT_FAILED, i22 + i23, i24 + i25, i35 + i34);
                            }
                        } else {
                            int i41 = i28 & 16;
                            int i42 = i28 & 32;
                            int i43 = i28 & 2;
                            int i44 = i28 & 64;
                            int i45 = i28 & 4;
                            if (1 != (i28 & 1)) {
                                i18 = 0;
                            } else {
                                i18 = 43;
                            }
                            int i46 = i18 + 127;
                            if (i41 != 0) {
                                i19 = 85;
                            } else {
                                i19 = 0;
                            }
                            if (i43 != 0) {
                                i20 = 43;
                            } else {
                                i20 = 0;
                            }
                            int i47 = i20 + 127;
                            if (i42 != 0) {
                                i21 = 85;
                            } else {
                                i21 = 0;
                            }
                            if (i45 == 0) {
                                i35 = 0;
                            }
                            int i48 = i35 + 127;
                            if (i44 == 0) {
                                i34 = 0;
                            }
                            iArr[i28] = zzb(LoaderCallbackInterface.INIT_FAILED, i46 + i19, i47 + i21, i48 + i34);
                        }
                    } else {
                        int i49 = i28 & 16;
                        int i50 = i28 & 32;
                        int i51 = i28 & 2;
                        int i52 = i28 & 64;
                        int i53 = i28 & 4;
                        if (1 != (i28 & 1)) {
                            i14 = 0;
                        } else {
                            i14 = 85;
                        }
                        if (i49 != 0) {
                            i15 = 170;
                        } else {
                            i15 = 0;
                        }
                        if (i51 != 0) {
                            i16 = 85;
                        } else {
                            i16 = 0;
                        }
                        if (i50 != 0) {
                            i17 = 170;
                        } else {
                            i17 = 0;
                        }
                        if (i53 == 0) {
                            i34 = 0;
                        }
                        if (i52 == 0) {
                            i33 = 0;
                        }
                        iArr[i28] = zzb(127, i14 + i15, i16 + i17, i34 + i33);
                    }
                } else {
                    int i54 = i28 & 16;
                    int i55 = i28 & 32;
                    int i56 = i28 & 2;
                    int i57 = i28 & 64;
                    int i58 = i28 & 4;
                    if (1 != (i28 & 1)) {
                        i10 = 0;
                    } else {
                        i10 = 85;
                    }
                    if (i54 != 0) {
                        i11 = 170;
                    } else {
                        i11 = 0;
                    }
                    if (i56 != 0) {
                        i12 = 85;
                    } else {
                        i12 = 0;
                    }
                    if (i55 != 0) {
                        i13 = 170;
                    } else {
                        i13 = 0;
                    }
                    if (i58 == 0) {
                        i34 = 0;
                    }
                    if (i57 == 0) {
                        i33 = 0;
                    }
                    iArr[i28] = zzb(LoaderCallbackInterface.INIT_FAILED, i10 + i11, i12 + i13, i34 + i33);
                }
            }
        }
        return iArr;
    }

    @Override // com.google.android.gms.internal.ads.zzaka
    public final void zza(byte[] bArr, int i10, int i11, zzajz zzajzVar, zzdk zzdkVar) {
        zzajs zzajsVar;
        char c10;
        char c11;
        char c12;
        int i12;
        zzakl zzaklVar;
        zzakf zzakfVar;
        int i13;
        int i14;
        ArrayList arrayList;
        int i15;
        zzakj zzakjVar;
        int i16;
        int i17;
        Paint paint;
        int[] iArr;
        zzakj zzakjVar2;
        int i18;
        int zzd;
        int zzd2;
        int i19;
        int i20;
        int i21;
        int i22;
        zzej zzejVar = new zzej(bArr, i10 + i11);
        zzejVar.zzl(i10);
        while (zzejVar.zza() >= 48 && zzejVar.zzd(8) == 15) {
            zzakl zzaklVar2 = this.zzi;
            int zzd3 = zzejVar.zzd(8);
            int zzd4 = zzejVar.zzd(16);
            int zzd5 = zzejVar.zzd(16);
            int zzb2 = zzejVar.zzb() + zzd5;
            if (zzd5 * 8 > zzejVar.zza()) {
                zzdx.zzf("DvbParser", "Data field length exceeds limit");
                zzejVar.zzn(zzejVar.zza());
            } else {
                switch (zzd3) {
                    case 16:
                        if (zzd4 == zzaklVar2.zza) {
                            zzakh zzakhVar = zzaklVar2.zzi;
                            int zzd6 = zzejVar.zzd(8);
                            int zzd7 = zzejVar.zzd(4);
                            int zzd8 = zzejVar.zzd(2);
                            zzejVar.zzn(2);
                            SparseArray sparseArray = new SparseArray();
                            for (int i23 = zzd5 - 2; i23 > 0; i23 -= 6) {
                                int zzd9 = zzejVar.zzd(8);
                                zzejVar.zzn(8);
                                sparseArray.put(zzd9, new zzaki(zzejVar.zzd(16), zzejVar.zzd(16)));
                            }
                            zzakh zzakhVar2 = new zzakh(zzd6, zzd7, zzd8, sparseArray);
                            if (zzakhVar2.zzb != 0) {
                                zzaklVar2.zzi = zzakhVar2;
                                zzaklVar2.zzc.clear();
                                zzaklVar2.zzd.clear();
                                zzaklVar2.zze.clear();
                                break;
                            } else if (zzakhVar != null) {
                                if (zzakhVar.zza != zzakhVar2.zza) {
                                    zzaklVar2.zzi = zzakhVar2;
                                    break;
                                }
                            }
                        }
                        break;
                    case 17:
                        zzakh zzakhVar3 = zzaklVar2.zzi;
                        if (zzd4 == zzaklVar2.zza && zzakhVar3 != null) {
                            int zzd10 = zzejVar.zzd(8);
                            zzejVar.zzn(4);
                            boolean zzp = zzejVar.zzp();
                            zzejVar.zzn(3);
                            int zzd11 = zzejVar.zzd(16);
                            int zzd12 = zzejVar.zzd(16);
                            int zzd13 = zzejVar.zzd(3);
                            int zzd14 = zzejVar.zzd(3);
                            zzejVar.zzn(2);
                            int zzd15 = zzejVar.zzd(8);
                            int zzd16 = zzejVar.zzd(8);
                            int zzd17 = zzejVar.zzd(4);
                            int zzd18 = zzejVar.zzd(2);
                            zzejVar.zzn(2);
                            int i24 = zzd5 - 10;
                            SparseArray sparseArray2 = new SparseArray();
                            while (i24 > 0) {
                                int zzd19 = zzejVar.zzd(16);
                                int zzd20 = zzejVar.zzd(2);
                                int zzd21 = zzejVar.zzd(2);
                                int zzd22 = zzejVar.zzd(12);
                                zzejVar.zzn(4);
                                int zzd23 = zzejVar.zzd(12);
                                i24 -= 6;
                                if (zzd20 != 1) {
                                    if (zzd20 == 2) {
                                        zzd20 = 2;
                                    } else {
                                        i18 = zzd20;
                                        zzd = 0;
                                        zzd2 = 0;
                                        sparseArray2.put(zzd19, new zzakk(i18, zzd21, zzd22, zzd23, zzd, zzd2));
                                    }
                                }
                                i24 -= 2;
                                i18 = zzd20;
                                zzd = zzejVar.zzd(8);
                                zzd2 = zzejVar.zzd(8);
                                sparseArray2.put(zzd19, new zzakk(i18, zzd21, zzd22, zzd23, zzd, zzd2));
                            }
                            zzakj zzakjVar3 = new zzakj(zzd10, zzp, zzd11, zzd12, zzd13, zzd14, zzd15, zzd16, zzd17, zzd18, sparseArray2);
                            if (zzakhVar3.zzb == 0 && (zzakjVar2 = (zzakj) zzaklVar2.zzc.get(zzakjVar3.zza)) != null) {
                                int i25 = 0;
                                while (true) {
                                    SparseArray sparseArray3 = zzakjVar2.zzj;
                                    if (i25 < sparseArray3.size()) {
                                        zzakjVar3.zzj.put(sparseArray3.keyAt(i25), (zzakk) sparseArray3.valueAt(i25));
                                        i25++;
                                    }
                                }
                            }
                            zzaklVar2.zzc.put(zzakjVar3.zza, zzakjVar3);
                            break;
                        }
                        break;
                    case 18:
                        if (zzd4 == zzaklVar2.zza) {
                            zzake zzc2 = zzc(zzejVar, zzd5);
                            zzaklVar2.zzd.put(zzc2.zza, zzc2);
                            break;
                        } else if (zzd4 == zzaklVar2.zzb) {
                            zzake zzc3 = zzc(zzejVar, zzd5);
                            zzaklVar2.zzf.put(zzc3.zza, zzc3);
                            break;
                        }
                        break;
                    case 19:
                        if (zzd4 == zzaklVar2.zza) {
                            zzakg zzd24 = zzd(zzejVar);
                            zzaklVar2.zze.put(zzd24.zza, zzd24);
                            break;
                        } else if (zzd4 == zzaklVar2.zzb) {
                            zzakg zzd25 = zzd(zzejVar);
                            zzaklVar2.zzg.put(zzd25.zza, zzd25);
                            break;
                        }
                        break;
                    case 20:
                        if (zzd4 == zzaklVar2.zza) {
                            zzejVar.zzn(4);
                            boolean zzp2 = zzejVar.zzp();
                            zzejVar.zzn(3);
                            int zzd26 = zzejVar.zzd(16);
                            int zzd27 = zzejVar.zzd(16);
                            if (zzp2) {
                                int zzd28 = zzejVar.zzd(16);
                                i19 = zzejVar.zzd(16);
                                i22 = zzejVar.zzd(16);
                                i20 = zzejVar.zzd(16);
                                i21 = zzd28;
                            } else {
                                i19 = zzd26;
                                i20 = zzd27;
                                i21 = 0;
                                i22 = 0;
                            }
                            zzaklVar2.zzh = new zzakf(zzd26, zzd27, i21, i19, i22, i20);
                            break;
                        }
                        break;
                }
                zzejVar.zzo(zzb2 - zzejVar.zzb());
            }
        }
        zzakl zzaklVar3 = this.zzi;
        zzakh zzakhVar4 = zzaklVar3.zzi;
        if (zzakhVar4 == null) {
            zzajsVar = new zzajs(zzfww.zzn(), -9223372036854775807L, -9223372036854775807L);
        } else {
            zzakf zzakfVar2 = zzaklVar3.zzh;
            if (zzakfVar2 == null) {
                zzakfVar2 = this.zzg;
            }
            Bitmap bitmap = this.zzj;
            if (bitmap == null || zzakfVar2.zza + 1 != bitmap.getWidth() || zzakfVar2.zzb + 1 != this.zzj.getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(zzakfVar2.zza + 1, zzakfVar2.zzb + 1, Bitmap.Config.ARGB_8888);
                this.zzj = createBitmap;
                this.zzf.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray4 = zzakhVar4.zzc;
            int i26 = 0;
            while (i26 < sparseArray4.size()) {
                Canvas canvas = this.zzf;
                canvas.save();
                zzaki zzakiVar = (zzaki) sparseArray4.valueAt(i26);
                zzakj zzakjVar4 = (zzakj) zzaklVar3.zzc.get(sparseArray4.keyAt(i26));
                int i27 = zzakiVar.zza + zzakfVar2.zzc;
                int i28 = zzakiVar.zzb + zzakfVar2.zze;
                int i29 = zzakjVar4.zzc;
                int i30 = i27 + i29;
                int min = Math.min(i30, zzakfVar2.zzd);
                int i31 = zzakjVar4.zzd;
                int i32 = i28 + i31;
                canvas.clipRect(i27, i28, min, Math.min(i32, zzakfVar2.zzf));
                int i33 = zzakjVar4.zzf;
                zzake zzakeVar = (zzake) zzaklVar3.zzd.get(i33);
                if (zzakeVar == null && (zzakeVar = (zzake) zzaklVar3.zzf.get(i33)) == null) {
                    zzakeVar = this.zzh;
                }
                SparseArray sparseArray5 = zzakjVar4.zzj;
                SparseArray sparseArray6 = sparseArray4;
                int i34 = i30;
                int i35 = 0;
                while (i35 < sparseArray5.size()) {
                    int keyAt = sparseArray5.keyAt(i35);
                    SparseArray sparseArray7 = sparseArray5;
                    zzakk zzakkVar = (zzakk) sparseArray5.valueAt(i35);
                    int i36 = i29;
                    zzakg zzakgVar = (zzakg) zzaklVar3.zze.get(keyAt);
                    if (zzakgVar == null) {
                        zzakgVar = (zzakg) zzaklVar3.zzg.get(keyAt);
                    }
                    if (zzakgVar != null) {
                        if (zzakgVar.zzb) {
                            paint = null;
                        } else {
                            paint = this.zzd;
                        }
                        Paint paint2 = paint;
                        int i37 = zzakjVar4.zze;
                        zzaklVar = zzaklVar3;
                        int i38 = zzakkVar.zza + i27;
                        int i39 = zzakkVar.zzb + i28;
                        int i40 = i27;
                        if (i37 == 3) {
                            iArr = zzakeVar.zzd;
                        } else if (i37 == 2) {
                            iArr = zzakeVar.zzc;
                        } else {
                            iArr = zzakeVar.zzb;
                        }
                        int[] iArr2 = iArr;
                        i14 = i26;
                        i16 = i34;
                        arrayList = arrayList2;
                        zzakfVar = zzakfVar2;
                        i17 = i36;
                        i15 = i40;
                        i13 = i31;
                        zzakjVar = zzakjVar4;
                        zze(zzakgVar.zzc, iArr2, i37, i38, i39, paint2, canvas);
                        zze(zzakgVar.zzd, iArr2, i37, i38, i39 + 1, paint2, canvas);
                    } else {
                        zzaklVar = zzaklVar3;
                        zzakfVar = zzakfVar2;
                        i13 = i31;
                        i14 = i26;
                        arrayList = arrayList2;
                        i15 = i27;
                        zzakjVar = zzakjVar4;
                        i16 = i34;
                        i17 = i36;
                    }
                    i35++;
                    i27 = i15;
                    zzakjVar4 = zzakjVar;
                    i34 = i16;
                    sparseArray5 = sparseArray7;
                    zzaklVar3 = zzaklVar;
                    i26 = i14;
                    arrayList2 = arrayList;
                    zzakfVar2 = zzakfVar;
                    i31 = i13;
                    i29 = i17;
                }
                zzakl zzaklVar4 = zzaklVar3;
                zzakf zzakfVar3 = zzakfVar2;
                int i41 = i31;
                int i42 = i26;
                ArrayList arrayList3 = arrayList2;
                int i43 = i29;
                int i44 = i27;
                zzakj zzakjVar5 = zzakjVar4;
                int i45 = i34;
                float f10 = i28;
                float f11 = i44;
                if (zzakjVar5.zzb) {
                    int i46 = zzakjVar5.zze;
                    if (i46 == 3) {
                        i12 = zzakeVar.zzd[zzakjVar5.zzg];
                        c12 = 2;
                    } else {
                        c12 = 2;
                        if (i46 == 2) {
                            i12 = zzakeVar.zzc[zzakjVar5.zzh];
                        } else {
                            i12 = zzakeVar.zzb[zzakjVar5.zzi];
                        }
                    }
                    Paint paint3 = this.zze;
                    paint3.setColor(i12);
                    float f12 = i32;
                    float f13 = i45;
                    c10 = c12;
                    c11 = 3;
                    canvas.drawRect(f11, f10, f13, f12, paint3);
                } else {
                    c10 = 2;
                    c11 = 3;
                }
                zzcs zzcsVar = new zzcs();
                zzcsVar.zzc(Bitmap.createBitmap(this.zzj, i44, i28, i43, i41));
                zzakfVar2 = zzakfVar3;
                float f14 = zzakfVar2.zza;
                zzcsVar.zzh(f11 / f14);
                zzcsVar.zzi(0);
                float f15 = zzakfVar2.zzb;
                zzcsVar.zze(f10 / f15, 0);
                zzcsVar.zzf(0);
                zzcsVar.zzk(i43 / f14);
                zzcsVar.zzd(i41 / f15);
                arrayList3.add(zzcsVar.zzp());
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                sparseArray4 = sparseArray6;
                arrayList2 = arrayList3;
                i26 = i42 + 1;
                zzaklVar3 = zzaklVar4;
            }
            zzajsVar = new zzajs(arrayList2, -9223372036854775807L, -9223372036854775807L);
        }
        zzdkVar.zza(zzajsVar);
    }
}
