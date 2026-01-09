package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.s1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PreviewViewMeteringPointFactory.java */
/* loaded from: classes.dex */
public class n extends s1 {

    /* renamed from: e  reason: collision with root package name */
    static final PointF f3551e = new PointF(2.0f, 2.0f);

    /* renamed from: b  reason: collision with root package name */
    private final f f3552b;

    /* renamed from: c  reason: collision with root package name */
    private Rect f3553c = null;

    /* renamed from: d  reason: collision with root package name */
    private Matrix f3554d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(f fVar) {
        this.f3552b = fVar;
    }

    @Override // androidx.camera.core.s1
    protected PointF a(float f10, float f11) {
        float[] fArr = {f10, f11};
        synchronized (this) {
            Matrix matrix = this.f3554d;
            if (matrix == null) {
                return f3551e;
            }
            matrix.mapPoints(fArr);
            return new PointF(fArr[0], fArr[1]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Size size, int i10) {
        Rect rect;
        y.l.a();
        synchronized (this) {
            if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = this.f3553c) != null) {
                this.f3554d = this.f3552b.c(size, i10, rect);
                return;
            }
            this.f3554d = null;
        }
    }

    public void e(Rect rect) {
        c(new Rational(rect.width(), rect.height()));
        synchronized (this) {
            this.f3553c = rect;
        }
    }
}
