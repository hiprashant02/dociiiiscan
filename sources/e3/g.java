package e3;

import com.bumptech.glide.load.engine.t;
import e3.h;
/* compiled from: LruResourceCache.java */
/* loaded from: classes.dex */
public class g extends t3.h<b3.b, t<?>> implements h {

    /* renamed from: e  reason: collision with root package name */
    private h.a f41825e;

    public g(long j10) {
        super(j10);
    }

    @Override // e3.h
    public void a(int i10) {
        if (i10 >= 40) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            m(h() / 2);
        }
    }

    @Override // e3.h
    public /* bridge */ /* synthetic */ t c(b3.b bVar) {
        return (t) super.l(bVar);
    }

    @Override // e3.h
    public void d(h.a aVar) {
        this.f41825e = aVar;
    }

    @Override // e3.h
    public /* bridge */ /* synthetic */ t e(b3.b bVar, t tVar) {
        return (t) super.k(bVar, tVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // t3.h
    /* renamed from: n */
    public int i(t<?> tVar) {
        if (tVar == null) {
            return super.i(null);
        }
        return tVar.getSize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // t3.h
    /* renamed from: o */
    public void j(b3.b bVar, t<?> tVar) {
        h.a aVar = this.f41825e;
        if (aVar != null && tVar != null) {
            aVar.a(tVar);
        }
    }
}
