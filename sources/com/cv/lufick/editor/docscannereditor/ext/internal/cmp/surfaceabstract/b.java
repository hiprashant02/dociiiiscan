package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
/* compiled from: AbstractAndroidSurfaceView.java */
/* loaded from: classes2.dex */
public abstract class b extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b implements v7.b {

    /* renamed from: f  reason: collision with root package name */
    protected g7.b f14842f;

    /* renamed from: g  reason: collision with root package name */
    protected Rect f14843g;

    public b(Context context) {
        super(context);
        this.f14842f = new g7.b();
        this.f14843g = new Rect();
        setLayerType(0, null);
        setWillNotDraw(true);
        setWillDrawUi(true);
    }

    public boolean b(l7.c cVar) {
        return false;
    }

    @Override // v7.b
    @Deprecated
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate() {
        super.invalidate();
    }

    public void n() {
        m();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f14843g.set(0, 0, i10, i11);
    }

    @Override // android.view.View
    @Deprecated
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @Deprecated
    public void postInvalidate() {
        super.postInvalidate();
    }

    public abstract /* synthetic */ void setImageRect(Rect rect);

    @Override // v7.b
    public void setTransformation(g7.b bVar) {
        this.f14842f = bVar;
        m();
    }

    @Override // v7.b
    public void d(l7.c cVar) {
    }

    @Override // v7.b
    public final View g(Context context) {
        return this;
    }

    @Override // v7.b
    @Deprecated
    public void setLayerContainerCallback(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.a aVar) {
    }
}
