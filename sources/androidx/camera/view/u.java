package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.n1;
import androidx.camera.core.t2;
import androidx.camera.view.m;
import androidx.camera.view.u;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SurfaceViewImplementation.java */
/* loaded from: classes.dex */
public final class u extends m {

    /* renamed from: e  reason: collision with root package name */
    SurfaceView f3569e;

    /* renamed from: f  reason: collision with root package name */
    final b f3570f;

    /* compiled from: SurfaceViewImplementation.java */
    /* loaded from: classes.dex */
    private static class a {
        static void a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SurfaceViewImplementation.java */
    /* loaded from: classes.dex */
    public class b implements SurfaceHolder.Callback {

        /* renamed from: a  reason: collision with root package name */
        private Size f3571a;

        /* renamed from: b  reason: collision with root package name */
        private t2 f3572b;

        /* renamed from: c  reason: collision with root package name */
        private t2 f3573c;

        /* renamed from: d  reason: collision with root package name */
        private m.a f3574d;

        /* renamed from: e  reason: collision with root package name */
        private Size f3575e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f3576f = false;

        /* renamed from: g  reason: collision with root package name */
        private boolean f3577g = false;

        b() {
        }

        private boolean b() {
            if (!this.f3576f && this.f3572b != null && Objects.equals(this.f3571a, this.f3575e)) {
                return true;
            }
            return false;
        }

        private void c() {
            if (this.f3572b != null) {
                n1.a("SurfaceViewImpl", "Request canceled: " + this.f3572b);
                this.f3572b.E();
            }
        }

        private void d() {
            if (this.f3572b != null) {
                n1.a("SurfaceViewImpl", "Surface closed " + this.f3572b);
                this.f3572b.m().d();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(m.a aVar, t2.g gVar) {
            n1.a("SurfaceViewImpl", "Safe to release surface.");
            if (aVar != null) {
                aVar.a();
            }
        }

        private boolean g() {
            Surface surface = u.this.f3569e.getHolder().getSurface();
            if (b()) {
                n1.a("SurfaceViewImpl", "Surface set on Preview.");
                final m.a aVar = this.f3574d;
                t2 t2Var = this.f3572b;
                Objects.requireNonNull(t2Var);
                t2Var.B(surface, androidx.core.content.b.getMainExecutor(u.this.f3569e.getContext()), new androidx.core.util.a() { // from class: androidx.camera.view.v
                    @Override // androidx.core.util.a
                    public final void accept(Object obj) {
                        u.b.e(m.a.this, (t2.g) obj);
                    }
                });
                this.f3576f = true;
                u.this.f();
                return true;
            }
            return false;
        }

        void f(t2 t2Var, m.a aVar) {
            c();
            if (this.f3577g) {
                this.f3577g = false;
                t2Var.q();
                return;
            }
            this.f3572b = t2Var;
            this.f3574d = aVar;
            Size o10 = t2Var.o();
            this.f3571a = o10;
            this.f3576f = false;
            if (!g()) {
                n1.a("SurfaceViewImpl", "Wait for new Surface creation.");
                u.this.f3569e.getHolder().setFixedSize(o10.getWidth(), o10.getHeight());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            n1.a("SurfaceViewImpl", "Surface changed. Size: " + i11 + "x" + i12);
            this.f3575e = new Size(i11, i12);
            g();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            t2 t2Var;
            n1.a("SurfaceViewImpl", "Surface created.");
            if (this.f3577g && (t2Var = this.f3573c) != null) {
                t2Var.q();
                this.f3573c = null;
                this.f3577g = false;
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            n1.a("SurfaceViewImpl", "Surface destroyed.");
            if (this.f3576f) {
                d();
            } else {
                c();
            }
            this.f3577g = true;
            t2 t2Var = this.f3572b;
            if (t2Var != null) {
                this.f3573c = t2Var;
            }
            this.f3576f = false;
            this.f3572b = null;
            this.f3574d = null;
            this.f3575e = null;
            this.f3571a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(FrameLayout frameLayout, f fVar) {
        super(frameLayout, fVar);
        this.f3570f = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(Semaphore semaphore, int i10) {
        if (i10 == 0) {
            n1.a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
        } else {
            n1.c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i10);
        }
        semaphore.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(t2 t2Var, m.a aVar) {
        this.f3570f.f(t2Var, aVar);
    }

    private static boolean o(SurfaceView surfaceView, Size size, t2 t2Var) {
        boolean equals = Objects.equals(size, t2Var.o());
        if (surfaceView != null && equals) {
            return true;
        }
        return false;
    }

    @Override // androidx.camera.view.m
    View b() {
        return this.f3569e;
    }

    @Override // androidx.camera.view.m
    Bitmap c() {
        SurfaceView surfaceView = this.f3569e;
        if (surfaceView != null && surfaceView.getHolder().getSurface() != null && this.f3569e.getHolder().getSurface().isValid()) {
            final Semaphore semaphore = new Semaphore(0);
            Bitmap createBitmap = Bitmap.createBitmap(this.f3569e.getWidth(), this.f3569e.getHeight(), Bitmap.Config.ARGB_8888);
            HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
            handlerThread.start();
            a.a(this.f3569e, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: androidx.camera.view.t
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i10) {
                    u.m(semaphore, i10);
                }
            }, new Handler(handlerThread.getLooper()));
            try {
                try {
                    if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                        n1.c("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
                    }
                } catch (InterruptedException e10) {
                    n1.d("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e10);
                }
                return createBitmap;
            } finally {
                handlerThread.quitSafely();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.view.m
    public void g(final t2 t2Var, final m.a aVar) {
        if (!o(this.f3569e, this.f3547a, t2Var)) {
            this.f3547a = t2Var.o();
            l();
        }
        if (aVar != null) {
            t2Var.j(androidx.core.content.b.getMainExecutor(this.f3569e.getContext()), new Runnable() { // from class: androidx.camera.view.r
                @Override // java.lang.Runnable
                public final void run() {
                    m.a.this.a();
                }
            });
        }
        this.f3569e.post(new Runnable() { // from class: androidx.camera.view.s
            @Override // java.lang.Runnable
            public final void run() {
                u.this.n(t2Var, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.view.m
    public com.google.common.util.concurrent.f<Void> i() {
        return z.n.p(null);
    }

    void l() {
        androidx.core.util.i.g(this.f3548b);
        androidx.core.util.i.g(this.f3547a);
        SurfaceView surfaceView = new SurfaceView(this.f3548b.getContext());
        this.f3569e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f3547a.getWidth(), this.f3547a.getHeight()));
        this.f3548b.removeAllViews();
        this.f3548b.addView(this.f3569e);
        this.f3569e.getHolder().addCallback(this.f3570f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.view.m
    public void d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.view.m
    public void e() {
    }
}
