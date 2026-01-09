package m7;

import android.view.View;
import android.view.ViewGroup;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.TuneComponentView;
/* compiled from: ColorTuneComponent.java */
/* loaded from: classes2.dex */
public class c extends n7.a {

    /* renamed from: i  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c f48749i;

    public c(int i10, dh.c cVar) {
        super(i10, cVar, TuneComponentView.class);
    }

    public float N() {
        return this.f48749i.e();
    }

    public float O() {
        return this.f48749i.g();
    }

    public float P() {
        return this.f48749i.h();
    }

    public float Q() {
        return this.f48749i.m();
    }

    public float R() {
        return this.f48749i.p();
    }

    public float S() {
        return this.f48749i.A();
    }

    public float U() {
        return this.f48749i.B();
    }

    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c W() {
        return this.f48749i;
    }

    public float X() {
        return this.f48749i.D();
    }

    public void Y(float f10) {
        this.f48749i.I(f10);
        this.f48749i.callPreviewDirty();
    }

    public void Z(float f10) {
        this.f48749i.J(f10);
        this.f48749i.callPreviewDirty();
    }

    public void b0(float f10) {
        this.f48749i.K(f10);
        this.f48749i.callPreviewDirty();
    }

    public void d0(float f10) {
        this.f48749i.O(f10);
        this.f48749i.callPreviewDirty();
    }

    public void e0(float f10) {
        this.f48749i.Q(f10);
        this.f48749i.callPreviewDirty();
    }

    public void f0(float f10) {
        this.f48749i.S(f10);
        this.f48749i.callPreviewDirty();
    }

    public void g0(float f10) {
        this.f48749i.U(f10);
        this.f48749i.callPreviewDirty();
    }

    public void h0(float f10) {
        this.f48749i.X(f10);
        this.f48749i.callPreviewDirty();
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f48749i = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c) bVar.g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c.class);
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
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[]{com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c.class};
    }
}
