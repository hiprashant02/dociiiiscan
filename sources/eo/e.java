package eo;

import java.io.IOException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import km.u;
import org.bouncycastle.asn1.t;
/* loaded from: classes5.dex */
public class e extends KeyFactorySpi implements bn.b {
    @Override // java.security.KeyFactorySpi
    protected PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                em.f i10 = em.f.i(t.o(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                try {
                    if (pn.g.f50542n.n(i10.j().h())) {
                        pn.c k10 = pn.c.k(i10.m());
                        return new a(new tn.b(k10.m(), k10.l(), k10.i(), k10.j(), k10.n(), g.a(k10.h()).a()));
                    }
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                } catch (IOException unused) {
                    throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
                }
            } catch (IOException e10) {
                throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e10);
            }
        }
        throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
    }

    @Override // java.security.KeyFactorySpi
    protected PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (keySpec instanceof X509EncodedKeySpec) {
            try {
                u i10 = u.i(t.o(((X509EncodedKeySpec) keySpec).getEncoded()));
                try {
                    if (pn.g.f50542n.n(i10.h().h())) {
                        pn.d j10 = pn.d.j(i10.l());
                        return new b(new tn.c(j10.k(), j10.l(), j10.i(), g.a(j10.h()).a()));
                    }
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                } catch (IOException e10) {
                    throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + e10.getMessage());
                }
            } catch (IOException e11) {
                throw new InvalidKeySpecException(e11.toString());
            }
        }
        throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
    }

    @Override // java.security.KeyFactorySpi
    protected KeySpec engineGetKeySpec(Key key, Class cls) {
        return null;
    }

    @Override // java.security.KeyFactorySpi
    protected Key engineTranslateKey(Key key) {
        return null;
    }
}
