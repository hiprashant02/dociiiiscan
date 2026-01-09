package v7;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import l7.c;
/* compiled from: AbstractGDLSurfaceView.java */
/* loaded from: classes2.dex */
public abstract class a extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b implements b {

    /* renamed from: f  reason: collision with root package name */
    protected g7.b f53885f;

    /* renamed from: g  reason: collision with root package name */
    protected g7.b f53886g;

    /* renamed from: h  reason: collision with root package name */
    protected Rect f53887h;

    /* renamed from: i  reason: collision with root package name */
    protected com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.a f53888i;

    /* renamed from: j  reason: collision with root package name */
    private volatile boolean f53889j;

    /* renamed from: k  reason: collision with root package name */
    private volatile boolean f53890k;

    /* renamed from: l  reason: collision with root package name */
    private Runnable f53891l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f53892m;

    /* renamed from: n  reason: collision with root package name */
    boolean f53893n;

    /* renamed from: o  reason: collision with root package name */
    float f53894o;

    /* renamed from: p  reason: collision with root package name */
    float f53895p;

    /* compiled from: AbstractGDLSurfaceView.java */
    /* renamed from: v7.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0726a implements Runnable {
        RunnableC0726a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f53889j = true;
            if (a.this.f53890k) {
                a.this.f53890k = false;
                a.this.u();
            }
        }
    }

    public a(Context context) {
        super(context);
        this.f53893n = false;
        this.f53885f = new g7.b();
        this.f53886g = new g7.b();
        this.f53887h = new Rect();
        this.f53889j = true;
        this.f53890k = false;
        this.f53891l = new RunnableC0726a();
        this.f53892m = true;
    }

    public boolean b(c cVar) {
        return false;
    }

    @Override // v7.b
    public boolean c() {
        return false;
    }

    public boolean f(c cVar) {
        return false;
    }

    public int getCalculatedHeight() {
        if (s()) {
            return (int) this.f53895p;
        }
        return this.f53887h.height();
    }

    public int getCalculatedWidth() {
        if (s()) {
            return (int) this.f53894o;
        }
        return this.f53887h.width();
    }

    public float getExportHeight() {
        return this.f53895p;
    }

    public float getExportWidth() {
        return this.f53894o;
    }

    @Override // android.view.View
    @Deprecated
    public final void invalidate() {
        super.invalidate();
        u();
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
        u();
    }

    public void q(x6.a aVar, boolean z10, int i10, int i11, float f10, float f11) {
        this.f53887h.set(0, 0, i10, i11);
        this.f53893n = z10;
        this.f53894o = f10;
        this.f53895p = f11;
        if (this.f53892m) {
            r();
            this.f53892m = false;
        }
        t(aVar);
    }

    public abstract void r();

    public boolean s() {
        return this.f53893n;
    }

    public void setExportHeight(int i10) {
        this.f53895p = i10;
    }

    public void setExportMode(boolean z10) {
        this.f53893n = z10;
    }

    public void setExportWidth(float f10) {
        this.f53894o = f10;
    }

    public abstract /* synthetic */ void setImageRect(Rect rect);

    @Override // v7.b
    @Deprecated
    public void setLayerContainerCallback(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.a aVar) {
        this.f53888i = aVar;
    }

    @Override // v7.b
    public void setTransformation(g7.b bVar) {
        this.f53886g.set(bVar);
        this.f53885f.set(bVar);
        v();
    }

    protected abstract void t(x6.a aVar);

    public void u() {
        if (this.f53889j) {
            this.f53889j = false;
            if (this.f14159b) {
                m();
            }
            this.f14158a.callPreviewDirty();
            post(this.f53891l);
            return;
        }
        this.f53890k = true;
    }

    private void v() {
    }

    public void d(c cVar) {
    }

    @Override // v7.b
    public final View g(Context context) {
        return this;
    }
}
