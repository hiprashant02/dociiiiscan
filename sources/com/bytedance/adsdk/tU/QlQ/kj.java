package com.bytedance.adsdk.tU.QlQ;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class kj implements cD<com.bytedance.adsdk.tU.zJ.tU.LbE> {
    private int Ry;

    public kj(int i10) {
        this.Ry = i10;
    }

    @Override // com.bytedance.adsdk.tU.QlQ.cD
    /* renamed from: Ry */
    public com.bytedance.adsdk.tU.zJ.tU.LbE tU(JsonReader jsonReader, float f10) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z10) {
            jsonReader.beginArray();
        }
        while (jsonReader.hasNext()) {
            arrayList.add(Float.valueOf((float) jsonReader.nextDouble()));
        }
        if (arrayList.size() == 4 && arrayList.get(0).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add(arrayList.get(1));
            arrayList.add(arrayList.get(2));
            arrayList.add(arrayList.get(3));
            this.Ry = 2;
        }
        if (z10) {
            jsonReader.endArray();
        }
        if (this.Ry == -1) {
            this.Ry = arrayList.size() / 4;
        }
        int i10 = this.Ry;
        float[] fArr = new float[i10];
        int[] iArr = new int[i10];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.Ry * 4; i13++) {
            int i14 = i13 / 4;
            double floatValue = arrayList.get(i13).floatValue();
            int i15 = i13 % 4;
            if (i15 == 0) {
                if (i14 > 0) {
                    float f11 = (float) floatValue;
                    if (fArr[i14 - 1] >= f11) {
                        fArr[i14] = f11 + 0.01f;
                    }
                }
                fArr[i14] = (float) floatValue;
            } else if (i15 == 1) {
                i11 = (int) (floatValue * 255.0d);
            } else if (i15 == 2) {
                i12 = (int) (floatValue * 255.0d);
            } else if (i15 == 3) {
                iArr[i14] = Color.argb((int) LoaderCallbackInterface.INIT_FAILED, i11, i12, (int) (floatValue * 255.0d));
            }
        }
        return Ry(new com.bytedance.adsdk.tU.zJ.tU.LbE(fArr, iArr), arrayList);
    }

    private com.bytedance.adsdk.tU.zJ.tU.LbE Ry(com.bytedance.adsdk.tU.zJ.tU.LbE lbE, List<Float> list) {
        int i10 = this.Ry * 4;
        if (list.size() <= i10) {
            return lbE;
        }
        float[] Ry = lbE.Ry();
        int[] tU = lbE.tU();
        int size = (list.size() - i10) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i11 = 0;
        while (i10 < list.size()) {
            if (i10 % 2 == 0) {
                fArr[i11] = list.get(i10).floatValue();
            } else {
                fArr2[i11] = list.get(i10).floatValue();
                i11++;
            }
            i10++;
        }
        float[] Ry2 = Ry(lbE.Ry(), fArr);
        int length = Ry2.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            float f10 = Ry2[i12];
            int binarySearch = Arrays.binarySearch(Ry, f10);
            int binarySearch2 = Arrays.binarySearch(fArr, f10);
            if (binarySearch >= 0 && binarySearch2 <= 0) {
                iArr[i12] = Ry(f10, tU[binarySearch], fArr, fArr2);
            } else {
                if (binarySearch2 < 0) {
                    binarySearch2 = -(binarySearch2 + 1);
                }
                iArr[i12] = Ry(f10, fArr2[binarySearch2], Ry, tU);
            }
        }
        return new com.bytedance.adsdk.tU.zJ.tU.LbE(Ry2, iArr);
    }

    int Ry(float f10, float f11, float[] fArr, int[] iArr) {
        if (iArr.length >= 2 && f10 != fArr[0]) {
            for (int i10 = 1; i10 < fArr.length; i10++) {
                float f12 = fArr[i10];
                if (f12 >= f10 || i10 == fArr.length - 1) {
                    int i11 = i10 - 1;
                    float f13 = fArr[i11];
                    float f14 = (f10 - f13) / (f12 - f13);
                    int i12 = iArr[i10];
                    int i13 = iArr[i11];
                    return Color.argb((int) (f11 * 255.0f), com.bytedance.adsdk.tU.KN.tU.Ry(f14, Color.red(i13), Color.red(i12)), com.bytedance.adsdk.tU.KN.tU.Ry(f14, Color.green(i13), Color.green(i12)), com.bytedance.adsdk.tU.KN.tU.Ry(f14, Color.blue(i13), Color.blue(i12)));
                }
            }
            throw new IllegalArgumentException("Unreachable code.");
        }
        return iArr[0];
    }

    private int Ry(float f10, int i10, float[] fArr, float[] fArr2) {
        float Ry;
        if (fArr2.length >= 2 && f10 > fArr[0]) {
            for (int i11 = 1; i11 < fArr.length; i11++) {
                float f11 = fArr[i11];
                int i12 = (f11 > f10 ? 1 : (f11 == f10 ? 0 : -1));
                if (i12 >= 0 || i11 == fArr.length - 1) {
                    if (i12 <= 0) {
                        Ry = fArr2[i11];
                    } else {
                        int i13 = i11 - 1;
                        float f12 = fArr[i13];
                        Ry = com.bytedance.adsdk.tU.KN.QlQ.Ry(fArr2[i13], fArr2[i11], (f10 - f12) / (f11 - f12));
                    }
                    return Color.argb((int) (Ry * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
                }
            }
            throw new IllegalArgumentException("Unreachable code.");
        }
        return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    protected static float[] Ry(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            float f10 = i11 < fArr.length ? fArr[i11] : Float.NaN;
            float f11 = i12 < fArr2.length ? fArr2[i12] : Float.NaN;
            if (!Float.isNaN(f11) && f10 >= f11) {
                if (!Float.isNaN(f10) && f11 >= f10) {
                    fArr3[i13] = f10;
                    i11++;
                    i12++;
                    i10++;
                } else {
                    fArr3[i13] = f11;
                    i12++;
                }
            } else {
                fArr3[i13] = f10;
                i11++;
            }
        }
        return i10 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i10);
    }
}
