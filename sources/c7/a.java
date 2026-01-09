package c7;

import android.graphics.Matrix;
import com.cv.lufick.editor.helper.Native;
/* compiled from: GDLCanvasRectangle.java */
/* loaded from: classes2.dex */
public class a extends d7.c {

    /* renamed from: o  reason: collision with root package name */
    protected float[] f7941o = {-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f};

    /* renamed from: p  reason: collision with root package name */
    protected float[] f7942p = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: q  reason: collision with root package name */
    protected float[] f7943q = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: r  reason: collision with root package name */
    boolean f7944r = true;

    /* renamed from: s  reason: collision with root package name */
    private Matrix f7945s = new Matrix();

    @Override // d7.c
    public void j(d7.e eVar) {
        if (this.f7944r) {
            m(this.f7941o, this.f7942p, this.f7943q);
        }
        super.j(eVar);
    }

    public void n() {
        Native.p();
    }

    public void o(g7.c cVar, g7.b bVar, g7.c cVar2) {
        this.f7944r = true;
        cVar.m(this.f7943q);
        if (bVar != null) {
            bVar.mapPoints(this.f7943q);
        }
        d.l(this.f7943q, cVar2);
    }

    public void p(g7.c cVar, g7.b bVar, int i10, int i11) {
        this.f7944r = true;
        cVar.m(this.f7941o);
        if (bVar != null) {
            bVar.mapPoints(this.f7941o);
        }
        d.m(this.f7941o, i10, i11);
    }
}
