package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.n1;
import androidx.camera.core.t2;
import androidx.camera.view.m;
import androidx.concurrent.futures.c;
import com.ironsource.b9;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TextureViewImplementation.java */
/* loaded from: classes.dex */
public final class b0 extends m {

    /* renamed from: e  reason: collision with root package name */
    TextureView f3498e;

    /* renamed from: f  reason: collision with root package name */
    SurfaceTexture f3499f;

    /* renamed from: g  reason: collision with root package name */
    com.google.common.util.concurrent.f<t2.g> f3500g;

    /* renamed from: h  reason: collision with root package name */
    t2 f3501h;

    /* renamed from: i  reason: collision with root package name */
    boolean f3502i;

    /* renamed from: j  reason: collision with root package name */
    SurfaceTexture f3503j;

    /* renamed from: k  reason: collision with root package name */
    AtomicReference<c.a<Void>> f3504k;

    /* renamed from: l  reason: collision with root package name */
    m.a f3505l;

    /* renamed from: m  reason: collision with root package name */
    Executor f3506m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TextureViewImplementation.java */
    /* loaded from: classes.dex */
    public class a implements TextureView.SurfaceTextureListener {

        /* compiled from: TextureViewImplementation.java */
        /* renamed from: androidx.camera.view.b0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0036a implements z.c<t2.g> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ SurfaceTexture f3508a;

            C0036a(SurfaceTexture surfaceTexture) {
                this.f3508a = surfaceTexture;
            }

            @Override // z.c
            public void a(Throwable th2) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th2);
            }

            @Override // z.c
            /* renamed from: b */
            public void onSuccess(t2.g gVar) {
                boolean z10;
                if (gVar.a() != 3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                androidx.core.util.i.j(z10, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                n1.a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.f3508a.release();
                b0 b0Var = b0.this;
                if (b0Var.f3503j != null) {
                    b0Var.f3503j = null;
                }
            }
        }

        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            n1.a("TextureViewImpl", "SurfaceTexture available. Size: " + i10 + "x" + i11);
            b0 b0Var = b0.this;
            b0Var.f3499f = surfaceTexture;
            if (b0Var.f3500g != null) {
                androidx.core.util.i.g(b0Var.f3501h);
                n1.a("TextureViewImpl", "Surface invalidated " + b0.this.f3501h);
                b0.this.f3501h.m().d();
                return;
            }
            b0Var.u();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            b0 b0Var = b0.this;
            b0Var.f3499f = null;
            com.google.common.util.concurrent.f<t2.g> fVar = b0Var.f3500g;
            if (fVar != null) {
                z.n.j(fVar, new C0036a(surfaceTexture), androidx.core.content.b.getMainExecutor(b0.this.f3498e.getContext()));
                b0.this.f3503j = surfaceTexture;
                return false;
            }
            n1.a("TextureViewImpl", "SurfaceTexture about to be destroyed");
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            n1.a("TextureViewImpl", "SurfaceTexture size changed: " + i10 + "x" + i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            c.a<Void> andSet = b0.this.f3504k.getAndSet(null);
            if (andSet != null) {
                andSet.c(null);
            }
            b0.this.getClass();
            Executor executor = b0.this.f3506m;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(FrameLayout frameLayout, f fVar) {
        super(frameLayout, fVar);
        this.f3502i = false;
        this.f3504k = new AtomicReference<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(t2 t2Var) {
        t2 t2Var2 = this.f3501h;
        if (t2Var2 != null && t2Var2 == t2Var) {
            this.f3501h = null;
            this.f3500g = null;
        }
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p(Surface surface, final c.a aVar) {
        n1.a("TextureViewImpl", "Surface set on Preview.");
        t2 t2Var = this.f3501h;
        Executor a10 = androidx.camera.core.impl.utils.executor.a.a();
        Objects.requireNonNull(aVar);
        t2Var.B(surface, a10, new androidx.core.util.a() { // from class: androidx.camera.view.a0
            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                c.a.this.c((t2.g) obj);
            }
        });
        return "provideSurface[request=" + this.f3501h + " surface=" + surface + b9.i.f23668e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(Surface surface, com.google.common.util.concurrent.f fVar, t2 t2Var) {
        n1.a("TextureViewImpl", "Safe to release surface.");
        s();
        surface.release();
        if (this.f3500g == fVar) {
            this.f3500g = null;
        }
        if (this.f3501h == t2Var) {
            this.f3501h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(c.a aVar) {
        this.f3504k.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    private void s() {
        m.a aVar = this.f3505l;
        if (aVar != null) {
            aVar.a();
            this.f3505l = null;
        }
    }

    private void t() {
        if (this.f3502i && this.f3503j != null) {
            SurfaceTexture surfaceTexture = this.f3498e.getSurfaceTexture();
            SurfaceTexture surfaceTexture2 = this.f3503j;
            if (surfaceTexture != surfaceTexture2) {
                this.f3498e.setSurfaceTexture(surfaceTexture2);
                this.f3503j = null;
                this.f3502i = false;
            }
        }
    }

    @Override // androidx.camera.view.m
    View b() {
        return this.f3498e;
    }

    @Override // androidx.camera.view.m
    Bitmap c() {
        TextureView textureView = this.f3498e;
        if (textureView != null && textureView.isAvailable()) {
            return this.f3498e.getBitmap();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.view.m
    public void d() {
        t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.view.m
    public void e() {
        this.f3502i = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.view.m
    public void g(final t2 t2Var, m.a aVar) {
        this.f3547a = t2Var.o();
        this.f3505l = aVar;
        n();
        t2 t2Var2 = this.f3501h;
        if (t2Var2 != null) {
            t2Var2.E();
        }
        this.f3501h = t2Var;
        t2Var.j(androidx.core.content.b.getMainExecutor(this.f3498e.getContext()), new Runnable() { // from class: androidx.camera.view.w
            @Override // java.lang.Runnable
            public final void run() {
                b0.this.o(t2Var);
            }
        });
        u();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.view.m
    public com.google.common.util.concurrent.f<Void> i() {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.view.z
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object r10;
                r10 = b0.this.r(aVar);
                return r10;
            }
        });
    }

    public void n() {
        androidx.core.util.i.g(this.f3548b);
        androidx.core.util.i.g(this.f3547a);
        TextureView textureView = new TextureView(this.f3548b.getContext());
        this.f3498e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f3547a.getWidth(), this.f3547a.getHeight()));
        this.f3498e.setSurfaceTextureListener(new a());
        this.f3548b.removeAllViews();
        this.f3548b.addView(this.f3498e);
    }

    void u() {
        SurfaceTexture surfaceTexture;
        Size size = this.f3547a;
        if (size != null && (surfaceTexture = this.f3499f) != null && this.f3501h != null) {
            surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f3547a.getHeight());
            final Surface surface = new Surface(this.f3499f);
            final t2 t2Var = this.f3501h;
            final com.google.common.util.concurrent.f<t2.g> a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.view.x
                @Override // androidx.concurrent.futures.c.InterfaceC0040c
                public final Object a(c.a aVar) {
                    Object p10;
                    p10 = b0.this.p(surface, aVar);
                    return p10;
                }
            });
            this.f3500g = a10;
            a10.addListener(new Runnable() { // from class: androidx.camera.view.y
                @Override // java.lang.Runnable
                public final void run() {
                    b0.this.q(surface, a10, t2Var);
                }
            }, androidx.core.content.b.getMainExecutor(this.f3498e.getContext()));
            f();
        }
    }
}
