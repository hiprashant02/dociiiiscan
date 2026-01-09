package wh;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
/* compiled from: AnimatorProxy.java */
/* loaded from: classes2.dex */
public final class a extends Animation {

    /* renamed from: q  reason: collision with root package name */
    public static final boolean f54332q;

    /* renamed from: r  reason: collision with root package name */
    private static final WeakHashMap<View, a> f54333r;

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<View> f54334a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f54336c;

    /* renamed from: e  reason: collision with root package name */
    private float f54338e;

    /* renamed from: f  reason: collision with root package name */
    private float f54339f;

    /* renamed from: g  reason: collision with root package name */
    private float f54340g;

    /* renamed from: h  reason: collision with root package name */
    private float f54341h;

    /* renamed from: i  reason: collision with root package name */
    private float f54342i;

    /* renamed from: l  reason: collision with root package name */
    private float f54345l;

    /* renamed from: m  reason: collision with root package name */
    private float f54346m;

    /* renamed from: b  reason: collision with root package name */
    private final Camera f54335b = new Camera();

    /* renamed from: d  reason: collision with root package name */
    private float f54337d = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private float f54343j = 1.0f;

    /* renamed from: k  reason: collision with root package name */
    private float f54344k = 1.0f;

    /* renamed from: n  reason: collision with root package name */
    private final RectF f54347n = new RectF();

    /* renamed from: o  reason: collision with root package name */
    private final RectF f54348o = new RectF();

    /* renamed from: p  reason: collision with root package name */
    private final Matrix f54349p = new Matrix();

    static {
        boolean z10;
        if (Integer.valueOf(Build.VERSION.SDK).intValue() < 11) {
            z10 = true;
        } else {
            z10 = false;
        }
        f54332q = z10;
        f54333r = new WeakHashMap<>();
    }

    private a(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f54334a = new WeakReference<>(view);
    }

    private void F(Matrix matrix, View view) {
        float f10;
        float f11;
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z10 = this.f54336c;
        if (z10) {
            f10 = this.f54338e;
        } else {
            f10 = width / 2.0f;
        }
        if (z10) {
            f11 = this.f54339f;
        } else {
            f11 = height / 2.0f;
        }
        float f12 = this.f54340g;
        float f13 = this.f54341h;
        float f14 = this.f54342i;
        if (f12 != 0.0f || f13 != 0.0f || f14 != 0.0f) {
            Camera camera = this.f54335b;
            camera.save();
            camera.rotateX(f12);
            camera.rotateY(f13);
            camera.rotateZ(-f14);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f10, -f11);
            matrix.postTranslate(f10, f11);
        }
        float f15 = this.f54343j;
        float f16 = this.f54344k;
        if (f15 != 1.0f || f16 != 1.0f) {
            matrix.postScale(f15, f16);
            matrix.postTranslate((-(f10 / width)) * ((f15 * width) - width), (-(f11 / height)) * ((f16 * height) - height));
        }
        matrix.postTranslate(this.f54345l, this.f54346m);
    }

    public static a G(View view) {
        WeakHashMap<View, a> weakHashMap = f54333r;
        a aVar = weakHashMap.get(view);
        if (aVar == null || aVar != view.getAnimation()) {
            a aVar2 = new a(view);
            weakHashMap.put(view, aVar2);
            return aVar2;
        }
        return aVar;
    }

    private void a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f54349p;
        matrix.reset();
        F(matrix, view);
        this.f54349p.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f10 = rectF.right;
        float f11 = rectF.left;
        if (f10 < f11) {
            rectF.right = f11;
            rectF.left = f10;
        }
        float f12 = rectF.bottom;
        float f13 = rectF.top;
        if (f12 < f13) {
            rectF.top = f12;
            rectF.bottom = f13;
        }
    }

    private void r() {
        View view = this.f54334a.get();
        if (view != null && view.getParent() != null) {
            RectF rectF = this.f54348o;
            a(rectF, view);
            rectF.union(this.f54347n);
            ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
    }

    private void s() {
        View view = this.f54334a.get();
        if (view != null) {
            a(this.f54347n, view);
        }
    }

    public void A(float f10) {
        if (this.f54344k != f10) {
            s();
            this.f54344k = f10;
            r();
        }
    }

    public void B(float f10) {
        if (this.f54345l != f10) {
            s();
            this.f54345l = f10;
            r();
        }
    }

    public void C(float f10) {
        if (this.f54346m != f10) {
            s();
            this.f54346m = f10;
            r();
        }
    }

    public void D(float f10) {
        View view = this.f54334a.get();
        if (view != null) {
            B(f10 - view.getLeft());
        }
    }

    public void E(float f10) {
        View view = this.f54334a.get();
        if (view != null) {
            C(f10 - view.getTop());
        }
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f10, Transformation transformation) {
        View view = this.f54334a.get();
        if (view != null) {
            transformation.setAlpha(this.f54337d);
            F(transformation.getMatrix(), view);
        }
    }

    public float b() {
        return this.f54337d;
    }

    public float c() {
        return this.f54338e;
    }

    public float d() {
        return this.f54339f;
    }

    public float e() {
        return this.f54342i;
    }

    public float g() {
        return this.f54340g;
    }

    public float h() {
        return this.f54341h;
    }

    public float i() {
        return this.f54343j;
    }

    public float j() {
        return this.f54344k;
    }

    public int k() {
        View view = this.f54334a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    public int l() {
        View view = this.f54334a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    public float m() {
        return this.f54345l;
    }

    public float o() {
        return this.f54346m;
    }

    public float p() {
        View view = this.f54334a.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getLeft() + this.f54345l;
    }

    public float q() {
        View view = this.f54334a.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getTop() + this.f54346m;
    }

    public void t(float f10) {
        if (this.f54337d != f10) {
            this.f54337d = f10;
            View view = this.f54334a.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public void u(float f10) {
        if (!this.f54336c || this.f54338e != f10) {
            s();
            this.f54336c = true;
            this.f54338e = f10;
            r();
        }
    }

    public void v(float f10) {
        if (!this.f54336c || this.f54339f != f10) {
            s();
            this.f54336c = true;
            this.f54339f = f10;
            r();
        }
    }

    public void w(float f10) {
        if (this.f54342i != f10) {
            s();
            this.f54342i = f10;
            r();
        }
    }

    public void x(float f10) {
        if (this.f54340g != f10) {
            s();
            this.f54340g = f10;
            r();
        }
    }

    public void y(float f10) {
        if (this.f54341h != f10) {
            s();
            this.f54341h = f10;
            r();
        }
    }

    public void z(float f10) {
        if (this.f54343j != f10) {
            s();
            this.f54343j = f10;
            r();
        }
    }
}
