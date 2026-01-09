package h3;

import com.bumptech.glide.load.data.j;
import com.ironsource.mediationsdk.demandOnly.e;
import g3.h;
import g3.n;
import g3.o;
import g3.p;
import g3.s;
import java.io.InputStream;
/* compiled from: HttpGlideUrlLoader.java */
/* loaded from: classes.dex */
public class a implements o<h, InputStream> {

    /* renamed from: b  reason: collision with root package name */
    public static final b3.c<Integer> f44131b = b3.c.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", Integer.valueOf((int) e.b.f25543p));

    /* renamed from: a  reason: collision with root package name */
    private final n<h, h> f44132a;

    public a(n<h, h> nVar) {
        this.f44132a = nVar;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<InputStream> a(h hVar, int i10, int i11, b3.d dVar) {
        n<h, h> nVar = this.f44132a;
        if (nVar != null) {
            h a10 = nVar.a(hVar, 0, 0);
            if (a10 == null) {
                this.f44132a.b(hVar, 0, 0, hVar);
            } else {
                hVar = a10;
            }
        }
        return new o.a<>(hVar, new j(hVar, ((Integer) dVar.c(f44131b)).intValue()));
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(h hVar) {
        return true;
    }

    /* compiled from: HttpGlideUrlLoader.java */
    /* renamed from: h3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0560a implements p<h, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final n<h, h> f44133a = new n<>(500);

        @Override // g3.p
        public o<h, InputStream> e(s sVar) {
            return new a(this.f44133a);
        }

        @Override // g3.p
        public void d() {
        }
    }
}
