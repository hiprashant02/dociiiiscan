package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.impl.y0;
import androidx.camera.core.o0;
import androidx.concurrent.futures.c;
import androidx.core.os.OperationCanceledException;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ImageAnalysisAbstractAnalyzer.java */
/* loaded from: classes.dex */
public abstract class r0 implements y0.a {

    /* renamed from: a  reason: collision with root package name */
    private o0.a f3303a;

    /* renamed from: b  reason: collision with root package name */
    private volatile int f3304b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f3305c;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f3307e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f3308f;

    /* renamed from: g  reason: collision with root package name */
    private Executor f3309g;

    /* renamed from: h  reason: collision with root package name */
    private f2 f3310h;

    /* renamed from: i  reason: collision with root package name */
    private ImageWriter f3311i;

    /* renamed from: n  reason: collision with root package name */
    ByteBuffer f3316n;

    /* renamed from: o  reason: collision with root package name */
    ByteBuffer f3317o;

    /* renamed from: p  reason: collision with root package name */
    ByteBuffer f3318p;

    /* renamed from: q  reason: collision with root package name */
    ByteBuffer f3319q;

    /* renamed from: d  reason: collision with root package name */
    private volatile int f3306d = 1;

    /* renamed from: j  reason: collision with root package name */
    private Rect f3312j = new Rect();

    /* renamed from: k  reason: collision with root package name */
    private Rect f3313k = new Rect();

    /* renamed from: l  reason: collision with root package name */
    private Matrix f3314l = new Matrix();

    /* renamed from: m  reason: collision with root package name */
    private Matrix f3315m = new Matrix();

    /* renamed from: r  reason: collision with root package name */
    private final Object f3320r = new Object();

    /* renamed from: s  reason: collision with root package name */
    protected boolean f3321s = true;

    private void h(i1 i1Var) {
        if (this.f3306d == 1) {
            if (this.f3317o == null) {
                this.f3317o = ByteBuffer.allocateDirect(i1Var.getWidth() * i1Var.getHeight());
            }
            this.f3317o.position(0);
            if (this.f3318p == null) {
                this.f3318p = ByteBuffer.allocateDirect((i1Var.getWidth() * i1Var.getHeight()) / 4);
            }
            this.f3318p.position(0);
            if (this.f3319q == null) {
                this.f3319q = ByteBuffer.allocateDirect((i1Var.getWidth() * i1Var.getHeight()) / 4);
            }
            this.f3319q.position(0);
        } else if (this.f3306d == 2 && this.f3316n == null) {
            this.f3316n = ByteBuffer.allocateDirect(i1Var.getWidth() * i1Var.getHeight() * 4);
        }
    }

    private static f2 i(int i10, int i11, int i12, int i13, int i14) {
        boolean z10;
        int i15;
        if (i12 != 90 && i12 != 270) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            i15 = i11;
        } else {
            i15 = i10;
        }
        if (!z10) {
            i10 = i11;
        }
        return new f2(k1.a(i15, i10, i13, i14));
    }

    static Matrix k(int i10, int i11, int i12, int i13, int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i10, i11), y.m.f54976a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i14);
            matrix.postConcat(y.m.c(new RectF(0.0f, 0.0f, i12, i13)));
        }
        return matrix;
    }

    static Rect l(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(i1 i1Var, Matrix matrix, i1 i1Var2, Rect rect, o0.a aVar, c.a aVar2) {
        int i10;
        if (this.f3321s) {
            androidx.camera.core.impl.i2 c10 = i1Var.Q0().c();
            long a10 = i1Var.Q0().a();
            if (this.f3307e) {
                i10 = 0;
            } else {
                i10 = this.f3304b;
            }
            g2 g2Var = new g2(i1Var2, l1.e(c10, a10, i10, matrix));
            if (!rect.isEmpty()) {
                g2Var.p(rect);
            }
            aVar.b(g2Var);
            aVar2.c(null);
            return;
        }
        aVar2.f(new OperationCanceledException("ImageAnalysis is detached"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(Executor executor, final i1 i1Var, final Matrix matrix, final i1 i1Var2, final Rect rect, final o0.a aVar, final c.a aVar2) {
        executor.execute(new Runnable() { // from class: androidx.camera.core.q0
            @Override // java.lang.Runnable
            public final void run() {
                r0.this.m(i1Var, matrix, i1Var2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    private void p(int i10, int i11, int i12, int i13) {
        Matrix k10 = k(i10, i11, i12, i13, this.f3304b);
        this.f3313k = l(this.f3312j, k10);
        this.f3315m.setConcat(this.f3314l, k10);
    }

    private void q(i1 i1Var, int i10) {
        f2 f2Var = this.f3310h;
        if (f2Var == null) {
            return;
        }
        f2Var.m();
        this.f3310h = i(i1Var.getWidth(), i1Var.getHeight(), i10, this.f3310h.d(), this.f3310h.f());
        if (this.f3306d == 1) {
            ImageWriter imageWriter = this.f3311i;
            if (imageWriter != null) {
                b0.a.a(imageWriter);
            }
            this.f3311i = b0.a.c(this.f3310h.a(), this.f3310h.f());
        }
    }

    @Override // androidx.camera.core.impl.y0.a
    public void a(androidx.camera.core.impl.y0 y0Var) {
        try {
            i1 d10 = d(y0Var);
            if (d10 != null) {
                o(d10);
            }
        } catch (IllegalStateException e10) {
            n1.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    abstract i1 d(androidx.camera.core.impl.y0 y0Var);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.common.util.concurrent.f<java.lang.Void> e(final androidx.camera.core.i1 r15) {
        /*
            Method dump skipped, instructions count: 195
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.r0.e(androidx.camera.core.i1):com.google.common.util.concurrent.f");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f3321s = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void g();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        this.f3321s = false;
        g();
    }

    abstract void o(i1 i1Var);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(Executor executor, o0.a aVar) {
        if (aVar == null) {
            g();
        }
        synchronized (this.f3320r) {
            this.f3303a = aVar;
            this.f3309g = executor;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(boolean z10) {
        this.f3308f = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(int i10) {
        this.f3306d = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(boolean z10) {
        this.f3307e = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(f2 f2Var) {
        synchronized (this.f3320r) {
            this.f3310h = f2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(int i10) {
        this.f3304b = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(Matrix matrix) {
        synchronized (this.f3320r) {
            this.f3314l = matrix;
            this.f3315m = new Matrix(this.f3314l);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(Rect rect) {
        synchronized (this.f3320r) {
            this.f3312j = rect;
            this.f3313k = new Rect(this.f3312j);
        }
    }
}
