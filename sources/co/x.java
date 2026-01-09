package co;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes5.dex */
public final class x {

    /* renamed from: i  reason: collision with root package name */
    private static final Map<Integer, x> f8287i;

    /* renamed from: a  reason: collision with root package name */
    private final w f8288a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8289b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8290c;

    /* renamed from: d  reason: collision with root package name */
    private final org.bouncycastle.asn1.q f8291d;

    /* renamed from: e  reason: collision with root package name */
    private final int f8292e;

    /* renamed from: f  reason: collision with root package name */
    private final String f8293f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8294g;

    /* renamed from: h  reason: collision with root package name */
    private final m f8295h;

    static {
        HashMap hashMap = new HashMap();
        Integer c10 = oo.d.c(1);
        org.bouncycastle.asn1.q qVar = bm.a.f7733c;
        hashMap.put(c10, new x(10, qVar));
        hashMap.put(oo.d.c(2), new x(16, qVar));
        hashMap.put(oo.d.c(3), new x(20, qVar));
        Integer c11 = oo.d.c(4);
        org.bouncycastle.asn1.q qVar2 = bm.a.f7737e;
        hashMap.put(c11, new x(10, qVar2));
        hashMap.put(oo.d.c(5), new x(16, qVar2));
        hashMap.put(oo.d.c(6), new x(20, qVar2));
        Integer c12 = oo.d.c(7);
        org.bouncycastle.asn1.q qVar3 = bm.a.f7753m;
        hashMap.put(c12, new x(10, qVar3));
        hashMap.put(oo.d.c(8), new x(16, qVar3));
        hashMap.put(oo.d.c(9), new x(20, qVar3));
        Integer c13 = oo.d.c(10);
        org.bouncycastle.asn1.q qVar4 = bm.a.f7755n;
        hashMap.put(c13, new x(10, qVar4));
        hashMap.put(oo.d.c(11), new x(16, qVar4));
        hashMap.put(oo.d.c(12), new x(20, qVar4));
        f8287i = Collections.unmodifiableMap(hashMap);
    }

    public x(int i10, org.bouncycastle.asn1.q qVar) {
        if (i10 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (qVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f8289b = i10;
        this.f8290c = a();
        String b10 = f.b(qVar);
        this.f8293f = b10;
        this.f8291d = qVar;
        m mVar = new m(qVar);
        this.f8295h = mVar;
        int c10 = mVar.c();
        this.f8294g = c10;
        int d10 = mVar.d();
        this.f8292e = d10;
        this.f8288a = e.c(b10, c10, d10, mVar.a(), i10);
    }

    private int a() {
        int i10 = 2;
        while (true) {
            int i11 = this.f8289b;
            if (i10 <= i11) {
                if ((i11 - i10) % 2 == 0) {
                    return i10;
                }
                i10++;
            } else {
                throw new IllegalStateException("should never happen...");
            }
        }
    }

    public static x k(int i10) {
        return f8287i.get(oo.d.c(i10));
    }

    public int b() {
        return this.f8289b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f8290c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.f8295h.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w e() {
        return this.f8288a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String f() {
        return this.f8293f;
    }

    public org.bouncycastle.asn1.q g() {
        return this.f8291d;
    }

    public int h() {
        return this.f8294g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k i() {
        return new k(this.f8295h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f8292e;
    }

    public x(int i10, org.bouncycastle.crypto.f fVar) {
        this(i10, f.c(fVar.a()));
    }
}
