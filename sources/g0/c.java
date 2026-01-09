package g0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.b0;
import androidx.camera.core.i2;
import androidx.camera.core.m1;
import androidx.camera.core.n1;
import androidx.camera.core.processing.util.GLUtils;
import f0.c0;
import f0.z;
import java.util.Map;
import okhttp3.internal.http2.Http2;
/* compiled from: DualOpenGlRenderer.java */
/* loaded from: classes.dex */
public final class c extends z {

    /* renamed from: n  reason: collision with root package name */
    private int f42670n = -1;

    /* renamed from: o  reason: collision with root package name */
    private int f42671o = -1;

    /* renamed from: p  reason: collision with root package name */
    private final m1 f42672p;

    /* renamed from: q  reason: collision with root package name */
    private final m1 f42673q;

    public c(m1 m1Var, m1 m1Var2) {
        this.f42672p = m1Var;
        this.f42673q = m1Var2;
    }

    private static float[] u(Size size, Size size2, m1 m1Var) {
        float[] l10 = GLUtils.l();
        float[] l11 = GLUtils.l();
        float[] l12 = GLUtils.l();
        Matrix.scaleM(l10, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        Matrix.translateM(l11, 0, m1Var.c() / m1Var.e(), m1Var.d() / m1Var.b(), 0.0f);
        Matrix.multiplyMM(l12, 0, l10, 0, l11, 0);
        return l12;
    }

    private void w(h0.f fVar, i2 i2Var, SurfaceTexture surfaceTexture, m1 m1Var, int i10, boolean z10) {
        s(i10);
        GLES20.glViewport(0, 0, fVar.c(), fVar.b());
        GLES20.glScissor(0, 0, fVar.c(), fVar.b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        i2Var.g(fArr2, fArr, z10);
        GLUtils.e eVar = (GLUtils.e) androidx.core.util.i.g(this.f42478k);
        if (eVar instanceof GLUtils.f) {
            ((GLUtils.f) eVar).h(fArr2);
        }
        eVar.e(u(new Size((int) (fVar.c() * m1Var.e()), (int) (fVar.b() * m1Var.b())), new Size(fVar.c(), fVar.b()), m1Var));
        eVar.d(m1Var.a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.g("glDrawArrays");
        GLES20.glDisable(3042);
    }

    @Override // f0.z
    public h0.d h(b0 b0Var, Map<GLUtils.InputFormat, c0> map) {
        h0.d h10 = super.h(b0Var, map);
        this.f42670n = GLUtils.p();
        this.f42671o = GLUtils.p();
        return h10;
    }

    @Override // f0.z
    public void k() {
        super.k();
        this.f42670n = -1;
        this.f42671o = -1;
    }

    public int t(boolean z10) {
        GLUtils.i(this.f42468a, true);
        GLUtils.h(this.f42470c);
        if (z10) {
            return this.f42670n;
        }
        return this.f42671o;
    }

    public void v(long j10, Surface surface, i2 i2Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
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
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
        h0.f fVar = f10;
        w(fVar, i2Var, surfaceTexture, this.f42672p, this.f42670n, true);
        w(fVar, i2Var, surfaceTexture2, this.f42673q, this.f42671o, true);
        EGLExt.eglPresentationTimeANDROID(this.f42471d, f10.a(), j10);
        if (!EGL14.eglSwapBuffers(this.f42471d, f10.a())) {
            n1.l("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
            m(surface, false);
        }
    }
}
