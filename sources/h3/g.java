package h3;

import g3.h;
import g3.o;
import g3.p;
import g3.s;
import java.io.InputStream;
import java.net.URL;
/* compiled from: UrlLoader.java */
/* loaded from: classes.dex */
public class g implements o<URL, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final o<h, InputStream> f44155a;

    public g(o<h, InputStream> oVar) {
        this.f44155a = oVar;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<InputStream> a(URL url, int i10, int i11, b3.d dVar) {
        return this.f44155a.a(new h(url), i10, i11, dVar);
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(URL url) {
        return true;
    }

    /* compiled from: UrlLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<URL, InputStream> {
        @Override // g3.p
        public o<URL, InputStream> e(s sVar) {
            return new g(sVar.d(h.class, InputStream.class));
        }

        @Override // g3.p
        public void d() {
        }
    }
}
