package m7;

import android.view.View;
import android.view.ViewGroup;
/* compiled from: CanvasComponent.java */
/* loaded from: classes2.dex */
public class b extends n7.a {

    /* renamed from: i  reason: collision with root package name */
    com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m f48747i;

    /* renamed from: j  reason: collision with root package name */
    t7.b f48748j;

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f48748j = (t7.b) B().g(t7.b.class);
        this.f48747i = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m) B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.class);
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
    }

    @Override // n7.a
    protected int p() {
        return 1;
    }

    @Override // n7.a
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[]{t7.b.class};
    }
}
