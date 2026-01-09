package en;

import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import eo.e;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import jo.c;
import lo.f;
import org.bouncycastle.asn1.q;
import pn.g;
/* loaded from: classes5.dex */
public final class a extends Provider implements zm.a {

    /* renamed from: a  reason: collision with root package name */
    private static String f42288a = "BouncyCastle Security Provider v1.71";

    /* renamed from: b  reason: collision with root package name */
    public static final zm.b f42289b = new b();

    /* renamed from: c  reason: collision with root package name */
    private static final Map f42290c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private static final Class f42291d = an.a.a(a.class, "java.security.cert.PKIXRevocationChecker");

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f42292e = {"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};

    /* renamed from: f  reason: collision with root package name */
    private static final String[] f42293f = {"SipHash", "SipHash128", "Poly1305"};

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f42294g = {AES256KeyLoader.AES_ALGORITHM, "ARC4", "ARIA", "Blowfish", "Camellia", "CAST5", "CAST6", "ChaCha", "DES", "DESede", "GOST28147", "Grainv1", "Grain128", "HC128", "HC256", "IDEA", "Noekeon", "RC2", "RC5", "RC6", "Rijndael", "Salsa20", "SEED", "Serpent", "Shacal2", "Skipjack", "SM4", "TEA", "Twofish", "Threefish", "VMPC", "VMPCKSA3", "XTEA", "XSalsa20", "OpenSSLPBKDF", "DSTU7624", "GOST3412_2015", "Zuc"};

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f42295h = {"X509", "IES", "COMPOSITE", "EXTERNAL"};

    /* renamed from: i  reason: collision with root package name */
    private static final String[] f42296i = {"DSA", "DH", "EC", AbstractDevicePopManager.KeyPairGeneratorAlgorithms.RSA, "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC", "LMS", "SPHINCSPlus"};

    /* renamed from: j  reason: collision with root package name */
    private static final String[] f42297j = {"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka", "Blake3"};

    /* renamed from: k  reason: collision with root package name */
    private static final String[] f42298k = {"BC", "BCFKS", "PKCS12"};

    /* renamed from: l  reason: collision with root package name */
    private static final String[] f42299l = {"DRBG"};

    /* renamed from: en.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    class C0524a implements PrivilegedAction {
        C0524a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            a.this.g();
            return null;
        }
    }

    public a() {
        super("BC", 1.71d, f42288a);
        AccessController.doPrivileged(new C0524a());
    }

    private void c(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            Class a10 = an.a.a(a.class, str + strArr[i10] + "$Mappings");
            if (a10 != null) {
                try {
                    ((bn.a) a10.newInstance()).a(this);
                } catch (Exception e10) {
                    throw new InternalError("cannot create instance of " + str + strArr[i10] + "$Mappings : " + e10);
                }
            }
        }
    }

    private void d() {
        b(pl.a.f50356e0, new c());
        b(pl.a.f50358f0, new c());
        b(pl.a.f50360g0, new c());
        b(pl.a.f50362h0, new c());
        b(g.f50546r, new io.c());
        b(g.f50550v, new fo.c());
        b(g.f50551w, new f());
        b(xl.a.f54954a, new f());
        b(g.F, new lo.g());
        b(xl.a.f54955b, new lo.g());
        b(g.f50541m, new eo.f());
        b(g.f50542n, new e());
        b(g.f50529a, new ho.c());
        b(g.X, new go.c());
        b(g.Y, new go.c());
        b(em.e.J0, new p002do.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        String str;
        String str2;
        c("org.bouncycastle.jcajce.provider.digest.", f42297j);
        c("org.bouncycastle.jcajce.provider.symmetric.", f42292e);
        c("org.bouncycastle.jcajce.provider.symmetric.", f42293f);
        c("org.bouncycastle.jcajce.provider.symmetric.", f42294g);
        c("org.bouncycastle.jcajce.provider.asymmetric.", f42295h);
        c("org.bouncycastle.jcajce.provider.asymmetric.", f42296i);
        c("org.bouncycastle.jcajce.provider.keystore.", f42298k);
        c("org.bouncycastle.jcajce.provider.drbg.", f42299l);
        d();
        put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        Class cls = f42291d;
        put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        if (cls != null) {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
        } else {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
        }
        put("CertPathBuilder.RFC3280", str2);
        put("CertPathValidator.PKIX", str);
        put("CertPathBuilder.PKIX", str2);
        put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
    }

    public void b(q qVar, bn.b bVar) {
        Map map = f42290c;
        synchronized (map) {
            map.put(qVar, bVar);
        }
    }
}
