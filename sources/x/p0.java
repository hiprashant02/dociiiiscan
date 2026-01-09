package x;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.d1;
import androidx.camera.core.i1;
import androidx.camera.core.impl.v1;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.n1;
import java.util.Objects;
import java.util.concurrent.Executor;
import x.b0;
import x.i;
import x.x;
/* compiled from: ProcessingNode.java */
/* loaded from: classes.dex */
public class p0 {

    /* renamed from: a */
    final Executor f54523a;

    /* renamed from: b */
    final f0.y f54524b;

    /* renamed from: c */
    private a f54525c;

    /* renamed from: d */
    private f0.a0<b, f0.b0<i1>> f54526d;

    /* renamed from: e */
    private f0.a0<x.a, f0.b0<byte[]>> f54527e;

    /* renamed from: f */
    private f0.a0<i.b, f0.b0<byte[]>> f54528f;

    /* renamed from: g */
    private f0.a0<b0.a, d1.h> f54529g;

    /* renamed from: h */
    private f0.a0<f0.b0<byte[]>, f0.b0<Bitmap>> f54530h;

    /* renamed from: i */
    private f0.a0<f0.b0<i1>, i1> f54531i;

    /* renamed from: j */
    private f0.a0<f0.b0<byte[]>, f0.b0<i1>> f54532j;

    /* renamed from: k */
    private f0.a0<f0.b0<i1>, Bitmap> f54533k;

    /* renamed from: l */
    private f0.a0<f0.b0<Bitmap>, f0.b0<Bitmap>> f54534l;

    /* renamed from: m */
    private final v1 f54535m;

    /* renamed from: n */
    private final boolean f54536n;

    /* compiled from: ProcessingNode.java */
    /* loaded from: classes.dex */
    public static abstract class a {
        public static a e(int i10, int i11) {
            return new e(new f0.u(), new f0.u(), i10, i11);
        }

        public abstract f0.u<b> a();

        public abstract int b();

        public abstract int c();

        public abstract f0.u<b> d();
    }

    /* compiled from: ProcessingNode.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public static b c(q0 q0Var, i1 i1Var) {
            return new f(q0Var, i1Var);
        }

        public abstract i1 a();

        public abstract q0 b();
    }

    public p0(Executor executor, f0.y yVar) {
        this(executor, yVar, androidx.camera.core.internal.compat.quirk.a.c());
    }

    private f0.b0<byte[]> i(f0.b0<byte[]> b0Var, int i10) {
        androidx.core.util.i.i(ImageUtil.j(b0Var.e()));
        f0.b0<Bitmap> apply = this.f54530h.apply(b0Var);
        f0.a0<f0.b0<Bitmap>, f0.b0<Bitmap>> a0Var = this.f54534l;
        if (a0Var != null) {
            apply = a0Var.apply(apply);
        }
        return this.f54528f.apply(i.b.c(apply, i10));
    }

    public /* synthetic */ void o(b bVar) {
        if (bVar.b().j()) {
            bVar.a().close();
        } else {
            this.f54523a.execute(new k0(this, bVar));
        }
    }

    public /* synthetic */ void q(b bVar) {
        if (bVar.b().j()) {
            n1.l("ProcessingNode", "The postview image is closed due to request aborted");
            bVar.a().close();
            return;
        }
        this.f54523a.execute(new j0(this, bVar));
    }

    private static void w(q0 q0Var, ImageCaptureException imageCaptureException) {
        androidx.camera.core.impl.utils.executor.a.d().execute(new o0(q0Var, imageCaptureException));
    }

    i1 r(b bVar) {
        q0 b10 = bVar.b();
        f0.b0<i1> apply = this.f54526d.apply(bVar);
        if ((apply.e() == 35 || this.f54534l != null || this.f54536n) && this.f54525c.c() == 256) {
            f0.b0<byte[]> apply2 = this.f54527e.apply(x.a.c(apply, b10.c()));
            if (this.f54534l != null) {
                apply2 = i(apply2, b10.c());
            }
            apply = this.f54532j.apply(apply2);
        }
        return this.f54531i.apply(apply);
    }

    /* renamed from: s */
    public void n(b bVar) {
        q0 b10 = bVar.b();
        try {
            if (bVar.b().k()) {
                androidx.camera.core.impl.utils.executor.a.d().execute(new m0(b10, r(bVar)));
            } else {
                androidx.camera.core.impl.utils.executor.a.d().execute(new n0(b10, t(bVar)));
            }
        } catch (ImageCaptureException e10) {
            w(b10, e10);
        } catch (OutOfMemoryError e11) {
            w(b10, new ImageCaptureException(0, "Processing failed due to low memory.", e11));
        } catch (RuntimeException e12) {
            w(b10, new ImageCaptureException(0, "Processing failed.", e12));
        }
    }

    d1.h t(b bVar) {
        int c10 = this.f54525c.c();
        androidx.core.util.i.b(ImageUtil.j(c10), String.format("On-disk capture only support JPEG and JPEG/R output formats. Output format: %s", Integer.valueOf(c10)));
        q0 b10 = bVar.b();
        f0.b0<byte[]> apply = this.f54527e.apply(x.a.c(this.f54526d.apply(bVar), b10.c()));
        if (apply.i() || this.f54534l != null) {
            apply = i(apply, b10.c());
        }
        f0.a0<b0.a, d1.h> a0Var = this.f54529g;
        d1.g d10 = b10.d();
        Objects.requireNonNull(d10);
        return a0Var.apply(b0.a.c(apply, d10));
    }

    /* renamed from: u */
    public void p(b bVar) {
        boolean z10;
        int c10 = this.f54525c.c();
        if (c10 != 35 && c10 != 256) {
            z10 = false;
        } else {
            z10 = true;
        }
        androidx.core.util.i.b(z10, String.format("Postview only support YUV and JPEG output formats. Output format: %s", Integer.valueOf(c10)));
        try {
            androidx.camera.core.impl.utils.executor.a.d().execute(new l0(bVar.b(), this.f54533k.apply(this.f54526d.apply(bVar))));
        } catch (Exception e10) {
            bVar.a().close();
            n1.d("ProcessingNode", "process postview input packet failed.", e10);
        }
    }

    public Void x(a aVar) {
        this.f54525c = aVar;
        aVar.a().a(new h0(this));
        aVar.d().a(new i0(this));
        this.f54526d = new g0();
        this.f54527e = new x(this.f54535m);
        this.f54530h = new a0();
        this.f54528f = new i();
        this.f54529g = new b0();
        this.f54531i = new d0();
        this.f54533k = new w();
        if (aVar.b() == 35 || this.f54524b != null || this.f54536n) {
            this.f54532j = new c0();
        }
        f0.y yVar = this.f54524b;
        if (yVar != null) {
            this.f54534l = new j(yVar);
            return null;
        }
        return null;
    }

    p0(Executor executor, f0.y yVar, v1 v1Var) {
        if (androidx.camera.core.internal.compat.quirk.a.b(LowMemoryQuirk.class) != null) {
            this.f54523a = androidx.camera.core.impl.utils.executor.a.f(executor);
        } else {
            this.f54523a = executor;
        }
        this.f54524b = yVar;
        this.f54535m = v1Var;
        this.f54536n = v1Var.a(IncorrectJpegMetadataQuirk.class);
    }

    public void v() {
    }
}
