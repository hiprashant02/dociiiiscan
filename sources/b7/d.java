package b7;

import com.cv.lufick.common.helper.r2;
import com.ironsource.b9;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import l7.i;
/* compiled from: GDLWorker.java */
/* loaded from: classes2.dex */
public class d extends i.e {

    /* renamed from: l  reason: collision with root package name */
    public static volatile boolean f7602l = false;

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f7603m = {12375, 1, 12374, 1, 12417, 12380, 12416, 12380, 12344};

    /* renamed from: e  reason: collision with root package name */
    private EGLContext f7604e;

    /* renamed from: f  reason: collision with root package name */
    private EGL10 f7605f;

    /* renamed from: g  reason: collision with root package name */
    private EGLConfig f7606g;

    /* renamed from: h  reason: collision with root package name */
    private EGLDisplay f7607h;

    /* renamed from: i  reason: collision with root package name */
    private volatile boolean f7608i;

    /* renamed from: j  reason: collision with root package name */
    private volatile boolean f7609j;

    /* renamed from: k  reason: collision with root package name */
    private EGLSurface f7610k;

    public d() {
        super("GDLWorker", 1);
        this.f7608i = false;
        this.f7609j = true;
    }

    private void g() {
        EGLSurface eglCreatePbufferSurface = this.f7605f.eglCreatePbufferSurface(this.f7607h, this.f7606g, f7603m);
        this.f7610k = eglCreatePbufferSurface;
        this.f7605f.eglMakeCurrent(this.f7607h, eglCreatePbufferSurface, eglCreatePbufferSurface, this.f7604e);
    }

    @Override // l7.i.e, l7.i.f
    protected void c(int i10, int i11, Object obj) {
        if (this.f7609j) {
            this.f7609j = false;
            while (!this.f7608i) {
                f7602l = true;
            }
            g();
        }
        super.c(i10, i11, obj);
    }

    @Override // l7.i.e, l7.i.f
    public void d() {
        super.d();
    }

    @Override // l7.i.e, l7.i.f
    public void f(int i10, int i11, Object obj) {
        this.f48378d = false;
        super.f(i10, i11, obj);
    }

    public synchronized void h(EGL10 egl10, EGLContext eGLContext, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10) {
        this.f7605f = egl10;
        this.f7607h = eGLDisplay;
        this.f7606g = eGLConfig;
        this.f7604e = egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, new int[]{12440, i10, 12344});
        this.f7608i = true;
        r2.k("glWorker", b9.a.f23505f);
    }
}
