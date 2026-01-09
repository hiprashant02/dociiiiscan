package id;

import hc.q;
import java.util.Iterator;
import java.util.Set;
/* compiled from: DefaultUserAgentPublisher.java */
/* loaded from: classes2.dex */
public class c implements i {

    /* renamed from: a */
    private final String f45157a;

    /* renamed from: b */
    private final d f45158b;

    c(Set<f> set, d dVar) {
        this.f45157a = d(set);
        this.f45158b = dVar;
    }

    public static hc.c<i> b() {
        return hc.c.e(i.class).b(q.m(f.class)).f(new b()).d();
    }

    public static /* synthetic */ i c(hc.d dVar) {
        return new c(dVar.d(f.class), d.a());
    }

    private static String d(Set<f> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<f> it2 = set.iterator();
        while (it2.hasNext()) {
            f next = it2.next();
            sb2.append(next.b());
            sb2.append('/');
            sb2.append(next.c());
            if (it2.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // id.i
    public String getUserAgent() {
        if (this.f45158b.b().isEmpty()) {
            return this.f45157a;
        }
        return this.f45157a + ' ' + d(this.f45158b.b());
    }
}
