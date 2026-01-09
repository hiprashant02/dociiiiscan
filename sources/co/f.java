package co;

import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes5.dex */
class f {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, org.bouncycastle.asn1.q> f8209a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static Map<org.bouncycastle.asn1.q, String> f8210b = new HashMap();

    static {
        Map<String, org.bouncycastle.asn1.q> map = f8209a;
        org.bouncycastle.asn1.q qVar = bm.a.f7733c;
        map.put(KeyUtil.HMAC_KEY_HASH_ALGORITHM, qVar);
        Map<String, org.bouncycastle.asn1.q> map2 = f8209a;
        org.bouncycastle.asn1.q qVar2 = bm.a.f7737e;
        map2.put("SHA-512", qVar2);
        Map<String, org.bouncycastle.asn1.q> map3 = f8209a;
        org.bouncycastle.asn1.q qVar3 = bm.a.f7753m;
        map3.put("SHAKE128", qVar3);
        Map<String, org.bouncycastle.asn1.q> map4 = f8209a;
        org.bouncycastle.asn1.q qVar4 = bm.a.f7755n;
        map4.put("SHAKE256", qVar4);
        f8210b.put(qVar, KeyUtil.HMAC_KEY_HASH_ALGORITHM);
        f8210b.put(qVar2, "SHA-512");
        f8210b.put(qVar3, "SHAKE128");
        f8210b.put(qVar4, "SHAKE256");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static org.bouncycastle.crypto.f a(org.bouncycastle.asn1.q qVar) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(org.bouncycastle.asn1.q qVar) {
        String str = f8210b.get(qVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unrecognized digest oid: " + qVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static org.bouncycastle.asn1.q c(String str) {
        org.bouncycastle.asn1.q qVar = f8209a.get(str);
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalArgumentException("unrecognized digest name: " + str);
    }
}
