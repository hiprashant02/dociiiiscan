package jb;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
/* compiled from: ShadowRenderer.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f47104i = new int[3];

    /* renamed from: j  reason: collision with root package name */
    private static final float[] f47105j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f47106k = new int[4];

    /* renamed from: l  reason: collision with root package name */
    private static final float[] f47107l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a  reason: collision with root package name */
    private final Paint f47108a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f47109b;

    /* renamed from: c  reason: collision with root package name */
    private final Paint f47110c;

    /* renamed from: d  reason: collision with root package name */
    private int f47111d;

    /* renamed from: e  reason: collision with root package name */
    private int f47112e;

    /* renamed from: f  reason: collision with root package name */
    private int f47113f;

    /* renamed from: g  reason: collision with root package name */
    private final Path f47114g;

    /* renamed from: h  reason: collision with root package name */
    private final Paint f47115h;

    public a() {
        this(-16777216);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i10, float f10, float f11) {
        boolean z10;
        if (f11 < 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        Path path = this.f47114g;
        if (z10) {
            int[] iArr = f47106k;
            iArr[0] = 0;
            iArr[1] = this.f47113f;
            iArr[2] = this.f47112e;
            iArr[3] = this.f47111d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f10, f11);
            path.close();
            float f12 = -i10;
            rectF.inset(f12, f12);
            int[] iArr2 = f47106k;
            iArr2[0] = 0;
            iArr2[1] = this.f47111d;
            iArr2[2] = this.f47112e;
            iArr2[3] = this.f47113f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f13 = 1.0f - (i10 / width);
        float[] fArr = f47107l;
        fArr[1] = f13;
        fArr[2] = ((1.0f - f13) / 2.0f) + f13;
        this.f47109b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f47106k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f47115h);
        }
        canvas.drawArc(rectF, f10, f11, true, this.f47109b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f47104i;
        iArr[0] = this.f47113f;
        iArr[1] = this.f47112e;
        iArr[2] = this.f47111d;
        Paint paint = this.f47110c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f47105j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f47110c);
        canvas.restore();
    }

    public Paint c() {
        return this.f47108a;
    }

    public void d(int i10) {
        this.f47111d = androidx.core.graphics.a.k(i10, 68);
        this.f47112e = androidx.core.graphics.a.k(i10, 20);
        this.f47113f = androidx.core.graphics.a.k(i10, 0);
        this.f47108a.setColor(this.f47111d);
    }

    public a(int i10) {
        this.f47114g = new Path();
        Paint paint = new Paint();
        this.f47115h = paint;
        this.f47108a = new Paint();
        d(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f47109b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f47110c = new Paint(paint2);
    }
}
