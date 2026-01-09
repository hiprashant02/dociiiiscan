package g7;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
/* compiled from: MatrixExtended.java */
/* loaded from: classes2.dex */
public class b extends Matrix {

    /* renamed from: f  reason: collision with root package name */
    private static final float[] f43719f = {0.0f, 0.0f, 1000.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1000.0f};

    /* renamed from: g  reason: collision with root package name */
    public static final C0548b f43720g = new C0548b();

    /* renamed from: a  reason: collision with root package name */
    private Matrix f43721a;

    /* renamed from: b  reason: collision with root package name */
    private b f43722b;

    /* renamed from: c  reason: collision with root package name */
    private float[] f43723c;

    /* renamed from: d  reason: collision with root package name */
    private final float[] f43724d;

    /* renamed from: e  reason: collision with root package name */
    private float[] f43725e;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MatrixExtended.java */
    /* renamed from: g7.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0548b implements TypeEvaluator<b> {

        /* renamed from: a  reason: collision with root package name */
        private b f43726a;

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public b evaluate(float f10, b bVar, b bVar2) {
            this.f43726a.k(bVar, bVar2, f10);
            return this.f43726a;
        }

        private C0548b() {
            this.f43726a = new b();
        }
    }

    public b() {
        this.f43721a = null;
        this.f43722b = null;
        this.f43723c = new float[9];
        this.f43724d = new float[8];
        this.f43725e = new float[]{0.0f, 0.0f};
    }

    private synchronized float c(boolean z10) {
        float degrees;
        float f10;
        boolean z11 = false;
        System.arraycopy(f43719f, 0, this.f43724d, 0, 8);
        mapPoints(this.f43724d);
        float[] fArr = this.f43724d;
        float f11 = fArr[2] - fArr[0];
        float f12 = fArr[3] - fArr[1];
        float f13 = fArr[6] - fArr[4];
        float f14 = fArr[7] - fArr[5];
        degrees = (float) Math.toDegrees(Math.atan2(f12, f11));
        float degrees2 = ((float) Math.toDegrees(Math.atan2(f14, f13))) - 90.0f;
        if (degrees < 0.0f) {
            degrees += 360.0f;
        }
        if (degrees2 < 0.0f) {
            degrees2 += 360.0f;
        }
        if (Math.abs(degrees2 - degrees) > 45.0f) {
            z11 = true;
        }
        if (z10) {
            if (z11) {
                f10 = 540.0f - degrees;
                degrees = f10 % 360.0f;
            }
        } else if (z11) {
            f10 = 360.0f - degrees;
            degrees = f10 % 360.0f;
        }
        return degrees;
    }

    public b a() {
        b bVar = this.f43722b;
        if (bVar == null) {
            bVar = new b();
            this.f43722b = bVar;
        }
        invert(bVar);
        return bVar;
    }

    public synchronized float b() {
        return c(false);
    }

    public synchronized float d() {
        return c(true);
    }

    public float e() {
        return mapRadius(1.0f);
    }

    public float[] f() {
        super.getValues(this.f43723c);
        return this.f43723c;
    }

    public boolean g() {
        getValues(this.f43723c);
        float[] fArr = this.f43723c;
        float f10 = fArr[0];
        if ((f10 >= 0.0f || fArr[4] < 0.0f) && (f10 < 0.0f || fArr[4] >= 0.0f)) {
            return false;
        }
        return true;
    }

    public synchronized void h(RectF rectF, Rect rect, boolean z10) {
        float max;
        float e10 = e();
        float b10 = b();
        float width = rectF.width() / 2.0f;
        float height = rectF.height() / 2.0f;
        Matrix matrix = this.f43721a;
        if (matrix == null) {
            matrix = new Matrix();
            this.f43721a = matrix;
        } else {
            matrix.reset();
        }
        matrix.setRotate(b10);
        matrix.mapRect(rectF);
        if (z10) {
            max = Math.min(rect.width() / rectF.width(), rect.height() / rectF.height());
        } else {
            max = Math.max(rect.width() / rectF.width(), rect.height() / rectF.height());
        }
        float f10 = e10 * max;
        float f11 = width * f10;
        float f12 = height * f10;
        this.f43725e[0] = rect.centerX();
        this.f43725e[1] = rect.centerY();
        mapPoints(this.f43725e);
        float[] fArr = this.f43725e;
        float f13 = fArr[0];
        float f14 = fArr[1];
        rectF.left = f13 - f11;
        rectF.top = f14 - f12;
        rectF.right = f13 + f11;
        rectF.bottom = f14 + f12;
    }

    public void i(RectF rectF, boolean z10) {
        float max;
        float e10 = e();
        float b10 = b();
        c K = c.K(rectF);
        Matrix matrix = new Matrix();
        matrix.setRotate(b10);
        matrix.mapRect(K);
        c K2 = c.K(rectF);
        mapRect(K2);
        if (z10) {
            max = Math.min(rectF.width() / K.width(), rectF.height() / K.height());
        } else {
            max = Math.max(rectF.width() / K.width(), rectF.height() / K.height());
        }
        float f10 = e10 * max;
        float width = (rectF.width() / 2.0f) * f10;
        float height = (rectF.height() / 2.0f) * f10;
        float centerX = K2.centerX();
        float centerY = K2.centerY();
        rectF.left = centerX - width;
        rectF.top = centerY - height;
        rectF.right = centerX + width;
        rectF.bottom = centerY + height;
        K.N();
        K2.N();
    }

    public void j(RectF rectF, boolean z10) {
        float width;
        float height;
        float[] fArr = {rectF.centerX(), rectF.centerY()};
        if (z10) {
            width = rectF.height();
        } else {
            width = rectF.width();
        }
        float mapRadius = mapRadius(width) / 2.0f;
        if (z10) {
            height = rectF.width();
        } else {
            height = rectF.height();
        }
        float mapRadius2 = mapRadius(height) / 2.0f;
        mapPoints(fArr);
        float f10 = fArr[0];
        float f11 = fArr[1];
        rectF.set(f10 - mapRadius, f11 - mapRadius2, f10 + mapRadius, f11 + mapRadius2);
    }

    public void k(b bVar, b bVar2, float f10) {
        float[] f11 = bVar.f();
        float[] f12 = bVar2.f();
        int length = f12.length;
        for (int i10 = 0; i10 < length; i10++) {
            f12[i10] = (f12[i10] * f10) + (f11[i10] * (1.0f - f10));
        }
        setValues(f12);
    }

    public void l(float f10, float f11, boolean z10, float[] fArr, float[] fArr2) {
        float f12;
        Matrix matrix = this.f43721a;
        if (matrix == null) {
            matrix = new Matrix();
            this.f43721a = matrix;
        }
        matrix.reset();
        matrix.setPolyToPoly(fArr, 0, fArr2, 0, 1);
        if (z10) {
            f12 = -f10;
        } else {
            f12 = f10;
        }
        matrix.postScale(f12, f10, fArr2[0], fArr2[1]);
        if (z10) {
            f11 = 360.0f - f11;
        }
        matrix.postRotate(f11, fArr2[0], fArr2[1]);
        set(matrix);
    }

    public b(Matrix matrix) {
        super(matrix);
        this.f43721a = null;
        this.f43722b = null;
        this.f43723c = new float[9];
        this.f43724d = new float[8];
        this.f43725e = new float[]{0.0f, 0.0f};
    }
}
