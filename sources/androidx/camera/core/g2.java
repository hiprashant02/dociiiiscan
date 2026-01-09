package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
/* compiled from: SettableImageProxy.java */
/* loaded from: classes.dex */
public final class g2 extends f0 {

    /* renamed from: d  reason: collision with root package name */
    private final Object f2804d;

    /* renamed from: e  reason: collision with root package name */
    private final e1 f2805e;

    /* renamed from: f  reason: collision with root package name */
    private Rect f2806f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2807g;

    /* renamed from: h  reason: collision with root package name */
    private final int f2808h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g2(i1 i1Var, e1 e1Var) {
        this(i1Var, null, e1Var);
    }

    @Override // androidx.camera.core.f0, androidx.camera.core.i1
    public e1 Q0() {
        return this.f2805e;
    }

    @Override // androidx.camera.core.f0, androidx.camera.core.i1
    public int getHeight() {
        return this.f2808h;
    }

    @Override // androidx.camera.core.f0, androidx.camera.core.i1
    public int getWidth() {
        return this.f2807g;
    }

    @Override // androidx.camera.core.f0, androidx.camera.core.i1
    public void p(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f2804d) {
            this.f2806f = rect;
        }
    }

    public g2(i1 i1Var, Size size, e1 e1Var) {
        super(i1Var);
        this.f2804d = new Object();
        if (size == null) {
            this.f2807g = super.getWidth();
            this.f2808h = super.getHeight();
        } else {
            this.f2807g = size.getWidth();
            this.f2808h = size.getHeight();
        }
        this.f2805e = e1Var;
    }
}
