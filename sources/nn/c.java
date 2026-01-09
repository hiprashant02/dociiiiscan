package nn;

import com.ironsource.hk;
import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import dn.d;
import em.e;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.q;
import org.bouncycastle.operator.OperatorCreationException;
/* loaded from: classes5.dex */
class c {

    /* renamed from: b  reason: collision with root package name */
    private static final Map f49291b;

    /* renamed from: c  reason: collision with root package name */
    private static final Map f49292c;

    /* renamed from: d  reason: collision with root package name */
    private static final Map f49293d;

    /* renamed from: e  reason: collision with root package name */
    private static final Map f49294e;

    /* renamed from: f  reason: collision with root package name */
    private static final Map f49295f;

    /* renamed from: g  reason: collision with root package name */
    private static mn.c f49296g;

    /* renamed from: a  reason: collision with root package name */
    private d f49297a;

    static {
        HashMap hashMap = new HashMap();
        f49291b = hashMap;
        HashMap hashMap2 = new HashMap();
        f49292c = hashMap2;
        HashMap hashMap3 = new HashMap();
        f49293d = hashMap3;
        HashMap hashMap4 = new HashMap();
        f49294e = hashMap4;
        HashMap hashMap5 = new HashMap();
        f49295f = hashMap5;
        f49296g = new mn.c();
        hashMap.put(dm.a.f41530i, "SHA1");
        hashMap.put(bm.a.f7739f, "SHA224");
        hashMap.put(bm.a.f7733c, "SHA256");
        hashMap.put(bm.a.f7735d, "SHA384");
        hashMap.put(bm.a.f7737e, "SHA512");
        hashMap.put(hm.a.f44648c, "RIPEMD128");
        hashMap.put(hm.a.f44647b, "RIPEMD160");
        hashMap.put(hm.a.f44649d, "RIPEMD256");
        hashMap2.put(e.f42196b, hk.f24672b);
        hashMap2.put(sl.a.f52633m, "ECGOST3410");
        q qVar = e.T1;
        hashMap3.put(qVar, "DESEDEWrap");
        hashMap3.put(e.U1, "RC2Wrap");
        q qVar2 = bm.a.B;
        hashMap3.put(qVar2, "AESWrap");
        q qVar3 = bm.a.J;
        hashMap3.put(qVar3, "AESWrap");
        q qVar4 = bm.a.R;
        hashMap3.put(qVar4, "AESWrap");
        q qVar5 = cm.a.f8172d;
        hashMap3.put(qVar5, "CamelliaWrap");
        q qVar6 = cm.a.f8173e;
        hashMap3.put(qVar6, "CamelliaWrap");
        q qVar7 = cm.a.f8174f;
        hashMap3.put(qVar7, "CamelliaWrap");
        q qVar8 = zl.a.f56836d;
        hashMap3.put(qVar8, "SEEDWrap");
        q qVar9 = e.E;
        hashMap3.put(qVar9, "DESede");
        hashMap5.put(qVar, oo.d.c(192));
        hashMap5.put(qVar2, oo.d.c(128));
        hashMap5.put(qVar3, oo.d.c(192));
        hashMap5.put(qVar4, oo.d.c(256));
        hashMap5.put(qVar5, oo.d.c(128));
        hashMap5.put(qVar6, oo.d.c(192));
        hashMap5.put(qVar7, oo.d.c(256));
        hashMap5.put(qVar8, oo.d.c(128));
        hashMap5.put(qVar9, oo.d.c(192));
        hashMap4.put(bm.a.f7764w, AES256KeyLoader.AES_ALGORITHM);
        hashMap4.put(bm.a.f7766y, AES256KeyLoader.AES_ALGORITHM);
        hashMap4.put(bm.a.G, AES256KeyLoader.AES_ALGORITHM);
        hashMap4.put(bm.a.O, AES256KeyLoader.AES_ALGORITHM);
        hashMap4.put(qVar9, "DESede");
        hashMap4.put(e.F, "RC2");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(d dVar) {
        this.f49297a = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AlgorithmParameters a(km.a aVar) {
        if (aVar.h().n(e.f42196b)) {
            return null;
        }
        try {
            AlgorithmParameters e10 = this.f49297a.e(aVar.h().w());
            try {
                e10.init(aVar.k().d().getEncoded());
                return e10;
            } catch (IOException e11) {
                throw new OperatorCreationException("cannot initialise algorithm parameters: " + e11.getMessage(), e11);
            }
        } catch (NoSuchAlgorithmException unused) {
            return null;
        } catch (NoSuchProviderException e12) {
            throw new OperatorCreationException("cannot create algorithm parameters: " + e12.getMessage(), e12);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cipher b(q qVar, Map map) {
        String str;
        try {
            if (!map.isEmpty()) {
                str = (String) map.get(qVar);
            } else {
                str = null;
            }
            if (str == null) {
                str = (String) f49292c.get(qVar);
            }
            if (str != null) {
                try {
                    return this.f49297a.a(str);
                } catch (NoSuchAlgorithmException unused) {
                    if (str.equals(hk.f24672b)) {
                        try {
                            return this.f49297a.a("RSA/NONE/PKCS1Padding");
                        } catch (NoSuchAlgorithmException unused2) {
                        }
                    }
                }
            }
            return this.f49297a.a(qVar.w());
        } catch (GeneralSecurityException e10) {
            throw new OperatorCreationException("cannot create cipher: " + e10.getMessage(), e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c(q qVar) {
        String str = (String) f49294e.get(qVar);
        if (str != null) {
            return str;
        }
        return qVar.w();
    }
}
