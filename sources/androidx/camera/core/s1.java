package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;
/* compiled from: MeteringPointFactory.java */
/* loaded from: classes.dex */
public abstract class s1 {

    /* renamed from: a  reason: collision with root package name */
    private Rational f3330a;

    public s1() {
        this(null);
    }

    protected abstract PointF a(float f10, float f11);

    public final r1 b(float f10, float f11, float f12) {
        PointF a10 = a(f10, f11);
        return new r1(a10.x, a10.y, f12, this.f3330a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(Rational rational) {
        this.f3330a = rational;
    }

    public s1(Rational rational) {
        this.f3330a = rational;
    }
}
