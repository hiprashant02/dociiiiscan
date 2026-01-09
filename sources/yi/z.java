package yi;

import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import com.yubico.yubikit.piv.KeyType;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.NoSuchPaddingException;
import yi.c;
import yi.g;
import yi.v;
/* compiled from: PivProvider.java */
/* loaded from: classes5.dex */
public class z extends Provider {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, String> f55334c = Collections.singletonMap("SupportedKeyClasses", v.b.class.getName());

    /* renamed from: d  reason: collision with root package name */
    private static final Map<String, String> f55335d = Collections.singletonMap("SupportedKeyClasses", v.c.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> f55336a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<KeyType, KeyPair> f55337b;

    /* compiled from: PivProvider.java */
    /* loaded from: classes5.dex */
    class a extends Provider.Service {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ wi.a f55338a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Provider provider, String str, String str2, String str3, List list, Map map, wi.a aVar) {
            super(provider, str, str2, str3, list, map);
            this.f55338a = aVar;
        }

        @Override // java.security.Provider.Service
        public Object newInstance(Object obj) {
            return new c.b(this.f55338a);
        }
    }

    /* compiled from: PivProvider.java */
    /* loaded from: classes5.dex */
    class b extends Provider.Service {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ wi.a f55340a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Provider provider, String str, String str2, String str3, List list, Map map, wi.a aVar) {
            super(provider, str, str2, str3, list, map);
            this.f55340a = aVar;
        }

        @Override // java.security.Provider.Service
        public Object newInstance(Object obj) {
            return new g.b(this.f55340a);
        }
    }

    /* compiled from: PivProvider.java */
    /* loaded from: classes5.dex */
    class c extends Provider.Service {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ wi.a f55342a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Provider provider, String str, String str2, String str3, List list, Map map, wi.a aVar) {
            super(provider, str, str2, str3, list, map);
            this.f55342a = aVar;
        }

        @Override // java.security.Provider.Service
        public Object newInstance(Object obj) {
            return new g.a(this.f55342a);
        }
    }

    /* compiled from: PivProvider.java */
    /* loaded from: classes5.dex */
    class d extends Provider.Service {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ wi.a f55344a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Provider provider, String str, String str2, String str3, List list, Map map, wi.a aVar) {
            super(provider, str, str2, str3, list, map);
            this.f55344a = aVar;
        }

        @Override // java.security.Provider.Service
        public Object newInstance(Object obj) {
            return new s(this.f55344a);
        }
    }

    /* compiled from: PivProvider.java */
    /* loaded from: classes5.dex */
    class e extends Provider.Service {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ wi.a f55346a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Provider provider, String str, String str2, String str3, List list, Map map, wi.a aVar) {
            super(provider, str, str2, str3, list, map);
            this.f55346a = aVar;
        }

        @Override // java.security.Provider.Service
        public Object newInstance(Object obj) {
            return new yi.d(this.f55346a);
        }
    }

    /* compiled from: PivProvider.java */
    /* loaded from: classes5.dex */
    private class f extends Provider.Service {

        /* renamed from: a  reason: collision with root package name */
        private final String f55348a;

        public f(String str, String str2, List<String> list) {
            super(z.this, "Signature", str, c.a.class.getName(), list, z.f55334c);
            this.f55348a = str2;
        }

        @Override // java.security.Provider.Service
        public Object newInstance(Object obj) {
            return new c.a(z.this.f55336a, this.f55348a);
        }
    }

    /* compiled from: PivProvider.java */
    /* loaded from: classes5.dex */
    private class g extends Provider.Service {
        public g() {
            super(z.this, "Cipher", AbstractDevicePopManager.KeyPairGeneratorAlgorithms.RSA, yi.b.class.getName(), null, z.f55335d);
        }

        @Override // java.security.Provider.Service
        public Object newInstance(Object obj) {
            try {
                return new yi.b(z.this.f55336a, z.this.f55337b);
            } catch (NoSuchPaddingException e10) {
                throw new NoSuchAlgorithmException(e10);
            }
        }
    }

    /* compiled from: PivProvider.java */
    /* loaded from: classes5.dex */
    private class h extends Provider.Service {
        public h(String str) {
            super(z.this, "Signature", str, a0.class.getName(), null, z.f55335d);
        }

        @Override // java.security.Provider.Service
        public Object newInstance(Object obj) {
            try {
                return new a0(z.this.f55336a, z.this.f55337b, getAlgorithm());
            } catch (NoSuchPaddingException unused) {
                throw new NoSuchAlgorithmException("No underlying Provider supporting " + getAlgorithm() + " available.");
            }
        }
    }

    public z(com.yubico.yubikit.piv.a aVar) {
        this(new y(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(com.yubico.yubikit.piv.a aVar, wi.a aVar2) {
        aVar2.invoke(wi.d.d(aVar));
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized boolean equals(Object obj) {
        boolean z10;
        if (obj instanceof z) {
            if (super.equals(obj)) {
                z10 = true;
            }
        }
        z10 = false;
        return z10;
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized int hashCode() {
        return super.hashCode();
    }

    public z(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar) {
        super("YKPiv", 1.0d, "JCA Provider for YubiKey PIV");
        this.f55337b = new HashMap();
        this.f55336a = aVar;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("EC ");
        Map<String, String> map = f55334c;
        sb2.append(map);
        si.a.a(sb2.toString());
        si.a.a("RSA " + f55335d);
        putService(new a(this, "Signature", "NONEwithECDSA", c.b.class.getName(), null, map, aVar));
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(AbstractDevicePopManager.KeyPairGeneratorAlgorithms.RSA);
            long currentTimeMillis = System.currentTimeMillis();
            KeyType[] keyTypeArr = {KeyType.RSA1024, KeyType.RSA2048};
            for (int i10 = 0; i10 < 2; i10++) {
                KeyType keyType = keyTypeArr[i10];
                keyPairGenerator.initialize(keyType.params.f41217b);
                this.f55337b.put(keyType, keyPairGenerator.generateKeyPair());
            }
            long currentTimeMillis2 = System.currentTimeMillis();
            si.a.a("TIME TAKEN: " + (currentTimeMillis2 - currentTimeMillis));
            putService(new g());
        } catch (NoSuchAlgorithmException e10) {
            si.a.b("Unable to support RSA, no underlying Provider with RSA capability", e10);
        }
        Set<String> algorithms = Security.getAlgorithms("MessageDigest");
        for (String str : Security.getAlgorithms("Signature")) {
            String upperCase = str.toUpperCase();
            if (upperCase.endsWith("WITHECDSA")) {
                String substring = upperCase.substring(0, upperCase.length() - 9);
                substring = algorithms.contains(substring) ? substring : substring.replace("SHA", "SHA-");
                if (algorithms.contains(substring)) {
                    putService(new f(upperCase, substring, null));
                }
            } else if (!this.f55337b.isEmpty() && upperCase.endsWith("WITHRSA")) {
                putService(new h(upperCase));
            } else if (!this.f55337b.isEmpty() && upperCase.endsWith("PSS")) {
                putService(new h(upperCase));
            } else if (upperCase.equals("ECDSA")) {
                putService(new f("ECDSA", IDevicePopManager.SHA_1, Collections.singletonList("SHA1withECDSA")));
            }
        }
        putService(new b(this, "KeyPairGenerator", "YKPivRSA", g.b.class.getName(), null, null, aVar));
        putService(new c(this, "KeyPairGenerator", "YKPivEC", g.a.class.getName(), null, null, aVar));
        putService(new d(this, "KeyStore", "YKPiv", s.class.getName(), null, null, aVar));
        putService(new e(this, "KeyAgreement", "ECDH", yi.d.class.getName(), null, f55334c, aVar));
    }
}
