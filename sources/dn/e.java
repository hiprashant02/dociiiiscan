package dn;

import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static Map<q, String> f41536a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static Map<String, km.a> f41537b = new HashMap();

    static {
        f41536a.put(em.e.I, "MD2");
        f41536a.put(em.e.J, "MD4");
        f41536a.put(em.e.K, "MD5");
        Map<q, String> map = f41536a;
        q qVar = dm.a.f41530i;
        map.put(qVar, IDevicePopManager.SHA_1);
        Map<q, String> map2 = f41536a;
        q qVar2 = bm.a.f7739f;
        map2.put(qVar2, "SHA-224");
        Map<q, String> map3 = f41536a;
        q qVar3 = bm.a.f7733c;
        map3.put(qVar3, KeyUtil.HMAC_KEY_HASH_ALGORITHM);
        Map<q, String> map4 = f41536a;
        q qVar4 = bm.a.f7735d;
        map4.put(qVar4, "SHA-384");
        Map<q, String> map5 = f41536a;
        q qVar5 = bm.a.f7737e;
        map5.put(qVar5, "SHA-512");
        f41536a.put(bm.a.f7741g, "SHA-512(224)");
        f41536a.put(bm.a.f7743h, "SHA-512(256)");
        f41536a.put(hm.a.f44648c, "RIPEMD-128");
        f41536a.put(hm.a.f44647b, "RIPEMD-160");
        f41536a.put(hm.a.f44649d, "RIPEMD-128");
        f41536a.put(yl.a.f55381d, "RIPEMD-128");
        f41536a.put(yl.a.f55380c, "RIPEMD-160");
        f41536a.put(sl.a.f52622b, "GOST3411");
        f41536a.put(wl.a.f54400g, "Tiger");
        f41536a.put(yl.a.f55382e, "Whirlpool");
        Map<q, String> map6 = f41536a;
        q qVar6 = bm.a.f7745i;
        map6.put(qVar6, "SHA3-224");
        Map<q, String> map7 = f41536a;
        q qVar7 = bm.a.f7747j;
        map7.put(qVar7, "SHA3-256");
        Map<q, String> map8 = f41536a;
        q qVar8 = bm.a.f7749k;
        map8.put(qVar8, "SHA3-384");
        Map<q, String> map9 = f41536a;
        q qVar9 = bm.a.f7751l;
        map9.put(qVar9, "SHA3-512");
        f41536a.put(bm.a.f7753m, "SHAKE128");
        f41536a.put(bm.a.f7755n, "SHAKE256");
        f41536a.put(vl.a.f53963b0, "SM3");
        Map<q, String> map10 = f41536a;
        q qVar10 = am.a.N;
        map10.put(qVar10, "BLAKE3-256");
        f41537b.put(IDevicePopManager.SHA_1, new km.a(qVar, i1.f49764b));
        f41537b.put("SHA-224", new km.a(qVar2));
        f41537b.put(KeyUtil.HMAC_KEY_HASH_ALGORITHM, new km.a(qVar3));
        f41537b.put("SHA-384", new km.a(qVar4));
        f41537b.put("SHA-512", new km.a(qVar5));
        f41537b.put("SHA3-224", new km.a(qVar6));
        f41537b.put("SHA3-256", new km.a(qVar7));
        f41537b.put("SHA3-384", new km.a(qVar8));
        f41537b.put("SHA3-512", new km.a(qVar9));
        f41537b.put("BLAKE3-256", new km.a(qVar10));
    }

    public static km.a a(String str) {
        if (f41537b.containsKey(str)) {
            return f41537b.get(str);
        }
        throw new IllegalArgumentException("unknown digest: " + str);
    }
}
