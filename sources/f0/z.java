package f0;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.n1;
import androidx.camera.core.processing.util.GLUtils;
import h0.d;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: OpenGlRenderer.java */
/* loaded from: classes.dex */
public class z {

    /* renamed from: c  reason: collision with root package name */
    protected Thread f42470c;

    /* renamed from: g  reason: collision with root package name */
    protected EGLConfig f42474g;

    /* renamed from: i  reason: collision with root package name */
    protected Surface f42476i;

    /* renamed from: a  reason: collision with root package name */
    protected final AtomicBoolean f42468a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    protected final Map<Surface, h0.f> f42469b = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    protected EGLDisplay f42471d = EGL14.EGL_NO_DISPLAY;

    /* renamed from: e  reason: collision with root package name */
    protected EGLContext f42472e = EGL14.EGL_NO_CONTEXT;

    /* renamed from: f  reason: collision with root package name */
    protected int[] f42473f = GLUtils.f3256a;

    /* renamed from: h  reason: collision with root package name */
    protected EGLSurface f42475h = EGL14.EGL_NO_SURFACE;

    /* renamed from: j  reason: collision with root package name */
    protected Map<GLUtils.InputFormat, GLUtils.e> f42477j = Collections.emptyMap();

    /* renamed from: k  reason: collision with root package name */
    protected GLUtils.e f42478k = null;

    /* renamed from: l  reason: collision with root package name */
    protected GLUtils.InputFormat f42479l = GLUtils.InputFormat.UNKNOWN;

    /* renamed from: m  reason: collision with root package name */
    private int f42480m = -1;

    private void a(int i10) {
        GLES20.glActiveTexture(33984);
        GLUtils.g("glActiveTexture");
        GLES20.glBindTexture(36197, i10);
        GLUtils.g("glBindTexture");
    }

    private void b(androidx.camera.core.b0 b0Var, d.a aVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.f42471d = eglGetDisplay;
        if (!Objects.equals(eglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            int[] iArr2 = new int[2];
            if (EGL14.eglInitialize(this.f42471d, iArr2, 0, iArr2, 1)) {
                if (aVar != null) {
                    aVar.c(iArr2[0] + "." + iArr2[1]);
                }
                if (b0Var.d()) {
                    i10 = 10;
                } else {
                    i10 = 8;
                }
                if (b0Var.d()) {
                    i11 = 2;
                } else {
                    i11 = 8;
                }
                if (b0Var.d()) {
                    i12 = 64;
                } else {
                    i12 = 4;
                }
                if (b0Var.d()) {
                    i13 = -1;
                } else {
                    i13 = 1;
                }
                int i14 = 3;
                int[] iArr3 = {12324, i10, 12323, i10, 12322, i10, 12321, i11, 12325, 0, 12326, 0, 12352, i12, 12610, i13, 12339, 5, 12344};
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (EGL14.eglChooseConfig(this.f42471d, iArr3, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                    EGLConfig eGLConfig = eGLConfigArr[0];
                    int[] iArr4 = new int[3];
                    iArr4[0] = 12440;
                    if (!b0Var.d()) {
                        i14 = 2;
                    }
                    iArr4[1] = i14;
                    iArr4[2] = 12344;
                    EGLContext eglCreateContext = EGL14.eglCreateContext(this.f42471d, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr4, 0);
                    GLUtils.f("eglCreateContext");
                    this.f42474g = eGLConfig;
                    this.f42472e = eglCreateContext;
                    EGL14.eglQueryContext(this.f42471d, eglCreateContext, 12440, new int[1], 0);
                    Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr[0]);
                    return;
                }
                throw new IllegalStateException("Unable to find a suitable EGLConfig");
            }
            this.f42471d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        throw new IllegalStateException("Unable to get EGL14 display");
    }

    private void d() {
        EGLDisplay eGLDisplay = this.f42471d;
        EGLConfig eGLConfig = this.f42474g;
        Objects.requireNonNull(eGLConfig);
        this.f42475h = GLUtils.n(eGLDisplay, eGLConfig, 1, 1);
    }

    private androidx.core.util.d<String, String> e(androidx.camera.core.b0 b0Var) {
        GLUtils.i(this.f42468a, false);
        try {
            b(b0Var, null);
            d();
            i(this.f42475h);
            String glGetString = GLES20.glGetString(7939);
            String eglQueryString = EGL14.eglQueryString(this.f42471d, 12373);
            if (glGetString == null) {
                glGetString = "";
            }
            if (eglQueryString == null) {
                eglQueryString = "";
            }
            return new androidx.core.util.d<>(glGetString, eglQueryString);
        } catch (IllegalStateException e10) {
            n1.m("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e10.getMessage(), e10);
            return new androidx.core.util.d<>("", "");
        } finally {
            l();
        }
    }

    private void l() {
        for (GLUtils.e eVar : this.f42477j.values()) {
            eVar.b();
        }
        this.f42477j = Collections.emptyMap();
        this.f42478k = null;
        if (!Objects.equals(this.f42471d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f42471d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (h0.f fVar : this.f42469b.values()) {
                if (!Objects.equals(fVar.a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f42471d, fVar.a())) {
                    GLUtils.e("eglDestroySurface");
                }
            }
            this.f42469b.clear();
            if (!Objects.equals(this.f42475h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f42471d, this.f42475h);
                this.f42475h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f42472e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f42471d, this.f42472e);
                this.f42472e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f42471d);
            this.f42471d = EGL14.EGL_NO_DISPLAY;
        }
        this.f42474g = null;
        this.f42480m = -1;
        this.f42479l = GLUtils.InputFormat.UNKNOWN;
        this.f42476i = null;
        this.f42470c = null;
    }

    private void q(ByteBuffer byteBuffer, Size size, float[] fArr) {
        boolean z10;
        if (byteBuffer.capacity() == size.getWidth() * size.getHeight() * 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.b(z10, "ByteBuffer capacity is not equal to width * height * 4.");
        androidx.core.util.i.b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int u10 = GLUtils.u();
        GLES20.glActiveTexture(33985);
        GLUtils.g("glActiveTexture");
        GLES20.glBindTexture(3553, u10);
        GLUtils.g("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        GLUtils.g("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int t10 = GLUtils.t();
        GLES20.glBindFramebuffer(36160, t10);
        GLUtils.g("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, u10, 0);
        GLUtils.g("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        GLUtils.g("glActiveTexture");
        GLES20.glBindTexture(36197, this.f42480m);
        GLUtils.g("glBindTexture");
        this.f42476i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        GLUtils.e eVar = (GLUtils.e) androidx.core.util.i.g(this.f42478k);
        if (eVar instanceof GLUtils.f) {
            ((GLUtils.f) eVar).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.g("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        GLUtils.g("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLUtils.s(u10);
        GLUtils.r(t10);
        a(this.f42480m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public h0.f c(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f42471d;
            EGLConfig eGLConfig = this.f42474g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface q10 = GLUtils.q(eGLDisplay, eGLConfig, surface, this.f42473f);
            Size x10 = GLUtils.x(this.f42471d, q10);
            return h0.f.d(q10, x10.getWidth(), x10.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e10) {
            n1.m("OpenGlRenderer", "Failed to create EGL surface: " + e10.getMessage(), e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public h0.f f(Surface surface) {
        androidx.core.util.i.j(this.f42469b.containsKey(surface), "The surface is not registered.");
        h0.f fVar = this.f42469b.get(surface);
        Objects.requireNonNull(fVar);
        return fVar;
    }

    public int g() {
        GLUtils.i(this.f42468a, true);
        GLUtils.h(this.f42470c);
        return this.f42480m;
    }

    public h0.d h(androidx.camera.core.b0 b0Var, Map<GLUtils.InputFormat, c0> map) {
        GLUtils.i(this.f42468a, false);
        d.a a10 = h0.d.a();
        try {
            if (b0Var.d()) {
                androidx.core.util.d<String, String> e10 = e(b0Var);
                String str = (String) androidx.core.util.i.g(e10.f4785a);
                String str2 = (String) androidx.core.util.i.g(e10.f4786b);
                if (!str.contains("GL_EXT_YUV_target")) {
                    n1.l("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    b0Var = androidx.camera.core.b0.f2715d;
                }
                this.f42473f = GLUtils.k(str2, b0Var);
                a10.d(str);
                a10.b(str2);
            }
            b(b0Var, a10);
            d();
            i(this.f42475h);
            a10.e(GLUtils.w());
            this.f42477j = GLUtils.o(b0Var, map);
            int p10 = GLUtils.p();
            this.f42480m = p10;
            s(p10);
            this.f42470c = Thread.currentThread();
            this.f42468a.set(true);
            return a10.a();
        } catch (IllegalArgumentException | IllegalStateException e11) {
            l();
            throw e11;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(EGLSurface eGLSurface) {
        androidx.core.util.i.g(this.f42471d);
        androidx.core.util.i.g(this.f42472e);
        if (EGL14.eglMakeCurrent(this.f42471d, eGLSurface, eGLSurface, this.f42472e)) {
            return;
        }
        throw new IllegalStateException("eglMakeCurrent failed");
    }

    public void j(Surface surface) {
        GLUtils.i(this.f42468a, true);
        GLUtils.h(this.f42470c);
        if (!this.f42469b.containsKey(surface)) {
            this.f42469b.put(surface, GLUtils.f3267l);
        }
    }

    public void k() {
        if (!this.f42468a.getAndSet(false)) {
            return;
        }
        GLUtils.h(this.f42470c);
        l();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void m(Surface surface, boolean z10) {
        h0.f put;
        if (this.f42476i == surface) {
            this.f42476i = null;
            i(this.f42475h);
        }
        if (z10) {
            put = this.f42469b.remove(surface);
        } else {
            put = this.f42469b.put(surface, GLUtils.f3267l);
        }
        if (put != null && put != GLUtils.f3267l) {
            try {
                EGL14.eglDestroySurface(this.f42471d, put.a());
            } catch (RuntimeException e10) {
                n1.m("OpenGlRenderer", "Failed to destroy EGL surface: " + e10.getMessage(), e10);
            }
        }
    }

    public void n(long j10, float[] fArr, Surface surface) {
        GLUtils.i(this.f42468a, true);
        GLUtils.h(this.f42470c);
        h0.f f10 = f(surface);
        if (f10 == GLUtils.f3267l) {
            f10 = c(surface);
            if (f10 == null) {
                return;
            }
            this.f42469b.put(surface, f10);
        }
        if (surface != this.f42476i) {
            i(f10.a());
            this.f42476i = surface;
            GLES20.glViewport(0, 0, f10.c(), f10.b());
            GLES20.glScissor(0, 0, f10.c(), f10.b());
        }
        GLUtils.e eVar = (GLUtils.e) androidx.core.util.i.g(this.f42478k);
        if (eVar instanceof GLUtils.f) {
            ((GLUtils.f) eVar).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.g("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f42471d, f10.a(), j10);
        if (!EGL14.eglSwapBuffers(this.f42471d, f10.a())) {
            n1.l("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
            m(surface, false);
        }
    }

    public void o(GLUtils.InputFormat inputFormat) {
        GLUtils.i(this.f42468a, true);
        GLUtils.h(this.f42470c);
        if (this.f42479l != inputFormat) {
            this.f42479l = inputFormat;
            s(this.f42480m);
        }
    }

    public Bitmap p(Size size, float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        q(allocateDirect, size, fArr);
        Bitmap createBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        allocateDirect.rewind();
        ImageProcessingUtil.j(createBitmap, allocateDirect, size.getWidth() * 4);
        return createBitmap;
    }

    public void r(Surface surface) {
        GLUtils.i(this.f42468a, true);
        GLUtils.h(this.f42470c);
        m(surface, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void s(int i10) {
        GLUtils.e eVar = this.f42477j.get(this.f42479l);
        if (eVar != null) {
            if (this.f42478k != eVar) {
                this.f42478k = eVar;
                eVar.f();
                Log.d("OpenGlRenderer", "Using program for input format " + this.f42479l + ": " + this.f42478k);
            }
            a(i10);
            return;
        }
        throw new IllegalStateException("Unable to configure program for input format: " + this.f42479l);
    }
}
