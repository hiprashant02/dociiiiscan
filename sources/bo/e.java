package bo;

import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.q;
import pn.g;
import qn.f;
import rm.j;
import rm.k;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    static final km.a f7769a;

    /* renamed from: b  reason: collision with root package name */
    static final km.a f7770b;

    /* renamed from: c  reason: collision with root package name */
    static final km.a f7771c;

    /* renamed from: d  reason: collision with root package name */
    static final km.a f7772d;

    /* renamed from: e  reason: collision with root package name */
    static final km.a f7773e;

    /* renamed from: f  reason: collision with root package name */
    static final km.a f7774f;

    /* renamed from: g  reason: collision with root package name */
    static final km.a f7775g;

    /* renamed from: h  reason: collision with root package name */
    static final km.a f7776h;

    /* renamed from: i  reason: collision with root package name */
    static final Map f7777i;

    /* renamed from: j  reason: collision with root package name */
    static final Map f7778j;

    /* renamed from: k  reason: collision with root package name */
    static final Map f7779k;

    /* renamed from: l  reason: collision with root package name */
    static final Map f7780l;

    /* renamed from: m  reason: collision with root package name */
    static final Map f7781m;

    /* renamed from: n  reason: collision with root package name */
    static final Map f7782n;

    /* renamed from: o  reason: collision with root package name */
    static final Map f7783o;

    /* renamed from: p  reason: collision with root package name */
    static final Map f7784p;

    /* renamed from: q  reason: collision with root package name */
    static final Map f7785q;

    static {
        q qVar = g.X;
        f7769a = new km.a(qVar);
        q qVar2 = g.Y;
        f7770b = new km.a(qVar2);
        f7771c = new km.a(bm.a.f7747j);
        f7772d = new km.a(bm.a.f7743h);
        f7773e = new km.a(bm.a.f7733c);
        f7774f = new km.a(bm.a.f7737e);
        f7775g = new km.a(bm.a.f7753m);
        f7776h = new km.a(bm.a.f7755n);
        HashMap hashMap = new HashMap();
        f7777i = hashMap;
        HashMap hashMap2 = new HashMap();
        f7778j = hashMap2;
        HashMap hashMap3 = new HashMap();
        f7779k = hashMap3;
        HashMap hashMap4 = new HashMap();
        f7780l = hashMap4;
        HashMap hashMap5 = new HashMap();
        f7781m = hashMap5;
        HashMap hashMap6 = new HashMap();
        f7782n = hashMap6;
        HashMap hashMap7 = new HashMap();
        f7783o = hashMap7;
        f7784p = new HashMap();
        f7785q = new HashMap();
        hashMap.put(qVar, oo.d.c(5));
        hashMap.put(qVar2, oo.d.c(6));
        f fVar = f.f51222n;
        q qVar3 = pl.a.f50378p0;
        hashMap6.put(fVar, qVar3);
        f fVar2 = f.f51223o;
        q qVar4 = pl.a.f50380q0;
        hashMap6.put(fVar2, qVar4);
        f fVar3 = f.f51224p;
        q qVar5 = pl.a.f50382r0;
        hashMap6.put(fVar3, qVar5);
        f fVar4 = f.f51225q;
        q qVar6 = pl.a.f50384s0;
        hashMap6.put(fVar4, qVar6);
        f fVar5 = f.f51226r;
        q qVar7 = pl.a.f50386t0;
        hashMap6.put(fVar5, qVar7);
        f fVar6 = f.f51227s;
        q qVar8 = pl.a.f50388u0;
        hashMap6.put(fVar6, qVar8);
        f fVar7 = f.f51228t;
        q qVar9 = pl.a.f50390v0;
        hashMap6.put(fVar7, qVar9);
        f fVar8 = f.f51229u;
        q qVar10 = pl.a.f50392w0;
        hashMap6.put(fVar8, qVar10);
        f fVar9 = f.f51230v;
        q qVar11 = pl.a.f50394x0;
        hashMap6.put(fVar9, qVar11);
        f fVar10 = f.f51231w;
        q qVar12 = pl.a.f50396y0;
        hashMap6.put(fVar10, qVar12);
        hashMap7.put(qVar3, fVar);
        hashMap7.put(qVar4, fVar2);
        hashMap7.put(qVar5, fVar3);
        hashMap7.put(qVar6, fVar4);
        hashMap7.put(qVar7, fVar5);
        hashMap7.put(qVar8, fVar6);
        hashMap7.put(qVar9, fVar7);
        hashMap7.put(qVar10, fVar8);
        hashMap7.put(qVar11, fVar9);
        hashMap7.put(qVar12, fVar10);
        rn.d dVar = rn.d.f52114m;
        q qVar13 = pl.a.A0;
        hashMap2.put(dVar, qVar13);
        rn.d dVar2 = rn.d.f52115n;
        q qVar14 = pl.a.B0;
        hashMap2.put(dVar2, qVar14);
        rn.d dVar3 = rn.d.f52116o;
        q qVar15 = pl.a.C0;
        hashMap2.put(dVar3, qVar15);
        rn.d dVar4 = rn.d.f52117p;
        q qVar16 = pl.a.D0;
        hashMap2.put(dVar4, qVar16);
        rn.d dVar5 = rn.d.f52118q;
        q qVar17 = pl.a.E0;
        hashMap2.put(dVar5, qVar17);
        rn.d dVar6 = rn.d.f52119r;
        q qVar18 = pl.a.F0;
        hashMap2.put(dVar6, qVar18);
        hashMap3.put(qVar13, dVar);
        hashMap3.put(qVar14, dVar2);
        hashMap3.put(qVar15, dVar3);
        hashMap3.put(qVar16, dVar4);
        hashMap3.put(qVar17, dVar5);
        hashMap3.put(qVar18, dVar6);
        yn.d dVar7 = yn.d.f55419e;
        q qVar19 = pl.a.H0;
        hashMap4.put(dVar7, qVar19);
        yn.d dVar8 = yn.d.f55420f;
        q qVar20 = pl.a.I0;
        hashMap4.put(dVar8, qVar20);
        yn.d dVar9 = yn.d.f55421g;
        q qVar21 = pl.a.J0;
        hashMap4.put(dVar9, qVar21);
        yn.d dVar10 = yn.d.f55422h;
        q qVar22 = pl.a.K0;
        hashMap4.put(dVar10, qVar22);
        yn.d dVar11 = yn.d.f55423i;
        q qVar23 = pl.a.L0;
        hashMap4.put(dVar11, qVar23);
        yn.d dVar12 = yn.d.f55424j;
        q qVar24 = pl.a.M0;
        hashMap4.put(dVar12, qVar24);
        yn.d dVar13 = yn.d.f55425k;
        q qVar25 = pl.a.N0;
        hashMap4.put(dVar13, qVar25);
        yn.d dVar14 = yn.d.f55426l;
        q qVar26 = pl.a.O0;
        hashMap4.put(dVar14, qVar26);
        yn.d dVar15 = yn.d.f55427m;
        q qVar27 = pl.a.P0;
        hashMap4.put(dVar15, qVar27);
        hashMap5.put(qVar19, dVar7);
        hashMap5.put(qVar20, dVar8);
        hashMap5.put(qVar21, dVar9);
        hashMap5.put(qVar22, dVar10);
        hashMap5.put(qVar23, dVar11);
        hashMap5.put(qVar24, dVar12);
        hashMap5.put(qVar25, dVar13);
        hashMap5.put(qVar26, dVar14);
        hashMap5.put(qVar27, dVar15);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q a(rn.d dVar) {
        return (q) f7778j.get(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static rn.d b(q qVar) {
        return (rn.d) f7779k.get(qVar);
    }

    public static km.a c(String str) {
        if (str.equals(IDevicePopManager.SHA_1)) {
            return new km.a(dm.a.f41530i, i1.f49764b);
        }
        if (str.equals("SHA-224")) {
            return new km.a(bm.a.f7739f);
        }
        if (str.equals(KeyUtil.HMAC_KEY_HASH_ALGORITHM)) {
            return new km.a(bm.a.f7733c);
        }
        if (str.equals("SHA-384")) {
            return new km.a(bm.a.f7735d);
        }
        if (str.equals("SHA-512")) {
            return new km.a(bm.a.f7737e);
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static org.bouncycastle.crypto.f d(q qVar) {
        if (qVar.n(bm.a.f7733c)) {
            return new rm.g();
        }
        if (qVar.n(bm.a.f7737e)) {
            return new j();
        }
        if (qVar.n(bm.a.f7753m)) {
            return new k(128);
        }
        if (qVar.n(bm.a.f7755n)) {
            return new k(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + qVar);
    }

    public static String e(q qVar) {
        if (qVar.n(dm.a.f41530i)) {
            return IDevicePopManager.SHA_1;
        }
        if (qVar.n(bm.a.f7739f)) {
            return "SHA-224";
        }
        if (qVar.n(bm.a.f7733c)) {
            return KeyUtil.HMAC_KEY_HASH_ALGORITHM;
        }
        if (qVar.n(bm.a.f7735d)) {
            return "SHA-384";
        }
        if (qVar.n(bm.a.f7737e)) {
            return "SHA-512";
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + qVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q f(f fVar) {
        return (q) f7782n.get(fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f g(q qVar) {
        return (f) f7783o.get(qVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static km.a h(int i10) {
        if (i10 != 5) {
            if (i10 == 6) {
                return f7770b;
            }
            throw new IllegalArgumentException("unknown security category: " + i10);
        }
        return f7769a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int i(km.a aVar) {
        return ((Integer) f7777i.get(aVar.h())).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q j(yn.d dVar) {
        return (q) f7780l.get(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static yn.d k(q qVar) {
        return (yn.d) f7781m.get(qVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static km.a l(String str) {
        if (str.equals("SHA3-256")) {
            return f7771c;
        }
        if (str.equals("SHA-512/256")) {
            return f7772d;
        }
        throw new IllegalArgumentException("unknown tree digest: " + str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String m(pn.j jVar) {
        km.a i10 = jVar.i();
        if (i10.h().n(f7771c.h())) {
            return "SHA3-256";
        }
        if (i10.h().n(f7772d.h())) {
            return "SHA-512/256";
        }
        throw new IllegalArgumentException("unknown tree digest: " + i10.h());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q n(ao.e eVar) {
        int intValue = ao.e.a(eVar).intValue();
        if ((intValue & 131072) == 131072) {
            return pl.a.f50358f0;
        }
        if ((intValue & 5) != 5 && (intValue & 6) != 6) {
            return pl.a.f50360g0;
        }
        return pl.a.f50362h0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static km.a o(String str) {
        if (str.equals(KeyUtil.HMAC_KEY_HASH_ALGORITHM)) {
            return f7773e;
        }
        if (str.equals("SHA-512")) {
            return f7774f;
        }
        if (str.equals("SHAKE128")) {
            return f7775g;
        }
        if (str.equals("SHAKE256")) {
            return f7776h;
        }
        throw new IllegalArgumentException("unknown tree digest: " + str);
    }
}
