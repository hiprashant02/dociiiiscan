package u7;

import android.content.Context;
import android.graphics.Canvas;
import e7.b;
import l7.c;
/* compiled from: DoodleDrawSurface.java */
/* loaded from: classes2.dex */
public class f extends b {

    /* renamed from: c0  reason: collision with root package name */
    t7.c f53498c0;

    /* renamed from: d0  reason: collision with root package name */
    float f53499d0;

    /* renamed from: e0  reason: collision with root package name */
    float f53500e0;

    public f(Context context, t7.c cVar) {
        super(context, cVar);
        this.f53498c0 = cVar;
        E();
        setWillDrawUi(true);
    }

    @Override // v7.a, v7.b
    public boolean b(l7.c cVar) {
        if (!this.f53498c0.q()) {
            return false;
        }
        if (this.f53498c0.autoPickColor) {
            if (cVar.f() == 2) {
                return false;
            }
            if (cVar.n()) {
                this.f53499d0 = this.Q;
                this.f53500e0 = this.R;
            } else {
                float e10 = this.f53886g.e();
                c.a j10 = cVar.j();
                this.Q = this.f53499d0 + (j10.f48336d * e10);
                this.R = this.f53500e0 + (j10.f48337e * e10);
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
        if (!this.f53498c0.q()) {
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
