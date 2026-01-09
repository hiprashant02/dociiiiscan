package f0;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.i2;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.n1;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: SurfaceOutputImpl.java */
/* loaded from: classes.dex */
public final class q0 implements i2 {

    /* renamed from: b */
    private final Surface f42410b;

    /* renamed from: c */
    private final int f42411c;

    /* renamed from: d */
    private final int f42412d;

    /* renamed from: e */
    private final Size f42413e;

    /* renamed from: f */
    private final i2.a f42414f;

    /* renamed from: g */
    private final i2.a f42415g;

    /* renamed from: h */
    private final float[] f42416h;

    /* renamed from: i */
    private final float[] f42417i;

    /* renamed from: j */
    private final float[] f42418j;

    /* renamed from: k */
    private final float[] f42419k;

    /* renamed from: l */
    private androidx.core.util.a<i2.b> f42420l;

    /* renamed from: m */
    private Executor f42421m;

    /* renamed from: p */
    private final com.google.common.util.concurrent.f<Void> f42424p;

    /* renamed from: q */
    private c.a<Void> f42425q;

    /* renamed from: r */
    private Matrix f42426r;

    /* renamed from: a */
    private final Object f42409a = new Object();

    /* renamed from: n */
    private boolean f42422n = false;

    /* renamed from: o */
    private boolean f42423o = false;

    public q0(Surface surface, int i10, int i11, Size size, i2.a aVar, i2.a aVar2, Matrix matrix) {
        float[] fArr = new float[16];
        this.f42416h = fArr;
        float[] fArr2 = new float[16];
        this.f42417i = fArr2;
        float[] fArr3 = new float[16];
        this.f42418j = fArr3;
        float[] fArr4 = new float[16];
        this.f42419k = fArr4;
        this.f42410b = surface;
        this.f42411c = i10;
        this.f42412d = i11;
        this.f42413e = size;
        this.f42414f = aVar;
        this.f42415g = aVar2;
        this.f42426r = matrix;
        d(fArr, fArr3, aVar);
        d(fArr2, fArr4, aVar2);
        this.f42424p = androidx.concurrent.futures.c.a(new o0(this));
    }

    private static void d(float[] fArr, float[] fArr2, i2.a aVar) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (aVar == null) {
            return;
        }
        y.i.d(fArr, 0.5f);
        y.i.c(fArr, aVar.e(), 0.5f, 0.5f);
        if (aVar.d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size o10 = y.m.o(aVar.c(), aVar.e());
        Matrix e10 = y.m.e(y.m.r(aVar.c()), y.m.r(o10), aVar.e(), aVar.d());
        RectF rectF = new RectF(aVar.b());
        e10.mapRect(rectF);
        android.opengl.Matrix.translateM(fArr, 0, rectF.left / o10.getWidth(), ((o10.getHeight() - rectF.height()) - rectF.top) / o10.getHeight(), 0.0f);
        android.opengl.Matrix.scaleM(fArr, 0, rectF.width() / o10.getWidth(), rectF.height() / o10.getHeight(), 1.0f);
        f(fArr2, aVar.a());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    private static void f(float[] fArr, CameraInternal cameraInternal) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        y.i.d(fArr, 0.5f);
        if (cameraInternal != null) {
            androidx.core.util.i.j(cameraInternal.o(), "Camera has no transform.");
            y.i.c(fArr, cameraInternal.c().a(), 0.5f, 0.5f);
            if (cameraInternal.k()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    public /* synthetic */ Object n(c.a aVar) {
        this.f42425q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    public /* synthetic */ void q(AtomicReference atomicReference) {
        ((androidx.core.util.a) atomicReference.get()).accept(i2.b.c(0, this));
    }

    @Override // androidx.camera.core.i2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f42409a) {
            if (!this.f42423o) {
                this.f42423o = true;
            }
        }
        this.f42425q.c(null);
    }

    @Override // androidx.camera.core.i2
    public void g(float[] fArr, float[] fArr2, boolean z10) {
        float[] fArr3;
        if (z10) {
            fArr3 = this.f42416h;
        } else {
            fArr3 = this.f42417i;
        }
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr3, 0);
    }

    @Override // androidx.camera.core.i2
    public int getFormat() {
        return this.f42412d;
    }

    @Override // androidx.camera.core.i2
    public Size getSize() {
        return this.f42413e;
    }

    public com.google.common.util.concurrent.f<Void> k() {
        return this.f42424p;
    }

    @Override // androidx.camera.core.i2
    public void n0(float[] fArr, float[] fArr2) {
        g(fArr, fArr2, true);
    }

    @Override // androidx.camera.core.i2
    public Surface p0(Executor executor, androidx.core.util.a<i2.b> aVar) {
        boolean z10;
        synchronized (this.f42409a) {
            this.f42421m = executor;
            this.f42420l = aVar;
            z10 = this.f42422n;
        }
        if (z10) {
            r();
        }
        return this.f42410b;
    }

    public void r() {
        Executor executor;
        androidx.core.util.a<i2.b> aVar;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f42409a) {
            if (this.f42421m != null && (aVar = this.f42420l) != null) {
                if (!this.f42423o) {
                    atomicReference.set(aVar);
                    executor = this.f42421m;
                    this.f42422n = false;
                }
                executor = null;
            }
            this.f42422n = true;
            executor = null;
        }
        if (executor != null) {
            try {
                executor.execute(new p0(this, atomicReference));
            } catch (RejectedExecutionException e10) {
                n1.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
            }
        }
    }
}
