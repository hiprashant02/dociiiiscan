package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
/* compiled from: AbstractCustomDrawableView.java */
/* loaded from: classes2.dex */
public abstract class b extends View implements com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b {

    /* renamed from: a  reason: collision with root package name */
    protected n f14158a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f14159b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f14160c;

    /* renamed from: d  reason: collision with root package name */
    protected float f14161d;

    /* renamed from: e  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b f14162e;

    public b(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b getStateHandler() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b b10 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b.b(getContext());
        this.f14162e = b10;
        return b10;
    }

    public s7.c getTexturePool() {
        return getStateHandler().h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        if (this.f14159b) {
            this.f14158a.h(this);
        } else {
            this.f14158a.g(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.f14158a.g(this);
    }

    public void m() {
        this.f14158a.b0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f14160c = true;
        k(this.f14162e);
        this.f14162e.j(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14160c = false;
        this.f14162e.l(this);
        l(this.f14162e);
    }

    public void setWillDrawUi(boolean z10) {
        this.f14159b = z10;
        if (this.f14160c) {
            if (z10) {
                this.f14158a.h(this);
            } else {
                this.f14158a.g(this);
            }
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14159b = false;
        this.f14160c = false;
        this.f14162e = null;
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b stateHandler = getStateHandler();
        this.f14162e = stateHandler;
        this.f14158a = (n) stateHandler.g(n.class);
        this.f14161d = getResources().getDisplayMetrics().density;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b
    public void i(Canvas canvas) {
    }
}
