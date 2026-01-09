package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q0;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.editor.docscannereditor.ext.external.executor.platform.newscrt.scrt.GDLShapeScript;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
import e7.b;
import l7.g;
/* compiled from: CanvasSurface.java */
/* loaded from: classes2.dex */
public class a extends v7.a implements b.InterfaceC0516b {
    private static Matrix P = new Matrix();
    private c7.d A;
    private c7.d B;
    private float C;
    private int D;
    private boolean E;
    private int F;
    private float[] G;
    private float[] H;
    private p7.a I;
    protected boolean J;
    protected boolean K;
    private int L;
    private c7.b M;
    private c7.b N;
    private final int[] O;

    /* renamed from: q  reason: collision with root package name */
    protected e7.b f14784q;

    /* renamed from: r  reason: collision with root package name */
    private t7.b f14785r;

    /* renamed from: s  reason: collision with root package name */
    private g7.c f14786s;

    /* renamed from: t  reason: collision with root package name */
    private g f14787t;

    /* renamed from: u  reason: collision with root package name */
    private g f14788u;

    /* renamed from: v  reason: collision with root package name */
    private GDLShapeScript f14789v;

    /* renamed from: w  reason: collision with root package name */
    private y6.c f14790w;

    /* renamed from: x  reason: collision with root package name */
    private y6.b f14791x;

    /* renamed from: y  reason: collision with root package name */
    private y6.b f14792y;

    /* renamed from: z  reason: collision with root package name */
    private l f14793z;

    public a(Context context, t7.b bVar) {
        super(context);
        this.f14784q = null;
        this.f14786s = g7.c.I();
        this.C = 0.0f;
        this.D = 0;
        this.E = false;
        this.F = 0;
        this.G = new float[8];
        this.H = new float[2];
        this.J = false;
        this.K = false;
        this.L = 0;
        this.O = new int[]{5000};
        this.f14785r = bVar;
        this.f14793z = (l) bVar.getSettingsModel(l.class);
        e7.b painting = bVar.getPainting();
        this.f14784q = painting;
        painting.i().a();
        this.L = this.f14784q.i().size() - 1;
        this.f14784q.i().c();
        setPivotX(0.0f);
        setPivotY(0.0f);
        x();
    }

    private boolean w() {
        if (q0.a() > this.f53887h.width() * this.f53887h.height() * 4 * 4) {
            return true;
        }
        return false;
    }

    private void z() {
        g7.c I = g7.c.I();
        this.N.c(this.f14158a.H(this.f53885f, I), this.f53887h.width(), this.f53887h.height());
        I.N();
    }

    @Override // e7.b.InterfaceC0516b
    public void a(e7.b bVar) {
        r2.k("GDLDraw", "changed");
        b.c i10 = bVar.i();
        i10.a();
        int size = i10.size();
        i10.c();
        if (size <= this.D) {
            this.E = true;
        }
        u();
    }

    @Override // v7.a, v7.b
    public boolean b(l7.c cVar) {
        if (!this.f14785r.q()) {
            return false;
        }
        if (cVar.f() == 1) {
            if (cVar.n()) {
                if (!w()) {
                    if (!this.K) {
                        Toast.makeText(getContext(), (int) R.string.draw_please_wait, 0).show();
                        this.K = true;
                    }
                    return true;
                }
                this.K = false;
                this.f14784q.m(this.f14785r.getBrush());
            }
            if (!this.K) {
                this.f14784q.g(this.f14787t.a(cVar.h(0, this.H)));
                if (cVar.e() == 1 && this.f14784q.h()) {
                    y();
                }
                u();
            }
        }
        return true;
    }

    @Override // e7.b.InterfaceC0516b
    public void e(e7.b bVar, e7.a aVar) {
        r2.k("GDLDraw", "create");
        u();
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

    @Override // e7.b.InterfaceC0516b
    public void j(e7.b bVar) {
        u();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b
    public void k(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.k(bVar);
        this.f14158a = (n) bVar.g(n.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f14784q.e(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14784q.j(this);
    }

    @Override // v7.a
    public void r() {
        this.M = new c7.b();
        this.N = new c7.b();
        this.f14789v = new GDLShapeScript();
        y6.c cVar = new y6.c();
        this.f14790w = cVar;
        cVar.t(9729, 33071);
        g7.c.f(this.f14793z.o());
        g7.c.f(this.f14793z.l());
        float[] fArr = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        c7.d.m(fArr, 1.0f, 1.0f);
        P.setPolyToPoly(new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f}, 0, fArr, 0, 4);
        p7.a aVar = new p7.a();
        this.I = aVar;
        aVar.i();
        this.A = new c7.d(false);
        this.B = new c7.d(true);
        this.J = true;
    }

    @Override // v7.a, v7.b
    public void setImageRect(Rect rect) {
        int f10 = g7.c.f(this.f14793z.o());
        int f11 = g7.c.f(this.f14793z.l());
        this.f14787t = new g(rect);
        this.f14788u = new g(new Rect(0, 0, f10, f11));
        this.f14786s.set(rect);
    }

    @Override // v7.a
    protected void t(x6.a aVar) {
        boolean z10;
        boolean z11;
        int i10;
        this.M.b();
        b.c i11 = this.f14784q.i();
        i11.a();
        if (this.E) {
            this.C = 0.0f;
            this.f14791x.G(true);
            this.D = Math.min(this.D, i11.size() - 1);
            while (true) {
                i10 = this.D;
                if (i10 <= 0) {
                    break;
                }
                this.D = i10 - 1;
            }
            if (i10 < 0) {
                i10 = 0;
            }
            this.D = i10;
            this.E = false;
            this.f14791x.I();
        }
        this.O[0] = 5000;
        e7.a aVar2 = null;
        e7.a aVar3 = null;
        while (this.D < i11.size()) {
            y6.b bVar = this.f14792y;
            if (this.C == 0.0f) {
                z11 = true;
            } else {
                z11 = false;
            }
            bVar.G(z11);
            e7.a aVar4 = i11.get(this.D);
            this.I.h(aVar4, this.f14788u);
            this.C = this.I.c(P, this.C, this.O);
            if (this.O[0] >= 0 && this.D < i11.size() - 1) {
                this.C = 0.0f;
                int i12 = this.D + 1;
                this.D = i12;
                if (i12 >= this.L) {
                    aVar3 = aVar4;
                } else {
                    aVar3 = null;
                }
                this.F += 5000 - this.O[0];
                this.f14792y.I();
                this.f14791x.G(false);
                this.B.j(this.I.f(this.f14792y));
                GLES20.glDrawArrays(5, 0, 4);
                this.B.i();
                this.f14791x.I();
            } else {
                this.F += 5000 - this.O[0];
                this.f14792y.I();
                z10 = true;
                break;
            }
        }
        z10 = false;
        if (this.F >= 5000) {
            aVar2 = aVar3;
        }
        this.f14791x.I();
        g7.c.n(this.f14786s, this.G);
        this.f53885f.mapPoints(this.G);
        c7.d.m(this.G, this.f53887h.width(), this.f53887h.height());
        this.A.p(this.G, c7.d.f7957n);
        z();
        this.N.b();
        this.A.j(this.f14789v);
        this.f14789v.q(this.f14791x);
        GLES20.glDrawArrays(5, 0, 4);
        this.A.i();
        if (this.C != 0.0f) {
            this.A.j(this.I.f(this.f14792y));
            GLES20.glDrawArrays(5, 0, 4);
            this.A.i();
        }
        this.N.a();
        if (aVar2 != null && w()) {
            r2.k("GDLDraw", "Persist history");
            this.F = 0;
        }
        i11.c();
        if (z10) {
            u();
        }
    }

    public void x() {
        setWillNotDraw(true);
    }

    public void y() {
        r2.k("GDLDraw", "Completed");
        u();
    }
}
