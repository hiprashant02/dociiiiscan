package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
/* compiled from: AbstractAndroidSurfaceFrameLayoutView.java */
/* loaded from: classes2.dex */
public abstract class a extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.a implements v7.b {

    /* renamed from: f  reason: collision with root package name */
    protected g7.b f14840f;

    /* renamed from: g  reason: collision with root package name */
    protected Rect f14841g;

    public a(Context context) {
        super(context);
        this.f14840f = new g7.b();
        this.f14841g = new Rect();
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

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f14841g.set(0, 0, i10, i11);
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

    public void setTransformation(g7.b bVar) {
        this.f14840f = bVar;
        j();
    }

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
