package com.cv.docscanner.collage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
/* compiled from: TempleteView.java */
/* loaded from: classes2.dex */
public class i {
    public static Bitmap a(Context context, String str, int i10, int i11) {
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(Math.max(i10, i11) - 60);
        Bitmap createBitmap = Bitmap.createBitmap(i11, i10, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawText(str, i11 / 2, (i10 / 2) - ((paint.descent() + paint.ascent()) / 2.0f), paint);
        return createBitmap;
    }

    public static Bitmap b(int i10, int i11) {
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setStrokeWidth(2.0f);
        Bitmap createBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(-1);
        int i12 = 0;
        for (int i13 = 0; i13 <= i10; i13++) {
            float f10 = i12;
            canvas.drawLine(f10, 0.0f, f10, 100, paint);
            i12 += 100 / i10;
        }
        int i14 = 0;
        for (int i15 = 0; i15 <= i11; i15++) {
            float f11 = i14;
            canvas.drawLine(0.0f, f11, 100, f11, paint);
            i14 += 100 / i11;
        }
        return createBitmap;
    }
}
