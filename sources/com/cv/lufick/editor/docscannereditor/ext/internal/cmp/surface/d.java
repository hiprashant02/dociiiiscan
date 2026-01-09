package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.ExportModeEnum;
import s7.d;
import to.l;
import u6.g0;
import u6.o0;
import w7.e;
/* compiled from: GDLMainRendererView.java */
/* loaded from: classes2.dex */
public class d extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.d implements d.b {

    /* renamed from: s  reason: collision with root package name */
    public s7.d f14799s;

    /* renamed from: t  reason: collision with root package name */
    public s7.d f14800t;

    /* renamed from: u  reason: collision with root package name */
    private volatile boolean f14801u;

    /* renamed from: v  reason: collision with root package name */
    s7.b f14802v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f14803w;

    public d(Context context, t7.e eVar) {
        super(context);
        this.f14801u = false;
        this.f14802v = new s7.b();
        this.f14803w = true;
    }

    public Bitmap A(ExportModeEnum exportModeEnum) {
        this.f14799s.f52312i = true;
        System.gc();
        this.f14799s.j(exportModeEnum);
        r7.c cVar = (r7.c) this.f14799s.f52304a.e(0);
        long currentTimeMillis = System.currentTimeMillis();
        x6.a H = cVar.H(exportModeEnum);
        r2.o("gulshan", "Total Texture from bitmap time:" + (System.currentTimeMillis() - currentTimeMillis));
        this.f14799s.l(H.n(), H.l());
        w4.v("PESEditActivity: Exporting image:Width: " + this.f14799s.f52305b + " Height: " + this.f14799s.f52306c);
        this.f14799s.i(true);
        y6.b bVar = (y6.b) this.f14799s.f(H, false, true);
        H.d();
        getStateHandler().c().m(new e.d(R.string.processing_image, 50));
        Bitmap D = bVar.D(1);
        bVar.d();
        getStateHandler().h().e();
        this.f14799s.l(this.f14860j.width(), this.f14860j.height());
        this.f14799s.i(true);
        cVar.f51836y = false;
        this.f14799s.f52312i = false;
        return D;
    }

    @Override // s7.d.b
    public void e() {
        v();
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            return true;
        }
        return false;
    }

    @Override // v7.b
    public boolean h() {
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.c
    protected void n(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.n(bVar);
    }

    @l
    public void onABEvent(w7.f fVar) {
        this.f14799s.g(fVar.f54158a);
        v();
    }

    @l(sticky = true)
    public void onMassageEvent(o0.b bVar) {
        x();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.d, v7.b
    public void setImageRect(Rect rect) {
        v();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.d
    public void t() {
        s7.d dVar = new s7.d(getContext(), this.f14860j.width(), this.f14860j.height());
        this.f14799s = dVar;
        dVar.k(r7.c.class, r7.a.class, r7.b.class, r7.d.class, s7.e.class);
        this.f14799s.h(this);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.d
    public void u() {
        this.f14799s.e(null, true);
        if (this.f14801u) {
            this.f14844a.J();
        }
    }

    protected void x() {
        v();
    }

    protected void y() {
        v();
    }

    public void z() {
        s7.d dVar = this.f14799s;
        if (dVar != null) {
            dVar.d();
        }
    }

    @l(sticky = true)
    public void onMassageEvent(g0 g0Var) {
        y();
    }
}
