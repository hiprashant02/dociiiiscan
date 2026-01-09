package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
/* compiled from: AbstractRelativeLayout.java */
/* loaded from: classes2.dex */
public abstract class d extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    protected float f14166a;

    /* renamed from: b  reason: collision with root package name */
    protected com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b f14167b;

    public d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b getStateHandler() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b b10 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b.b(getContext());
        this.f14167b = b10;
        return b10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(this.f14167b);
        this.f14167b.j(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14167b.l(this);
        c(this.f14167b);
    }

    public d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14167b = null;
        this.f14167b = getStateHandler();
        this.f14166a = getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
    }
}
