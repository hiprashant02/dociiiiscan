package g0;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.camera.core.b0;
import androidx.camera.core.i2;
import androidx.camera.core.m1;
import androidx.camera.core.n1;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.core.t2;
import androidx.concurrent.futures.c;
import f0.c0;
import f0.r0;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: DualSurfaceProcessor.java */
/* loaded from: classes.dex */
public class o implements r0, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a */
    private final c f42694a;

    /* renamed from: b */
    final HandlerThread f42695b;

    /* renamed from: c */
    private final Executor f42696c;

    /* renamed from: d */
    final Handler f42697d;

    /* renamed from: e */
    private int f42698e;

    /* renamed from: f */
    private boolean f42699f;

    /* renamed from: g */
    private final AtomicBoolean f42700g;

    /* renamed from: h */
    final Map<i2, Surface> f42701h;

    /* renamed from: i */
    private SurfaceTexture f42702i;

    /* renamed from: j */
    private SurfaceTexture f42703j;

    /* compiled from: DualSurfaceProcessor.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a */
        private static jk.q<b0, m1, m1, r0> f42704a = new n();

        public static r0 a(b0 b0Var, m1 m1Var, m1 m1Var2) {
            return f42704a.invoke(b0Var, m1Var, m1Var2);
        }
    }

    public o(b0 b0Var, m1 m1Var, m1 m1Var2) {
        this(b0Var, Collections.emptyMap(), m1Var, m1Var2);
    }

    private void m() {
        if (this.f42699f && this.f42698e == 0) {
            for (i2 i2Var : this.f42701h.keySet()) {
                i2Var.close();
            }
            this.f42701h.clear();
            this.f42694a.k();
            this.f42695b.quit();
        }
    }

    private void n(Runnable runnable) {
        o(runnable, new l());
    }

    private void o(Runnable runnable, Runnable runnable2) {
        try {
            this.f42696c.execute(new m(this, runnable2, runnable));
        } catch (RejectedExecutionException e10) {
            n1.m("DualSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    private void p(b0 b0Var, Map<GLUtils.InputFormat, c0> map) {
        try {
            androidx.concurrent.futures.c.a(new h(this, b0Var, map)).get();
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

    public /* synthetic */ void r(Runnable runnable, Runnable runnable2) {
        if (this.f42699f) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    public /* synthetic */ void s(b0 b0Var, Map map, c.a aVar) {
        try {
            this.f42694a.h(b0Var, map);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    public /* synthetic */ Object t(b0 b0Var, Map map, c.a aVar) {
        n(new i(this, b0Var, map, aVar));
        return "Init GlRenderer";
    }

    public /* synthetic */ void u(SurfaceTexture surfaceTexture, Surface surface, t2.g gVar) {
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        this.f42698e--;
        m();
    }

    public /* synthetic */ void v(t2 t2Var) {
        this.f42698e++;
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f42694a.t(t2Var.r()));
        surfaceTexture.setDefaultBufferSize(t2Var.o().getWidth(), t2Var.o().getHeight());
        Surface surface = new Surface(surfaceTexture);
        t2Var.B(surface, this.f42696c, new k(this, surfaceTexture, surface));
        if (t2Var.r()) {
            this.f42702i = surfaceTexture;
            return;
        }
        this.f42703j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this, this.f42697d);
    }

    public /* synthetic */ void w(i2 i2Var, i2.b bVar) {
        i2Var.close();
        Surface remove = this.f42701h.remove(i2Var);
        if (remove != null) {
            this.f42694a.r(remove);
        }
    }

    public /* synthetic */ void x(i2 i2Var) {
        Surface p02 = i2Var.p0(this.f42696c, new j(this, i2Var));
        this.f42694a.j(p02);
        this.f42701h.put(i2Var, p02);
    }

    public /* synthetic */ void y() {
        this.f42699f = true;
        m();
    }

    @Override // androidx.camera.core.j2
    public void a(t2 t2Var) {
        if (this.f42700g.get()) {
            t2Var.E();
            return;
        }
        g gVar = new g(this, t2Var);
        Objects.requireNonNull(t2Var);
        o(gVar, new f0.m(t2Var));
    }

    @Override // androidx.camera.core.j2
    public void c(i2 i2Var) {
        if (this.f42700g.get()) {
            i2Var.close();
            return;
        }
        f fVar = new f(this, i2Var);
        Objects.requireNonNull(i2Var);
        o(fVar, new f0.k(i2Var));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (!this.f42700g.get() && (surfaceTexture2 = this.f42702i) != null && this.f42703j != null) {
            surfaceTexture2.updateTexImage();
            this.f42703j.updateTexImage();
            for (Map.Entry<i2, Surface> entry : this.f42701h.entrySet()) {
                Surface value = entry.getValue();
                i2 key = entry.getKey();
                if (key.getFormat() == 34) {
                    try {
                        this.f42694a.v(surfaceTexture.getTimestamp(), value, key, this.f42702i, this.f42703j);
                    } catch (RuntimeException e10) {
                        n1.d("DualSurfaceProcessor", "Failed to render with OpenGL.", e10);
                    }
                }
            }
        }
    }

    @Override // f0.r0
    public void release() {
        if (this.f42700g.getAndSet(true)) {
            return;
        }
        n(new e(this));
    }

    o(b0 b0Var, Map<GLUtils.InputFormat, c0> map, m1 m1Var, m1 m1Var2) {
        this.f42698e = 0;
        this.f42699f = false;
        this.f42700g = new AtomicBoolean(false);
        this.f42701h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f42695b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f42697d = handler;
        this.f42696c = androidx.camera.core.impl.utils.executor.a.e(handler);
        this.f42694a = new c(m1Var, m1Var2);
        try {
            p(b0Var, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }

    public static /* synthetic */ void q() {
    }
}
