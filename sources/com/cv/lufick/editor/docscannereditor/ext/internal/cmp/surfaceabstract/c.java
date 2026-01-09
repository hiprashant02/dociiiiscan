package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract;

import android.content.Context;
import android.graphics.Canvas;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
/* compiled from: AbstractGDLMainSurfaceView.java */
/* loaded from: classes2.dex */
public abstract class c extends GLSurfaceView implements com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b, b7.c {

    /* renamed from: a  reason: collision with root package name */
    protected n f14844a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f14845b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f14846c;

    /* renamed from: d  reason: collision with root package name */
    protected float f14847d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f14848e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f14849f;

    /* renamed from: g  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b f14850g;

    /* renamed from: h  reason: collision with root package name */
    private Thread f14851h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbstractGDLMainSurfaceView.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f14852a;

        a(Runnable runnable) {
            this.f14852a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            do {
            } while (!c.this.f14848e);
            c.this.f14851h = Thread.currentThread();
            c.this.queueEvent(this.f14852a);
            if (!c.this.f14849f) {
                c.this.requestRender();
            }
        }
    }

    /* compiled from: AbstractGDLMainSurfaceView.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d7.b.a(c.this);
            c.this.f14848e = true;
        }
    }

    /* compiled from: AbstractGDLMainSurfaceView.java */
    /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0296c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f14855a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f14856b;

        RunnableC0296c(int i10, int i11) {
            this.f14855a = i10;
            this.f14856b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            d7.b.f(0, 0, this.f14855a, this.f14856b);
        }
    }

    /* compiled from: AbstractGDLMainSurfaceView.java */
    /* loaded from: classes2.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d7.b.b();
            c.this.f14848e = false;
        }
    }

    public c(Context context) {
        this(context, null, 0);
    }

    @Override // b7.c
    public void a(Runnable runnable) {
        if (Thread.currentThread() == this.f14851h) {
            do {
            } while (!this.f14848e);
            runnable.run();
        } else if (!this.f14848e) {
            new Thread(new a(runnable)).start();
        } else {
            queueEvent(runnable);
            requestRender();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b getStateHandler() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b b10 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b.b(getContext());
        this.f14850g = b10;
        return b10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void n(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        if (this.f14845b) {
            this.f14844a.h(this);
        } else {
            this.f14844a.g(this);
        }
    }

    protected void o(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.f14844a.g(this);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        n(this.f14850g);
        this.f14846c = true;
        this.f14850g.j(this);
        requestRender();
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14846c = false;
        this.f14850g.l(this);
        o(this.f14850g);
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
    }

    public void p() {
        this.f14844a.b0();
    }

    @Override // android.opengl.GLSurfaceView
    public void requestRender() {
        super.requestRender();
    }

    public void setWillDrawUi(boolean z10) {
        this.f14845b = z10;
        if (this.f14846c) {
            if (z10) {
                this.f14844a.h(this);
            } else {
                this.f14844a.g(this);
            }
        }
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        super.surfaceChanged(surfaceHolder, i10, i11, i12);
        a(new RunnableC0296c(i11, i12));
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        super.surfaceCreated(surfaceHolder);
        this.f14849f = false;
        queueEvent(new b());
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        super.surfaceDestroyed(surfaceHolder);
        this.f14849f = true;
        queueEvent(new d());
    }

    public c(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        this.f14845b = false;
        this.f14846c = false;
        this.f14848e = false;
        this.f14849f = false;
        this.f14850g = null;
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b stateHandler = getStateHandler();
        this.f14850g = stateHandler;
        this.f14844a = (n) stateHandler.g(n.class);
        this.f14847d = getResources().getDisplayMetrics().density;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b
    public void i(Canvas canvas) {
    }
}
