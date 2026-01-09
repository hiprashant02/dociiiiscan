package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract;

import android.content.Context;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Process;
import android.view.MotionEvent;
import android.view.View;
import b7.b;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import l7.i;
/* compiled from: AbstractGDLMainView.java */
/* loaded from: classes2.dex */
public abstract class d extends c implements v7.b, GLSurfaceView.Renderer {

    /* renamed from: i  reason: collision with root package name */
    protected g7.b f14859i;

    /* renamed from: j  reason: collision with root package name */
    protected Rect f14860j;

    /* renamed from: k  reason: collision with root package name */
    protected com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.a f14861k;

    /* renamed from: l  reason: collision with root package name */
    private volatile boolean f14862l;

    /* renamed from: m  reason: collision with root package name */
    private volatile boolean f14863m;

    /* renamed from: n  reason: collision with root package name */
    private Runnable f14864n;

    /* renamed from: o  reason: collision with root package name */
    private float f14865o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f14866p;

    /* renamed from: q  reason: collision with root package name */
    private long f14867q;

    /* renamed from: r  reason: collision with root package name */
    private b7.b f14868r;

    /* compiled from: AbstractGDLMainView.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f14863m = true;
            if (d.this.f14862l) {
                d.this.f14862l = false;
                d.this.v();
            }
        }
    }

    /* compiled from: AbstractGDLMainView.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f14870a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f14871b;

        b(int i10, int i11) {
            this.f14870a = i10;
            this.f14871b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            d7.b.f(0, 0, this.f14870a, this.f14871b);
            GLES20.glDisable(3024);
            Process.setThreadPriority(-8);
        }
    }

    public d(Context context) {
        super(context);
        this.f14859i = new g7.b();
        this.f14860j = new Rect();
        this.f14862l = false;
        this.f14863m = true;
        this.f14864n = new a();
        this.f14865o = Float.MIN_VALUE;
        this.f14866p = true;
        this.f14868r = new b7.b(2);
        setId(R.id.gdlMainView);
        setEGLConfigChooser(new b7.a(false, 2));
        setEGLContextFactory(this.f14868r);
        setRenderer(this);
        setRenderMode(0);
        setPreserveEGLContextOnPause(true);
    }

    private void w() {
        v();
    }

    @Override // v7.b
    public boolean b(l7.c cVar) {
        return false;
    }

    @Override // v7.b
    public boolean c() {
        return false;
    }

    @Override // v7.b
    public boolean f(l7.c cVar) {
        return false;
    }

    @Override // android.view.View
    @Deprecated
    public final void invalidate() {
        super.invalidate();
        v();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.c
    public void n(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.n(bVar);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        b.a a10;
        try {
            if (getStateHandler().f14757c) {
                return;
            }
            if (b7.d.f7602l && (a10 = this.f14868r.a()) != null) {
                b7.d.f7602l = false;
                i.e().f(a10.f7598b, a10.f7601e, a10.f7600d, a10.f7599c, a10.f7597a);
            }
            GLES20.glDisable(3042);
            GLES20.glDisable(2884);
            GLES20.glDisable(2929);
            float[] e10 = k2.e();
            GLES20.glClearColor(e10[0], e10[1], e10[2], e10[3]);
            GLES20.glClear(16640);
            long j10 = this.f14867q;
            long nanoTime = System.nanoTime() / 1000000;
            this.f14867q = nanoTime;
            this.f14844a.U((float) (1000 / Math.max(nanoTime - j10, 1L)));
            if (this.f14846c && this.f14860j.width() > 0 && this.f14860j.height() > 0 && this.f14844a.A() != null) {
                if (this.f14866p) {
                    t();
                    this.f14866p = false;
                }
                u();
            }
            GLES20.glFinish();
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f14860j.set(0, 0, i10, i11);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        a(new b(i10, i11));
        float f10 = this.f14865o;
        if (f10 == Float.MIN_VALUE) {
            f10 = i10 / i11;
        }
        this.f14865o = f10;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.f14866p = true;
    }

    @Override // android.view.View
    @Deprecated
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @Deprecated
    public final void postInvalidate() {
        super.postInvalidate();
        v();
    }

    public abstract /* synthetic */ void setImageRect(Rect rect);

    @Override // v7.b
    @Deprecated
    public void setLayerContainerCallback(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.a aVar) {
        this.f14861k = aVar;
    }

    @Override // v7.b
    public void setTransformation(g7.b bVar) {
        this.f14859i = bVar;
        w();
    }

    public abstract void t();

    public abstract void u();

    public void v() {
        this.f14862l |= !this.f14863m;
        if (this.f14863m) {
            this.f14863m = false;
            requestRender();
            if (this.f14845b) {
                p();
            }
            post(this.f14864n);
        }
    }

    @Override // v7.b
    public void d(l7.c cVar) {
    }

    @Override // v7.b
    public final View g(Context context) {
        return this;
    }
}
