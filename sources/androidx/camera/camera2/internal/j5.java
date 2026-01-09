package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.camera.camera2.internal.v;
import androidx.lifecycle.LiveData;
import java.util.concurrent.Executor;
import p.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ZoomControl.java */
/* loaded from: classes.dex */
public final class j5 {

    /* renamed from: a  reason: collision with root package name */
    private final v f2340a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f2341b;

    /* renamed from: c  reason: collision with root package name */
    private final k5 f2342c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.lifecycle.t<androidx.camera.core.v2> f2343d;

    /* renamed from: e  reason: collision with root package name */
    final b f2344e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2345f = false;

    /* renamed from: g  reason: collision with root package name */
    private v.c f2346g = new a();

    /* compiled from: ZoomControl.java */
    /* loaded from: classes.dex */
    class a implements v.c {
        a() {
        }

        @Override // androidx.camera.camera2.internal.v.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            j5.this.f2344e.a(totalCaptureResult);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ZoomControl.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(TotalCaptureResult totalCaptureResult);

        float b();

        void c();

        float d();

        Rect e();

        void f(a.C0657a c0657a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j5(v vVar, q.c0 c0Var, Executor executor) {
        this.f2340a = vVar;
        this.f2341b = executor;
        b b10 = b(c0Var);
        this.f2344e = b10;
        k5 k5Var = new k5(b10.d(), b10.b());
        this.f2342c = k5Var;
        k5Var.f(1.0f);
        this.f2343d = new androidx.lifecycle.t<>(a0.e.e(k5Var));
        vVar.w(this.f2346g);
    }

    private static b b(q.c0 c0Var) {
        if (f(c0Var)) {
            return new c(c0Var);
        }
        return new f3(c0Var);
    }

    private static Range<Float> d(q.c0 c0Var) {
        CameraCharacteristics.Key key;
        try {
            key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
            return (Range) c0Var.a(key);
        } catch (AssertionError e10) {
            androidx.camera.core.n1.m("ZoomControl", "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    static boolean f(q.c0 c0Var) {
        if (Build.VERSION.SDK_INT >= 30 && d(c0Var) != null) {
            return true;
        }
        return false;
    }

    private void h(androidx.camera.core.v2 v2Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f2343d.o(v2Var);
        } else {
            this.f2343d.m(v2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(a.C0657a c0657a) {
        this.f2344e.f(c0657a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Rect c() {
        return this.f2344e.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<androidx.camera.core.v2> e() {
        return this.f2343d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(boolean z10) {
        androidx.camera.core.v2 e10;
        if (this.f2345f == z10) {
            return;
        }
        this.f2345f = z10;
        if (!z10) {
            synchronized (this.f2342c) {
                this.f2342c.f(1.0f);
                e10 = a0.e.e(this.f2342c);
            }
            h(e10);
            this.f2344e.c();
            this.f2340a.q0();
        }
    }
}
