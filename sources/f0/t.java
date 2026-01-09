package f0;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.i2;
import androidx.camera.core.n1;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.core.t2;
import androidx.concurrent.futures.c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: DefaultSurfaceProcessor.java */
/* loaded from: classes.dex */
public class t implements r0, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a */
    private final z f42428a;

    /* renamed from: b */
    final HandlerThread f42429b;

    /* renamed from: c */
    private final Executor f42430c;

    /* renamed from: d */
    final Handler f42431d;

    /* renamed from: e */
    private final AtomicBoolean f42432e;

    /* renamed from: f */
    private final float[] f42433f;

    /* renamed from: g */
    private final float[] f42434g;

    /* renamed from: h */
    final Map<i2, Surface> f42435h;

    /* renamed from: i */
    private int f42436i;

    /* renamed from: j */
    private boolean f42437j;

    /* renamed from: k */
    private final List<b> f42438k;

    /* compiled from: DefaultSurfaceProcessor.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a */
        private static m.a<androidx.camera.core.b0, r0> f42439a = new s();

        public static r0 a(androidx.camera.core.b0 b0Var) {
            return f42439a.apply(b0Var);
        }
    }

    /* compiled from: DefaultSurfaceProcessor.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        static f0.a d(int i10, int i11, c.a<Void> aVar) {
            return new f0.a(i10, i11, aVar);
        }

        public abstract c.a<Void> a();

        public abstract int b();

        public abstract int c();
    }

    public t(androidx.camera.core.b0 b0Var) {
        this(b0Var, Collections.emptyMap());
    }

    public /* synthetic */ void A(t2 t2Var, t2.h hVar) {
        GLUtils.InputFormat inputFormat = GLUtils.InputFormat.DEFAULT;
        if (t2Var.n().d() && hVar.e()) {
            inputFormat = GLUtils.InputFormat.YUV;
        }
        this.f42428a.o(inputFormat);
    }

    public /* synthetic */ void B(t2 t2Var, SurfaceTexture surfaceTexture, Surface surface, t2.g gVar) {
        t2Var.k();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        this.f42436i--;
        q();
    }

    public /* synthetic */ void C(t2 t2Var) {
        this.f42436i++;
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f42428a.g());
        surfaceTexture.setDefaultBufferSize(t2Var.o().getWidth(), t2Var.o().getHeight());
        Surface surface = new Surface(surfaceTexture);
        t2Var.C(this.f42430c, new e(this, t2Var));
        t2Var.B(surface, this.f42430c, new f(this, t2Var, surfaceTexture, surface));
        surfaceTexture.setOnFrameAvailableListener(this, this.f42431d);
    }

    public /* synthetic */ void D(i2 i2Var, i2.b bVar) {
        i2Var.close();
        Surface remove = this.f42435h.remove(i2Var);
        if (remove != null) {
            this.f42428a.r(remove);
        }
    }

    public /* synthetic */ void E(i2 i2Var) {
        Surface p02 = i2Var.p0(this.f42430c, new g(this, i2Var));
        this.f42428a.j(p02);
        this.f42435h.put(i2Var, p02);
    }

    public /* synthetic */ void F() {
        this.f42437j = true;
        q();
    }

    public /* synthetic */ void G(b bVar) {
        this.f42438k.add(bVar);
    }

    public static /* synthetic */ void H(c.a aVar) {
        aVar.f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
    }

    public /* synthetic */ Object I(int i10, int i11, c.a aVar) {
        s(new h(this, b.d(i10, i11, aVar)), new i(aVar));
        return "DefaultSurfaceProcessor#snapshot";
    }

    private void J(xj.t<Surface, Size, float[]> tVar) {
        if (this.f42438k.isEmpty()) {
            return;
        }
        if (tVar == null) {
            t(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterator<b> it2 = this.f42438k.iterator();
            int i10 = -1;
            int i11 = -1;
            Bitmap bitmap = null;
            byte[] bArr = null;
            while (it2.hasNext()) {
                b next = it2.next();
                if (i10 != next.c() || bitmap == null) {
                    i10 = next.c();
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    bitmap = u(tVar.e(), tVar.f(), i10);
                    i11 = -1;
                }
                if (i11 != next.b()) {
                    byteArrayOutputStream.reset();
                    i11 = next.b();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, i11, byteArrayOutputStream);
                    bArr = byteArrayOutputStream.toByteArray();
                }
                Objects.requireNonNull(bArr);
                ImageProcessingUtil.q(tVar.d(), bArr);
                next.a().c(null);
                it2.remove();
            }
            byteArrayOutputStream.close();
        } catch (IOException e10) {
            t(e10);
        }
    }

    private void q() {
        if (this.f42437j && this.f42436i == 0) {
            for (i2 i2Var : this.f42435h.keySet()) {
                i2Var.close();
            }
            for (b bVar : this.f42438k) {
                bVar.a().f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f42435h.clear();
            this.f42428a.k();
            this.f42429b.quit();
        }
    }

    private void r(Runnable runnable) {
        s(runnable, new r());
    }

    private void s(Runnable runnable, Runnable runnable2) {
        try {
            this.f42430c.execute(new o(this, runnable2, runnable));
        } catch (RejectedExecutionException e10) {
            n1.m("DefaultSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    private void t(Throwable th2) {
        for (b bVar : this.f42438k) {
            bVar.a().f(th2);
        }
        this.f42438k.clear();
    }

    private Bitmap u(Size size, float[] fArr, int i10) {
        float[] fArr2 = (float[]) fArr.clone();
        y.i.c(fArr2, i10, 0.5f, 0.5f);
        y.i.d(fArr2, 0.5f);
        return this.f42428a.p(y.m.o(size, i10), fArr2);
    }

    private void v(androidx.camera.core.b0 b0Var, Map<GLUtils.InputFormat, c0> map) {
        try {
            androidx.concurrent.futures.c.a(new d(this, b0Var, map)).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
        }
    }

    public /* synthetic */ void x(Runnable runnable, Runnable runnable2) {
        if (this.f42437j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    public /* synthetic */ Object y(androidx.camera.core.b0 b0Var, Map map, c.a aVar) {
        r(new q(this, b0Var, map, aVar));
        return "Init GlRenderer";
    }

    public /* synthetic */ void z(androidx.camera.core.b0 b0Var, Map map, c.a aVar) {
        try {
            this.f42428a.h(b0Var, map);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    @Override // androidx.camera.core.j2
    public void a(t2 t2Var) {
        if (this.f42432e.get()) {
            t2Var.E();
            return;
        }
        l lVar = new l(this, t2Var);
        Objects.requireNonNull(t2Var);
        s(lVar, new m(t2Var));
    }

    @Override // f0.r0
    public com.google.common.util.concurrent.f<Void> b(int i10, int i11) {
        return z.n.B(androidx.concurrent.futures.c.a(new p(this, i10, i11)));
    }

    @Override // androidx.camera.core.j2
    public void c(i2 i2Var) {
        if (this.f42432e.get()) {
            i2Var.close();
            return;
        }
        j jVar = new j(this, i2Var);
        Objects.requireNonNull(i2Var);
        s(jVar, new k(i2Var));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        boolean z10;
        if (this.f42432e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f42433f);
        xj.t<Surface, Size, float[]> tVar = null;
        for (Map.Entry<i2, Surface> entry : this.f42435h.entrySet()) {
            Surface value = entry.getValue();
            i2 key = entry.getKey();
            key.n0(this.f42434g, this.f42433f);
            if (key.getFormat() == 34) {
                try {
                    this.f42428a.n(surfaceTexture.getTimestamp(), this.f42434g, value);
                } catch (RuntimeException e10) {
                    n1.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            } else {
                boolean z11 = true;
                if (key.getFormat() == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                androidx.core.util.i.j(z10, "Unsupported format: " + key.getFormat());
                if (tVar != null) {
                    z11 = false;
                }
                androidx.core.util.i.j(z11, "Only one JPEG output is supported.");
                tVar = new xj.t<>(value, key.getSize(), (float[]) this.f42434g.clone());
            }
        }
        try {
            J(tVar);
        } catch (RuntimeException e11) {
            t(e11);
        }
    }

    @Override // f0.r0
    public void release() {
        if (this.f42432e.getAndSet(true)) {
            return;
        }
        r(new n(this));
    }

    t(androidx.camera.core.b0 b0Var, Map<GLUtils.InputFormat, c0> map) {
        this.f42432e = new AtomicBoolean(false);
        this.f42433f = new float[16];
        this.f42434g = new float[16];
        this.f42435h = new LinkedHashMap();
        this.f42436i = 0;
        this.f42437j = false;
        this.f42438k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f42429b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f42431d = handler;
        this.f42430c = androidx.camera.core.impl.utils.executor.a.e(handler);
        this.f42428a = new z();
        try {
            v(b0Var, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }

    public static /* synthetic */ void w() {
    }
}
