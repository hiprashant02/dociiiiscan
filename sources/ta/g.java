package ta;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
/* compiled from: MatrixEvaluator.java */
/* loaded from: classes3.dex */
public class g implements TypeEvaluator<Matrix> {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f52961a = new float[9];

    /* renamed from: b  reason: collision with root package name */
    private final float[] f52962b = new float[9];

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f52963c = new Matrix();

    public Matrix a(float f10, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f52961a);
        matrix2.getValues(this.f52962b);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.f52962b;
            float f11 = fArr[i10];
            float f12 = this.f52961a[i10];
            fArr[i10] = f12 + ((f11 - f12) * f10);
        }
        this.f52963c.setValues(this.f52962b);
        return this.f52963c;
    }
}
