package com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager.a;
import com.cv.lufick.editor.docscannereditor.ext.internal.cab.models.CamFlash;
import com.cv.lufick.editor.docscannereditor.ext.internal.cab.models.CamSide;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpunits.RotationHandler;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.d;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.f;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b;
/* loaded from: classes2.dex */
public class ViewCam extends d implements a.d, RotationHandler.b {

    /* renamed from: f  reason: collision with root package name */
    private static final Paint f14063f;

    /* renamed from: g  reason: collision with root package name */
    private static final Paint f14064g;

    /* renamed from: h  reason: collision with root package name */
    private static final Rect f14065h;

    /* renamed from: c  reason: collision with root package name */
    private final com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager.a f14066c;

    /* renamed from: d  reason: collision with root package name */
    private View f14067d;

    /* renamed from: e  reason: collision with root package name */
    private f f14068e;

    /* loaded from: classes2.dex */
    public interface a {
    }

    static {
        Paint paint = new Paint();
        f14063f = paint;
        Paint paint2 = new Paint();
        f14064g = paint2;
        f14065h = new Rect();
        paint.setColor(-872415232);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(c.e().getDisplayMetrics().density * 2.0f);
        paint2.setAntiAlias(true);
    }

    public ViewCam(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpunits.RotationHandler.b
    public void a(RotationHandler.ScreenOrientation screenOrientation) {
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.d
    public void b(b bVar) {
        super.b(bVar);
        this.f14068e = (f) bVar.e(f.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.d
    public void c(b bVar) {
        super.c(bVar);
        this.f14068e = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public CamSide getCameraFacing() {
        return this.f14066c.e();
    }

    public CamFlash getFlashMode() {
        return this.f14066c.f();
    }

    public a getPreview() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.d, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            RotationHandler.c().a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.d, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!isInEditMode()) {
            RotationHandler.c().f(this);
        }
    }

    public void setOnStateChangeListener(a.d dVar) {
        this.f14066c.k(dVar);
    }

    public void setPreview(a aVar) {
        if (aVar instanceof View) {
            d();
            View view = (View) aVar;
            this.f14067d = view;
            addView(view, 0, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        throw new IllegalArgumentException("should be view");
    }

    public ViewCam(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager.a g10 = com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager.a.g();
        this.f14066c = g10;
        g10.k(this);
        setWillNotDraw(false);
    }

    public void d() {
    }
}
