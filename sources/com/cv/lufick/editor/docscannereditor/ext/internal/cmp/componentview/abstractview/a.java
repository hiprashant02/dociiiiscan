package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
/* compiled from: AbstractCustomDrawableFrameView.java */
/* loaded from: classes2.dex */
public abstract class a extends FrameLayout implements com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b {

    /* renamed from: a  reason: collision with root package name */
    protected n f14153a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f14154b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f14155c;

    /* renamed from: d  reason: collision with root package name */
    protected float f14156d;

    /* renamed from: e  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b f14157e;

    public a(Context context) {
        this(context, null, 0);
    }

    protected void a(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        if (this.f14154b) {
            this.f14153a.h(this);
        } else {
            this.f14153a.g(this);
        }
    }

    protected void e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.f14153a.g(this);
    }

    protected final com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b getStateHandler() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b b10 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b.b(getContext());
        this.f14157e = b10;
        return b10;
    }

    public void j() {
        this.f14153a.b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f14155c = true;
        a(this.f14157e);
        this.f14157e.j(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14155c = false;
        this.f14157e.l(this);
        e(this.f14157e);
    }

    public void setWillDrawUi(boolean z10) {
        this.f14154b = z10;
        if (this.f14155c) {
            if (z10) {
                this.f14153a.h(this);
            } else {
                this.f14153a.g(this);
            }
        }
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14154b = false;
        this.f14155c = false;
        this.f14157e = null;
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b stateHandler = getStateHandler();
        this.f14157e = stateHandler;
        this.f14153a = (n) stateHandler.g(n.class);
        this.f14156d = getResources().getDisplayMetrics().density;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b
    public void i(Canvas canvas) {
    }
}
