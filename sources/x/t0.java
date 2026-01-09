package x;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.d1;
import androidx.camera.core.i1;
import androidx.concurrent.futures.c;
import java.util.Objects;
import x.f1;
/* compiled from: RequestWithCallback.java */
/* loaded from: classes.dex */
public class t0 implements v0 {

    /* renamed from: a */
    private final f1 f54554a;

    /* renamed from: b */
    private final f1.a f54555b;

    /* renamed from: e */
    private c.a<Void> f54558e;

    /* renamed from: f */
    private c.a<Void> f54559f;

    /* renamed from: i */
    private com.google.common.util.concurrent.f<Void> f54562i;

    /* renamed from: g */
    private boolean f54560g = false;

    /* renamed from: h */
    private boolean f54561h = false;

    /* renamed from: c */
    private final com.google.common.util.concurrent.f<Void> f54556c = androidx.concurrent.futures.c.a(new r0(this));

    /* renamed from: d */
    private final com.google.common.util.concurrent.f<Void> f54557d = androidx.concurrent.futures.c.a(new s0(this));

    public t0(f1 f1Var, f1.a aVar) {
        this.f54554a = f1Var;
        this.f54555b = aVar;
    }

    private void j(ImageCaptureException imageCaptureException) {
        y.l.a();
        this.f54560g = true;
        com.google.common.util.concurrent.f<Void> fVar = this.f54562i;
        Objects.requireNonNull(fVar);
        fVar.cancel(true);
        this.f54558e.f(imageCaptureException);
        this.f54559f.c(null);
    }

    private void m() {
        androidx.core.util.i.j(this.f54556c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    public /* synthetic */ Object p(c.a aVar) {
        this.f54558e = aVar;
        return "CaptureCompleteFuture";
    }

    public /* synthetic */ Object q(c.a aVar) {
        this.f54559f = aVar;
        return "RequestCompleteFuture";
    }

    private void r() {
        androidx.core.util.i.j(!this.f54557d.isDone(), "The callback can only complete once.");
        this.f54559f.c(null);
    }

    private void s(ImageCaptureException imageCaptureException) {
        y.l.a();
        this.f54554a.x(imageCaptureException);
    }

    @Override // x.v0
    public void a() {
        y.l.a();
        if (!this.f54560g && !this.f54561h) {
            this.f54561h = true;
            d1.e j10 = this.f54554a.j();
            if (j10 != null) {
                j10.b();
            }
            d1.f l10 = this.f54554a.l();
            if (l10 != null) {
                l10.a();
            }
        }
    }

    @Override // x.v0
    public void b(Bitmap bitmap) {
        y.l.a();
        if (this.f54560g) {
            return;
        }
        this.f54554a.y(bitmap);
    }

    @Override // x.v0
    public void c(d1.h hVar) {
        y.l.a();
        if (this.f54560g) {
            return;
        }
        m();
        r();
        this.f54554a.z(hVar);
    }

    @Override // x.v0
    public void d(ImageCaptureException imageCaptureException) {
        y.l.a();
        if (this.f54560g) {
            return;
        }
        m();
        r();
        s(imageCaptureException);
    }

    @Override // x.v0
    public void e(i1 i1Var) {
        y.l.a();
        if (this.f54560g) {
            i1Var.close();
            return;
        }
        m();
        r();
        this.f54554a.A(i1Var);
    }

    @Override // x.v0
    public void f(ImageCaptureException imageCaptureException) {
        y.l.a();
        if (this.f54560g) {
            return;
        }
        boolean f10 = this.f54554a.f();
        if (!f10) {
            s(imageCaptureException);
        }
        r();
        this.f54558e.f(imageCaptureException);
        if (f10) {
            this.f54555b.a(this.f54554a);
        }
    }

    @Override // x.v0
    public void g() {
        y.l.a();
        if (this.f54560g) {
            return;
        }
        if (!this.f54561h) {
            a();
        }
        this.f54558e.c(null);
    }

    @Override // x.v0
    public boolean isAborted() {
        return this.f54560g;
    }

    public void k(ImageCaptureException imageCaptureException) {
        y.l.a();
        if (this.f54557d.isDone()) {
            return;
        }
        j(imageCaptureException);
        s(imageCaptureException);
    }

    public void l() {
        y.l.a();
        if (this.f54557d.isDone()) {
            return;
        }
        j(new ImageCaptureException(3, "The request is aborted silently and retried.", null));
        this.f54555b.a(this.f54554a);
    }

    public com.google.common.util.concurrent.f<Void> n() {
        y.l.a();
        return this.f54556c;
    }

    public com.google.common.util.concurrent.f<Void> o() {
        y.l.a();
        return this.f54557d;
    }

    @Override // x.v0
    public void onCaptureProcessProgressed(int i10) {
        y.l.a();
        if (this.f54560g) {
            return;
        }
        this.f54554a.w(i10);
    }

    public void t(com.google.common.util.concurrent.f<Void> fVar) {
        boolean z10;
        y.l.a();
        if (this.f54562i == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "CaptureRequestFuture can only be set once.");
        this.f54562i = fVar;
    }
}
