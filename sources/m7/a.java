package m7;

import android.view.View;
import android.view.ViewGroup;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.BlendTextureEnum;
/* compiled from: BlendComponent.java */
/* loaded from: classes2.dex */
public class a extends n7.a {

    /* renamed from: i  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.a f48746i;

    public a(int i10, dh.c cVar) {
        super(i10, cVar, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.a.class);
    }

    public BlendTextureEnum N() {
        return this.f48746i.a();
    }

    public i7.d O() {
        return this.f48746i.e();
    }

    public float P() {
        return this.f48746i.getIntensity();
    }

    public void Q(BlendTextureEnum blendTextureEnum) {
        this.f48746i.g(blendTextureEnum);
        this.f48746i.callPreviewDirty();
    }

    public void R(i7.d dVar) {
        this.f48746i.h(dVar);
        this.f48746i.setIntensity(dVar.h());
        this.f48746i.g(dVar.f());
        this.f48746i.callPreviewDirty();
    }

    public void S(float f10) {
        this.f48746i.setIntensity(f10);
        this.f48746i.callPreviewDirty();
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f48746i = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.a) B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.a.class);
        return m10;
    }

    @Override // n7.a
    protected int p() {
        return 1;
    }

    @Override // n7.a
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[]{com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.a.class};
    }
}
