package cn;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
public class a implements AlgorithmParameterSpec {

    /* renamed from: c  reason: collision with root package name */
    private static Map f8175c;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f8176a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f8177b;

    static {
        HashMap hashMap = new HashMap();
        f8175c = hashMap;
        hashMap.put(sl.a.f52628h, "E-A");
        f8175c.put(sl.a.f52629i, "E-B");
        f8175c.put(sl.a.f52630j, "E-C");
        f8175c.put(sl.a.f52631k, "E-D");
        f8175c.put(fm.a.f42658t, "Param-Z");
    }

    public a(String str) {
        this.f8176a = null;
        this.f8177b = null;
        this.f8177b = sm.b.f(str);
    }

    private static String a(q qVar) {
        String str = (String) f8175c.get(qVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unknown OID: " + qVar);
    }

    public a(q qVar, byte[] bArr) {
        this(a(qVar));
        this.f8176a = oo.a.e(bArr);
    }
}
