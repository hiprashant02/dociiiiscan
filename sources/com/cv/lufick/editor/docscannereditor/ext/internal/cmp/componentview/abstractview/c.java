package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
/* compiled from: AbstractFrameLayout.java */
/* loaded from: classes2.dex */
public abstract class c extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b f14163a;

    /* renamed from: b  reason: collision with root package name */
    protected n f14164b;

    /* renamed from: c  reason: collision with root package name */
    protected float f14165c;

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b getStateHandler() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b b10 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b.b(getContext());
        this.f14163a = b10;
        return b10;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(this.f14163a);
        this.f14163a.j(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14163a.l(this);
        b(this.f14163a);
    }

    public c(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14165c = 1.0f;
        this.f14163a = getStateHandler();
        this.f14165c = getResources().getDisplayMetrics().density;
        this.f14164b = (n) this.f14163a.g(n.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
    }
}
