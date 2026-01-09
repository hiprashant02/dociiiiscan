package jp;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.squareup.picasso.Transformation;
import java.util.Locale;
/* compiled from: PicassoTransformations.java */
/* loaded from: classes5.dex */
public class b {

    /* compiled from: PicassoTransformations.java */
    /* loaded from: classes5.dex */
    private static class a implements Transformation {

        /* renamed from: a  reason: collision with root package name */
        private final int f47305a;

        /* renamed from: b  reason: collision with root package name */
        private final int f47306b;

        /* renamed from: c  reason: collision with root package name */
        private final int f47307c;

        a(int i10, int i11, int i12) {
            this.f47305a = i10;
            this.f47307c = i11;
            this.f47306b = i12;
        }

        private RectF a(int i10, int i11, int i12) {
            float f10 = i12;
            return new RectF(f10, f10, i10 - i12, i11 - i12);
        }

        private Paint b(Bitmap bitmap) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            return paint;
        }

        private Paint c() {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f47307c);
            return paint;
        }

        @Override // com.squareup.picasso.Transformation
        public String key() {
            return String.format(Locale.US, "rounded-%s-%s-%s", Integer.valueOf(this.f47305a), Integer.valueOf(this.f47307c), Integer.valueOf(this.f47306b));
        }

        @Override // com.squareup.picasso.Transformation
        public Bitmap transform(Bitmap bitmap) {
            if (this.f47306b > 0) {
                Canvas canvas = new Canvas(bitmap);
                Paint c10 = c();
                Path path = new Path();
                path.setFillType(Path.FillType.INVERSE_EVEN_ODD);
                RectF a10 = a(bitmap.getWidth(), bitmap.getHeight(), this.f47306b);
                int i10 = this.f47305a;
                path.addRoundRect(a10, i10, i10, Path.Direction.CW);
                canvas.drawPath(path, c10);
            }
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            Paint b10 = b(bitmap);
            RectF a11 = a(bitmap.getWidth(), bitmap.getHeight(), 0);
            int i11 = this.f47305a;
            canvas2.drawRoundRect(a11, i11, i11, b10);
            if (bitmap != createBitmap) {
                bitmap.recycle();
            }
            return createBitmap;
        }
    }

    public static Transformation a(int i10, int i11, int i12) {
        return new a(i10, i11, i12);
    }
}
