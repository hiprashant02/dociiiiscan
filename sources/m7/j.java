package m7;

import android.view.View;
import android.view.ViewGroup;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.u;
/* compiled from: EraserComponent.java */
/* loaded from: classes2.dex */
public class j extends n7.a {

    /* renamed from: i  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m f48759i;

    /* renamed from: j  reason: collision with root package name */
    private t7.d f48760j;

    public j(int i10, dh.c cVar) {
        super(i10, cVar, u.class);
    }

    public t7.d N() {
        return this.f48760j;
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f48760j = (t7.d) B().g(t7.d.class);
        this.f48759i = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m) B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.class);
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
            this.f48760j.saveToDefaultValue("ERASER_STATE_KEY_V1");
        }
    }

    @Override // n7.a
    protected int p() {
        return 1;
    }

    @Override // n7.a
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[]{t7.d.class};
    }
}
