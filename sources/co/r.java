package co;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes5.dex */
public final class r {

    /* renamed from: e  reason: collision with root package name */
    private static final Map<Integer, r> f8255e;

    /* renamed from: a  reason: collision with root package name */
    private final w f8256a;

    /* renamed from: b  reason: collision with root package name */
    private final x f8257b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8258c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8259d;

    static {
        HashMap hashMap = new HashMap();
        Integer c10 = oo.d.c(1);
        org.bouncycastle.asn1.q qVar = bm.a.f7733c;
        hashMap.put(c10, new r(20, 2, qVar));
        hashMap.put(oo.d.c(2), new r(20, 4, qVar));
        hashMap.put(oo.d.c(3), new r(40, 2, qVar));
        hashMap.put(oo.d.c(4), new r(40, 4, qVar));
        hashMap.put(oo.d.c(5), new r(40, 8, qVar));
        hashMap.put(oo.d.c(6), new r(60, 3, qVar));
        hashMap.put(oo.d.c(7), new r(60, 6, qVar));
        hashMap.put(oo.d.c(8), new r(60, 12, qVar));
        Integer c11 = oo.d.c(9);
        org.bouncycastle.asn1.q qVar2 = bm.a.f7737e;
        hashMap.put(c11, new r(20, 2, qVar2));
        hashMap.put(oo.d.c(10), new r(20, 4, qVar2));
        hashMap.put(oo.d.c(11), new r(40, 2, qVar2));
        hashMap.put(oo.d.c(12), new r(40, 4, qVar2));
        hashMap.put(oo.d.c(13), new r(40, 8, qVar2));
        hashMap.put(oo.d.c(14), new r(60, 3, qVar2));
        hashMap.put(oo.d.c(15), new r(60, 6, qVar2));
        hashMap.put(oo.d.c(16), new r(60, 12, qVar2));
        Integer c12 = oo.d.c(17);
        org.bouncycastle.asn1.q qVar3 = bm.a.f7753m;
        hashMap.put(c12, new r(20, 2, qVar3));
        hashMap.put(oo.d.c(18), new r(20, 4, qVar3));
        hashMap.put(oo.d.c(19), new r(40, 2, qVar3));
        hashMap.put(oo.d.c(20), new r(40, 4, qVar3));
        hashMap.put(oo.d.c(21), new r(40, 8, qVar3));
        hashMap.put(oo.d.c(22), new r(60, 3, qVar3));
        hashMap.put(oo.d.c(23), new r(60, 6, qVar3));
        hashMap.put(oo.d.c(24), new r(60, 12, qVar3));
        Integer c13 = oo.d.c(25);
        org.bouncycastle.asn1.q qVar4 = bm.a.f7755n;
        hashMap.put(c13, new r(20, 2, qVar4));
        hashMap.put(oo.d.c(26), new r(20, 4, qVar4));
        hashMap.put(oo.d.c(27), new r(40, 2, qVar4));
        hashMap.put(oo.d.c(28), new r(40, 4, qVar4));
        hashMap.put(oo.d.c(29), new r(40, 8, qVar4));
        hashMap.put(oo.d.c(30), new r(60, 3, qVar4));
        hashMap.put(oo.d.c(31), new r(60, 6, qVar4));
        hashMap.put(oo.d.c(32), new r(60, 12, qVar4));
        f8255e = Collections.unmodifiableMap(hashMap);
    }

    public r(int i10, int i11, org.bouncycastle.asn1.q qVar) {
        this.f8258c = i10;
        this.f8259d = i11;
        this.f8257b = new x(j(i10, i11), qVar);
        this.f8256a = d.c(e(), f(), g(), c(), a(), i11);
    }

    public static r i(int i10) {
        return f8255e.get(oo.d.c(i10));
    }

    private static int j(int i10, int i11) {
        if (i10 >= 2) {
            if (i10 % i11 == 0) {
                int i12 = i10 / i11;
                if (i12 != 1) {
                    return i12;
                }
                throw new IllegalArgumentException("height / layers must be greater than 1");
            }
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        throw new IllegalArgumentException("totalHeight must be > 1");
    }

    public int a() {
        return this.f8258c;
    }

    public int b() {
        return this.f8259d;
    }

    protected int c() {
        return this.f8257b.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public w d() {
        return this.f8256a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String e() {
        return this.f8257b.f();
    }

    public int f() {
        return this.f8257b.h();
    }

    int g() {
        return this.f8257b.j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public x h() {
        return this.f8257b;
    }

    public r(int i10, int i11, org.bouncycastle.crypto.f fVar) {
        this(i10, i11, f.c(fVar.a()));
    }
}
