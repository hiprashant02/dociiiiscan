package b7;

import android.opengl.GLSurfaceView;
import com.cv.lufick.common.helper.r2;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
/* compiled from: GDLFactCtx.java */
/* loaded from: classes2.dex */
public class b implements GLSurfaceView.EGLContextFactory {

    /* renamed from: a  reason: collision with root package name */
    private final int f7595a;

    /* renamed from: b  reason: collision with root package name */
    private a f7596b;

    /* compiled from: GDLFactCtx.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f7597a;

        /* renamed from: b  reason: collision with root package name */
        public EGL10 f7598b;

        /* renamed from: c  reason: collision with root package name */
        public EGLConfig f7599c;

        /* renamed from: d  reason: collision with root package name */
        public EGLDisplay f7600d;

        /* renamed from: e  reason: collision with root package name */
        public EGLContext f7601e;
    }

    public b(int i10) {
        this.f7595a = i10;
    }

    public a a() {
        return this.f7596b;
    }

    @Override // android.opengl.GLSurfaceView.EGLContextFactory
    public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        int i10 = this.f7595a;
        EGLContext eglCreateContext = egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, i10 != 0 ? new int[]{12440, i10, 12344} : null);
        a aVar = new a();
        aVar.f7598b = egl10;
        aVar.f7600d = eGLDisplay;
        aVar.f7599c = eGLConfig;
        aVar.f7597a = this.f7595a;
        aVar.f7601e = eglCreateContext;
        this.f7596b = aVar;
        return eglCreateContext;
    }

    @Override // android.opengl.GLSurfaceView.EGLContextFactory
    public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
        if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
            return;
        }
        r2.o("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
        throw new RuntimeException("eglDestroyContext" + egl10.eglGetError());
    }
}
