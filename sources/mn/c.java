package mn;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f48964a;

    /* renamed from: b  reason: collision with root package name */
    private static final Map f48965b;

    static {
        HashMap hashMap = new HashMap();
        f48964a = hashMap;
        HashMap hashMap2 = new HashMap();
        f48965b = hashMap2;
        hashMap.put(em.e.f42223k, "RSASSA-PSS");
        hashMap.put(ul.a.f53823d, "ED25519");
        hashMap.put(ul.a.f53824e, "ED448");
        hashMap.put(new q("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        hashMap.put(em.e.f42235o, "SHA224WITHRSA");
        hashMap.put(em.e.f42226l, "SHA256WITHRSA");
        hashMap.put(em.e.f42229m, "SHA384WITHRSA");
        hashMap.put(em.e.f42232n, "SHA512WITHRSA");
        hashMap.put(rl.a.B2, "SHAKE128WITHRSAPSS");
        hashMap.put(rl.a.C2, "SHAKE256WITHRSAPSS");
        hashMap.put(sl.a.f52634n, "GOST3411WITHGOST3410");
        hashMap.put(sl.a.f52635o, "GOST3411WITHECGOST3410");
        hashMap.put(fm.a.f42647i, "GOST3411-2012-256WITHECGOST3410-2012-256");
        hashMap.put(fm.a.f42648j, "GOST3411-2012-512WITHECGOST3410-2012-512");
        hashMap.put(ql.a.f51149d, "SHA1WITHPLAIN-ECDSA");
        hashMap.put(ql.a.f51150e, "SHA224WITHPLAIN-ECDSA");
        hashMap.put(ql.a.f51151f, "SHA256WITHPLAIN-ECDSA");
        hashMap.put(ql.a.f51152g, "SHA384WITHPLAIN-ECDSA");
        hashMap.put(ql.a.f51153h, "SHA512WITHPLAIN-ECDSA");
        hashMap.put(ql.a.f51155j, "SHA3-224WITHPLAIN-ECDSA");
        hashMap.put(ql.a.f51156k, "SHA3-256WITHPLAIN-ECDSA");
        hashMap.put(ql.a.f51157l, "SHA3-384WITHPLAIN-ECDSA");
        hashMap.put(ql.a.f51158m, "SHA3-512WITHPLAIN-ECDSA");
        hashMap.put(ql.a.f51154i, "RIPEMD160WITHPLAIN-ECDSA");
        hashMap.put(tl.a.f53106s, "SHA1WITHCVC-ECDSA");
        hashMap.put(tl.a.f53107t, "SHA224WITHCVC-ECDSA");
        hashMap.put(tl.a.f53108u, "SHA256WITHCVC-ECDSA");
        hashMap.put(tl.a.f53109v, "SHA384WITHCVC-ECDSA");
        hashMap.put(tl.a.f53110w, "SHA512WITHCVC-ECDSA");
        hashMap.put(xl.a.f54954a, "XMSS");
        hashMap.put(xl.a.f54955b, "XMSSMT");
        hashMap.put(hm.a.f44652g, "RIPEMD128WITHRSA");
        hashMap.put(hm.a.f44651f, "RIPEMD160WITHRSA");
        hashMap.put(hm.a.f44653h, "RIPEMD256WITHRSA");
        hashMap.put(new q("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        hashMap.put(new q("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        hashMap.put(new q("1.2.840.10040.4.3"), "SHA1WITHDSA");
        hashMap.put(lm.g.f48596e1, "SHA1WITHECDSA");
        hashMap.put(lm.g.f48604i1, "SHA224WITHECDSA");
        hashMap.put(lm.g.f48606j1, "SHA256WITHECDSA");
        hashMap.put(lm.g.f48608k1, "SHA384WITHECDSA");
        hashMap.put(lm.g.f48610l1, "SHA512WITHECDSA");
        hashMap.put(rl.a.D2, "SHAKE128WITHECDSA");
        hashMap.put(rl.a.E2, "SHAKE256WITHECDSA");
        hashMap.put(dm.a.f41532k, "SHA1WITHRSA");
        hashMap.put(dm.a.f41531j, "SHA1WITHDSA");
        hashMap.put(bm.a.X, "SHA224WITHDSA");
        hashMap.put(bm.a.Y, "SHA256WITHDSA");
        hashMap2.put(dm.a.f41530i, "SHA1");
        hashMap2.put(bm.a.f7739f, "SHA224");
        hashMap2.put(bm.a.f7733c, "SHA256");
        hashMap2.put(bm.a.f7735d, "SHA384");
        hashMap2.put(bm.a.f7737e, "SHA512");
        hashMap2.put(bm.a.f7745i, "SHA3-224");
        hashMap2.put(bm.a.f7747j, "SHA3-256");
        hashMap2.put(bm.a.f7749k, "SHA3-384");
        hashMap2.put(bm.a.f7751l, "SHA3-512");
        hashMap2.put(hm.a.f44648c, "RIPEMD128");
        hashMap2.put(hm.a.f44647b, "RIPEMD160");
        hashMap2.put(hm.a.f44649d, "RIPEMD256");
    }
}
