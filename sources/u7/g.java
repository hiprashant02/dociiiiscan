package u7;

import android.content.Context;
import android.graphics.Canvas;
import e7.b;
import l7.c;
/* compiled from: EraserDrawSurface.java */
/* loaded from: classes2.dex */
public class g extends b {

    /* renamed from: c0  reason: collision with root package name */
    t7.d f53501c0;

    /* renamed from: d0  reason: collision with root package name */
    float f53502d0;

    /* renamed from: e0  reason: collision with root package name */
    float f53503e0;

    public g(Context context, t7.d dVar) {
        super(context, dVar);
        this.f53501c0 = dVar;
        E();
        setWillDrawUi(true);
    }

    @Override // v7.a, v7.b
    public boolean b(l7.c cVar) {
        if (!this.f53501c0.q()) {
            return false;
        }
        if (this.f53501c0.autoPickColor) {
            if (cVar.f() == 2) {
                return false;
            }
            if (cVar.n()) {
                this.f53502d0 = this.Q;
                this.f53503e0 = this.R;
            } else {
                float e10 = this.f53886g.e();
                c.a j10 = cVar.j();
                this.Q = this.f53502d0 + (j10.f48336d * e10);
                this.R = this.f53503e0 + (j10.f48337e * e10);
            }
            K(this.Q, this.R, cVar);
            u();
            return true;
        }
        super.z(cVar);
        return true;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b
    public void i(Canvas canvas) {
        if (!this.f53501c0.q()) {
            return;
        }
        super.x(canvas);
    }

    @Override // u7.b, v7.a
    public void r() {
        super.r();
    }

    @Override // v7.a
    protected void t(x6.a aVar) {
        b.c i10 = this.f53447q.i();
        if (i10.size() == 0) {
            return;
        }
        i10.a();
        if (s()) {
            super.y();
        } else {
            super.J();
            super.A();
        }
        i10.c();
    }
}
