package m7;

import android.view.View;
import android.view.ViewGroup;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.CopyPasteComponentView;
/* compiled from: CopyPasteComponent.java */
/* loaded from: classes2.dex */
public class d extends n7.a {

    /* renamed from: i  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.d f48750i;

    public d(int i10, dh.c cVar) {
        super(i10, cVar, CopyPasteComponentView.class);
    }

    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k N() {
        return (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k) B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k.class);
    }

    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.d O() {
        return this.f48750i;
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f48750i = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.d) B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.d.class);
        return m10;
    }

    @Override // n7.a
    protected int p() {
        return 1;
    }

    @Override // n7.a
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[]{com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.d.class};
    }
}
