package l7;

import android.graphics.Rect;
/* compiled from: RelativeContext.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final Rect f48359a;

    /* renamed from: b  reason: collision with root package name */
    private double f48360b;

    /* renamed from: c  reason: collision with root package name */
    private double f48361c;

    /* renamed from: d  reason: collision with root package name */
    private double f48362d;

    /* renamed from: e  reason: collision with root package name */
    private double f48363e;

    /* renamed from: f  reason: collision with root package name */
    private double f48364f;

    public g(Rect rect) {
        this.f48360b = 0.0d;
        this.f48361c = 0.0d;
        this.f48362d = 0.0d;
        this.f48363e = 0.0d;
        this.f48364f = 0.0d;
        this.f48359a = rect;
        this.f48360b = rect.width();
        double height = rect.height();
        this.f48361c = height;
        this.f48362d = Math.max(this.f48360b, height);
        this.f48363e = rect.left;
        this.f48364f = rect.top;
    }

    public float[] a(float[] fArr) {
        fArr[0] = (float) h(fArr[0]);
        fArr[1] = (float) i(fArr[1]);
        return fArr;
    }

    public float[] b(float[] fArr) {
        fArr[0] = (float) d(fArr[0]);
        fArr[1] = (float) e(fArr[1]);
        return fArr;
    }

    public double c(double d10) {
        return d10 * this.f48362d;
    }

    public double d(double d10) {
        return (d10 * this.f48360b) + this.f48363e;
    }

    public double e(double d10) {
        return (d10 * this.f48361c) + this.f48364f;
    }

    public float[] f(float[] fArr) {
        fArr[0] = (float) h(fArr[0]);
        fArr[1] = (float) i(fArr[1]);
        return fArr;
    }

    public double g(double d10) {
        return d10 / this.f48362d;
    }

    public double h(double d10) {
        return (d10 - this.f48363e) / this.f48360b;
    }

    public double i(double d10) {
        return (d10 - this.f48364f) / this.f48361c;
    }
}
