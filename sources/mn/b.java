package mn;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
public class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f48962a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static final Map f48963b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(new q("1.2.840.113533.7.66.10"), oo.d.c(128));
        hashMap.put(em.e.E, oo.d.c(192));
        hashMap.put(em.e.T1, oo.d.c(192));
        hashMap.put(em.e.f42265y, oo.d.c(64));
        hashMap.put(em.e.f42259w, oo.d.c(64));
        hashMap.put(bm.a.f7766y, oo.d.c(128));
        hashMap.put(bm.a.G, oo.d.c(192));
        hashMap.put(bm.a.O, oo.d.c(256));
        hashMap.put(bm.a.C, oo.d.c(128));
        hashMap.put(bm.a.K, oo.d.c(192));
        hashMap.put(bm.a.S, oo.d.c(256));
        hashMap.put(bm.a.D, oo.d.c(128));
        hashMap.put(bm.a.L, oo.d.c(192));
        hashMap.put(bm.a.T, oo.d.c(256));
        hashMap.put(bm.a.B, oo.d.c(128));
        hashMap.put(bm.a.J, oo.d.c(192));
        hashMap.put(bm.a.R, oo.d.c(256));
        hashMap.put(bm.a.E, oo.d.c(128));
        hashMap.put(bm.a.M, oo.d.c(192));
        hashMap.put(bm.a.U, oo.d.c(256));
        hashMap.put(cm.a.f8169a, oo.d.c(128));
        hashMap.put(cm.a.f8170b, oo.d.c(192));
        hashMap.put(cm.a.f8171c, oo.d.c(256));
        hashMap.put(cm.a.f8172d, oo.d.c(128));
        hashMap.put(cm.a.f8173e, oo.d.c(192));
        hashMap.put(cm.a.f8174f, oo.d.c(256));
        hashMap.put(zl.a.f56833a, oo.d.c(128));
        hashMap.put(dm.a.f41526e, oo.d.c(64));
        hashMap.put(sl.a.f52626f, oo.d.c(256));
        f48963b = Collections.unmodifiableMap(hashMap);
    }

    @Override // mn.g
    public int a(km.a aVar) {
        int b10 = b(aVar.h());
        if (b10 > 0) {
            return b10;
        }
        return -1;
    }

    public int b(q qVar) {
        Integer num = (Integer) f48963b.get(qVar);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
