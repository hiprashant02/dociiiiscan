package sn;

import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
class b {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, q> f52675a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static Map<q, String> f52676b = new HashMap();

    static {
        Map<String, q> map = f52675a;
        q qVar = bm.a.f7733c;
        map.put(KeyUtil.HMAC_KEY_HASH_ALGORITHM, qVar);
        Map<String, q> map2 = f52675a;
        q qVar2 = bm.a.f7737e;
        map2.put("SHA-512", qVar2);
        Map<String, q> map3 = f52675a;
        q qVar3 = bm.a.f7753m;
        map3.put("SHAKE128", qVar3);
        Map<String, q> map4 = f52675a;
        q qVar4 = bm.a.f7755n;
        map4.put("SHAKE256", qVar4);
        f52676b.put(qVar, KeyUtil.HMAC_KEY_HASH_ALGORITHM);
        f52676b.put(qVar2, "SHA-512");
        f52676b.put(qVar3, "SHAKE128");
        f52676b.put(qVar4, "SHAKE256");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static org.bouncycastle.crypto.f a(q qVar) {
        if (qVar.n(bm.a.f7733c)) {
            return new rm.g();
        }
        if (qVar.n(bm.a.f7737e)) {
            return new rm.j();
        }
        if (qVar.n(bm.a.f7753m)) {
            return new rm.k(128);
        }
        if (qVar.n(bm.a.f7755n)) {
            return new rm.k(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + qVar);
    }
}
