package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component;

import android.view.View;
import android.view.ViewGroup;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.b;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import n7.a;
/* loaded from: classes2.dex */
public class BlurComponent extends a {

    /* renamed from: i  reason: collision with root package name */
    private b f14129i;

    /* loaded from: classes2.dex */
    public enum MODE {
        NO_FOCUS,
        RADIAL,
        LINEAR
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f14129i = (b) B().g(b.class);
        return m10;
    }

    @Override // n7.a
    public void n(boolean z10) {
        super.n(z10);
    }

    @Override // n7.a
    protected int p() {
        return 1;
    }

    @Override // n7.a
    protected Class<? extends d>[] z() {
        return new Class[]{b.class};
    }
}
