package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.f0;
import androidx.camera.core.impl.y0;
import java.util.concurrent.Executor;
/* compiled from: SafeCloseImageReaderProxy.java */
/* loaded from: classes.dex */
public class f2 implements androidx.camera.core.impl.y0 {

    /* renamed from: d  reason: collision with root package name */
    private final androidx.camera.core.impl.y0 f2796d;

    /* renamed from: e  reason: collision with root package name */
    private final Surface f2797e;

    /* renamed from: f  reason: collision with root package name */
    private f0.a f2798f;

    /* renamed from: a  reason: collision with root package name */
    private final Object f2793a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private int f2794b = 0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2795c = false;

    /* renamed from: g  reason: collision with root package name */
    private final f0.a f2799g = new f0.a() { // from class: androidx.camera.core.d2
        @Override // androidx.camera.core.f0.a
        public final void b(i1 i1Var) {
            f2.this.k(i1Var);
        }
    };

    public f2(androidx.camera.core.impl.y0 y0Var) {
        this.f2796d = y0Var;
        this.f2797e = y0Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(i1 i1Var) {
        f0.a aVar;
        synchronized (this.f2793a) {
            int i10 = this.f2794b - 1;
            this.f2794b = i10;
            if (this.f2795c && i10 == 0) {
                close();
            }
            aVar = this.f2798f;
        }
        if (aVar != null) {
            aVar.b(i1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(y0.a aVar, androidx.camera.core.impl.y0 y0Var) {
        aVar.a(this);
    }

    private i1 o(i1 i1Var) {
        if (i1Var != null) {
            this.f2794b++;
            h2 h2Var = new h2(i1Var);
            h2Var.b(this.f2799g);
            return h2Var;
        }
        return null;
    }

    @Override // androidx.camera.core.impl.y0
    public Surface a() {
        Surface a10;
        synchronized (this.f2793a) {
            a10 = this.f2796d.a();
        }
        return a10;
    }

    @Override // androidx.camera.core.impl.y0
    public i1 c() {
        i1 o10;
        synchronized (this.f2793a) {
            o10 = o(this.f2796d.c());
        }
        return o10;
    }

    @Override // androidx.camera.core.impl.y0
    public void close() {
        synchronized (this.f2793a) {
            Surface surface = this.f2797e;
            if (surface != null) {
                surface.release();
            }
            this.f2796d.close();
        }
    }

    @Override // androidx.camera.core.impl.y0
    public int d() {
        int d10;
        synchronized (this.f2793a) {
            d10 = this.f2796d.d();
        }
        return d10;
    }

    @Override // androidx.camera.core.impl.y0
    public void e() {
        synchronized (this.f2793a) {
            this.f2796d.e();
        }
    }

    @Override // androidx.camera.core.impl.y0
    public int f() {
        int f10;
        synchronized (this.f2793a) {
            f10 = this.f2796d.f();
        }
        return f10;
    }

    @Override // androidx.camera.core.impl.y0
    public void g(final y0.a aVar, Executor executor) {
        synchronized (this.f2793a) {
            this.f2796d.g(new y0.a() { // from class: androidx.camera.core.e2
                @Override // androidx.camera.core.impl.y0.a
                public final void a(androidx.camera.core.impl.y0 y0Var) {
                    f2.this.l(aVar, y0Var);
                }
            }, executor);
        }
    }

    @Override // androidx.camera.core.impl.y0
    public int getHeight() {
        int height;
        synchronized (this.f2793a) {
            height = this.f2796d.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.y0
    public int getWidth() {
        int width;
        synchronized (this.f2793a) {
            width = this.f2796d.getWidth();
        }
        return width;
    }

    @Override // androidx.camera.core.impl.y0
    public i1 h() {
        i1 o10;
        synchronized (this.f2793a) {
            o10 = o(this.f2796d.h());
        }
        return o10;
    }

    public int j() {
        int f10;
        synchronized (this.f2793a) {
            f10 = this.f2796d.f() - this.f2794b;
        }
        return f10;
    }

    public void m() {
        synchronized (this.f2793a) {
            this.f2795c = true;
            this.f2796d.e();
            if (this.f2794b == 0) {
                close();
            }
        }
    }

    public void n(f0.a aVar) {
        synchronized (this.f2793a) {
            this.f2798f = aVar;
        }
    }
}
