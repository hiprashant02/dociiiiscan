package l7;

import android.graphics.Matrix;
import java.util.Arrays;
/* compiled from: FloatListPoint.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: d  reason: collision with root package name */
    private static final float[] f48345d = new float[0];

    /* renamed from: a  reason: collision with root package name */
    transient float[] f48346a;

    /* renamed from: b  reason: collision with root package name */
    private int f48347b;

    /* renamed from: c  reason: collision with root package name */
    protected transient int f48348c;

    public d(float[] fArr) {
        this.f48348c = 0;
        this.f48346a = Arrays.copyOf(fArr, fArr.length);
        this.f48347b = fArr.length;
    }

    private void e(int i10) {
        if (this.f48346a == f48345d) {
            i10 = Math.max(1000, i10);
        }
        f(i10);
    }

    private void f(int i10) {
        this.f48348c++;
        if (i10 - this.f48346a.length > 0) {
            i(i10);
        }
    }

    private void i(int i10) {
        int length = this.f48346a.length;
        int i11 = length + (length >> 1);
        if (i11 - i10 < 0) {
            i11 = i10;
        }
        if (i11 - 2147483639 > 0) {
            i11 = j(i10);
        }
        this.f48346a = Arrays.copyOf(this.f48346a, i11);
    }

    private static int j(int i10) {
        if (i10 >= 0) {
            if (i10 <= 2147483639) {
                return 2147483639;
            }
            return Integer.MAX_VALUE;
        }
        throw new OutOfMemoryError();
    }

    private String l(int i10) {
        return "Index: " + i10 + ", Size: " + this.f48347b;
    }

    public boolean a(float f10, float f11) {
        e(this.f48347b + 2);
        float[] fArr = this.f48346a;
        int i10 = this.f48347b;
        int i11 = i10 + 1;
        fArr[i10] = f10;
        this.f48347b = i11 + 1;
        fArr[i11] = f11;
        return true;
    }

    public boolean b(float[] fArr) {
        e(this.f48347b + 2);
        float[] fArr2 = this.f48346a;
        int i10 = this.f48347b;
        int i11 = i10 + 1;
        fArr2[i10] = fArr[0];
        this.f48347b = i11 + 1;
        fArr2[i11] = fArr[1];
        return true;
    }

    public void c() {
        this.f48348c++;
        this.f48347b = 0;
    }

    public float[] d() {
        return Arrays.copyOf(this.f48346a, this.f48347b);
    }

    public boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof d) || !this.f48346a.equals(obj))) {
            return false;
        }
        return true;
    }

    public float[] g(int i10) {
        return h(i10, new float[2]);
    }

    public float[] h(int i10, float[] fArr) {
        if (i10 < this.f48347b) {
            int i11 = i10 << 1;
            float[] fArr2 = this.f48346a;
            fArr[0] = fArr2[i11];
            fArr[1] = fArr2[i11 + 1];
            return fArr;
        }
        throw new IndexOutOfBoundsException(l(i10));
    }

    public int hashCode() {
        return this.f48346a.hashCode();
    }

    public d k(Matrix matrix) {
        matrix.mapPoints(this.f48346a);
        return this;
    }

    public int m() {
        return this.f48347b >> 1;
    }

    public float[] n() {
        return this.f48346a;
    }

    public int o() {
        return this.f48347b;
    }

    public d() {
        this.f48348c = 0;
        this.f48346a = f48345d;
    }
}
