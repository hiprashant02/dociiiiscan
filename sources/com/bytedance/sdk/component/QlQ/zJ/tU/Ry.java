package com.bytedance.sdk.component.QlQ.zJ.tU;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class Ry {
    public static final ImageView.ScaleType Ry = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config tU = Bitmap.Config.ARGB_4444;
    private final int ISU;
    private final int KN;
    private int LbE;
    private int QlQ;
    private final ImageView.ScaleType jC;
    private final Bitmap.Config zJ;
    private final int QM = 3840;
    private final int BOt = 104857600;

    public Ry(int i10, int i11, ImageView.ScaleType scaleType, Bitmap.Config config, int i12, int i13) {
        this.zJ = config;
        this.LbE = i10;
        this.QlQ = i11;
        this.jC = scaleType;
        this.KN = i12;
        this.ISU = i13;
        Ry(i10, i11);
    }

    static int Ry(int i10, int i11, int i12, int i13, int i14, int i15) {
        double min = Math.min(i10 / i12, i11 / i13);
        if (i14 > 0 && i15 > 0) {
            min = Math.max(min, Math.min(Math.max(i10, i11) / Math.max(i14, i15), Math.min(i10, i11) / Math.min(i14, i15)));
        }
        float f10 = 1.0f;
        while (true) {
            float f11 = 2.0f * f10;
            if (f11 > min) {
                return (int) f10;
            }
            f10 = f11;
        }
    }

    private static int Ry(int i10, int i11, int i12, int i13, ImageView.ScaleType scaleType) {
        if (i10 == 0 && i11 == 0) {
            return i12;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i10 == 0 ? i12 : i10;
        } else if (i10 == 0) {
            return (int) (i12 * (i11 / i13));
        } else if (i11 == 0) {
            return i10;
        } else {
            double d10 = i13 / i12;
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                double d11 = i11;
                return ((double) i10) * d10 < d11 ? (int) (d11 / d10) : i10;
            }
            double d12 = i11;
            return ((double) i10) * d10 > d12 ? (int) (d12 / d10) : i10;
        }
    }

    public Bitmap Ry(byte[] bArr) {
        Bitmap decodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.LbE == 0 && this.QlQ == 0) {
            options.inPreferredConfig = this.zJ;
            decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i10 = options.outWidth;
            int i11 = options.outHeight;
            int Ry2 = Ry(this.LbE, this.QlQ, i10, i11, this.jC);
            int Ry3 = Ry(this.QlQ, this.LbE, i11, i10, this.jC);
            options.inJustDecodeBounds = false;
            options.inSampleSize = Ry(i10, i11, Ry2, Ry3, this.KN, this.ISU);
            decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (decodeByteArray != null && (decodeByteArray.getWidth() > Ry2 || decodeByteArray.getHeight() > Ry3)) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeByteArray, Ry2, Ry3, true);
                if (createScaledBitmap != decodeByteArray) {
                    decodeByteArray.recycle();
                }
                decodeByteArray = createScaledBitmap;
            }
        }
        if (decodeByteArray != null && decodeByteArray.getByteCount() > 104857600) {
            int width = decodeByteArray.getWidth() / 2;
            int height = decodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(decodeByteArray, width, height, true);
                if (createScaledBitmap2 != decodeByteArray) {
                    decodeByteArray.recycle();
                }
                return createScaledBitmap2;
            }
        }
        return decodeByteArray;
    }

    private void Ry(int i10, int i11) {
        if (i10 > 3840 && i11 > 3840) {
            if (i10 > i11) {
                this.LbE = 3840;
                this.QlQ = (i11 * 3840) / i10;
                return;
            }
            this.LbE = (i10 * 3840) / i11;
            this.QlQ = 3840;
        } else if (i10 > 3840) {
            this.LbE = 3840;
            this.QlQ = (i11 * 3840) / i10;
        } else if (i11 > 3840) {
            this.LbE = (i10 * 3840) / i11;
            this.QlQ = 3840;
        }
    }
}
