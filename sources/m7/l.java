package m7;

import android.view.View;
import android.view.ViewGroup;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.MarkerComponentView;
/* compiled from: MarkerDrawComponent.java */
/* loaded from: classes2.dex */
public class l extends n7.a {

    /* renamed from: i  reason: collision with root package name */
    com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m f48762i;

    /* renamed from: j  reason: collision with root package name */
    t7.g f48763j;

    public l(int i10, dh.c cVar) {
        super(i10, cVar, MarkerComponentView.class);
    }

    public t7.g N() {
        return this.f48763j;
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f48763j = (t7.g) B().g(t7.g.class);
        this.f48762i = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m) B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.class);
        bVar.j(this);
        return m10;
    }

    @Override // n7.a
    public void n(boolean z10) {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b B = B();
        if (B != null) {
            B.l(this);
        }
        super.n(z10);
        if (!z10) {
            this.f48763j.saveToDefaultValue("MARKER_STATE_KEY_V1");
        }
    }

    @Override // n7.a
    protected int p() {
        return 1;
    }

    @Override // n7.a
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[]{t7.g.class};
    }
}
