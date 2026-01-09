package ln;

import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import dn.c;
import dn.d;
import em.e;
import em.f;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import km.u;
import lm.g;
import org.bouncycastle.asn1.q;
import org.bouncycastle.openssl.PEMException;
/* loaded from: classes5.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private static final Map f48627b;

    /* renamed from: a  reason: collision with root package name */
    private d f48628a = new c();

    static {
        HashMap hashMap = new HashMap();
        f48627b = hashMap;
        hashMap.put(g.f48600g1, "ECDSA");
        hashMap.put(e.f42196b, AbstractDevicePopManager.KeyPairGeneratorAlgorithms.RSA);
        hashMap.put(g.R1, "DSA");
    }

    private KeyFactory a(km.a aVar) {
        q h10 = aVar.h();
        String str = (String) f48627b.get(h10);
        if (str == null) {
            str = h10.w();
        }
        try {
            return this.f48628a.c(str);
        } catch (NoSuchAlgorithmException e10) {
            if (str.equals("ECDSA")) {
                return this.f48628a.c("EC");
            }
            throw e10;
        }
    }

    public KeyPair b(kn.c cVar) {
        try {
            KeyFactory a10 = a(cVar.a().j());
            return new KeyPair(a10.generatePublic(new X509EncodedKeySpec(cVar.b().getEncoded())), a10.generatePrivate(new PKCS8EncodedKeySpec(cVar.a().getEncoded())));
        } catch (Exception e10) {
            throw new PEMException("unable to convert key pair: " + e10.getMessage(), e10);
        }
    }

    public PrivateKey c(f fVar) {
        try {
            return a(fVar.j()).generatePrivate(new PKCS8EncodedKeySpec(fVar.getEncoded()));
        } catch (Exception e10) {
            throw new PEMException("unable to convert key pair: " + e10.getMessage(), e10);
        }
    }

    public PublicKey d(u uVar) {
        try {
            return a(uVar.h()).generatePublic(new X509EncodedKeySpec(uVar.getEncoded()));
        } catch (Exception e10) {
            throw new PEMException("unable to convert key pair: " + e10.getMessage(), e10);
        }
    }
}
