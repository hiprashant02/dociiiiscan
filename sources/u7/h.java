package u7;

import android.content.Context;
import e7.b;
/* compiled from: MarkerSurface.java */
/* loaded from: classes2.dex */
public class h extends b {

    /* renamed from: c0  reason: collision with root package name */
    t7.g f53504c0;

    public h(Context context, t7.g gVar) {
        super(context, gVar);
        this.f53504c0 = gVar;
    }

    @Override // v7.a, v7.b
    public boolean b(l7.c cVar) {
        if (!this.f53504c0.q()) {
            return false;
        }
        super.z(cVar);
        return true;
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
            z7.d.I1(this.f53504c0.a());
            super.y();
            z7.d.J1(null);
        } else {
            super.J();
            z7.d.I1(this.f53504c0.a());
            super.A();
            z7.d.J1(null);
        }
        i10.c();
    }
}
