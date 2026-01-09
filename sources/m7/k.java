package m7;

import android.view.View;
import android.view.ViewGroup;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.v;
/* compiled from: FilterComponent.java */
/* loaded from: classes2.dex */
public class k extends n7.a {

    /* renamed from: i  reason: collision with root package name */
    protected com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.i f48761i;

    public k(int i10, dh.c cVar) {
        super(i10, cVar, v.class);
    }

    public q7.b N() {
        return this.f48761i.a();
    }

    public float O() {
        return this.f48761i.getIntensity();
    }

    public void P(q7.b bVar) {
        this.f48761i.e(bVar);
        this.f48761i.callPreviewDirty();
    }

    public void Q(float f10) {
        this.f48761i.setIntensity(f10);
        this.f48761i.callPreviewDirty();
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f48761i = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.i) B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.i.class);
        return m10;
    }

    @Override // n7.a
    protected int p() {
        return 1;
    }

    @Override // n7.a
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[]{com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.i.class};
    }
}
