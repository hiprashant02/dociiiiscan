package io.grpc.okhttp.internal;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
/* compiled from: ConnectionSpec.java */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    private static final CipherSuite[] f46449e;

    /* renamed from: f  reason: collision with root package name */
    public static final a f46450f;

    /* renamed from: g  reason: collision with root package name */
    public static final a f46451g;

    /* renamed from: h  reason: collision with root package name */
    public static final a f46452h;

    /* renamed from: a  reason: collision with root package name */
    final boolean f46453a;

    /* renamed from: b  reason: collision with root package name */
    private final String[] f46454b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f46455c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f46456d;

    static {
        CipherSuite[] cipherSuiteArr = {CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        f46449e = cipherSuiteArr;
        b f10 = new b(true).f(cipherSuiteArr);
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        a e10 = f10.i(tlsVersion, tlsVersion2).h(true).e();
        f46450f = e10;
        f46451g = new b(e10).i(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).h(true).e();
        f46452h = new b(false).e();
    }

    private a e(SSLSocket sSLSocket, boolean z10) {
        String[] strArr;
        if (this.f46454b != null) {
            strArr = (String[]) h.c(String.class, this.f46454b, sSLSocket.getEnabledCipherSuites());
        } else {
            strArr = null;
        }
        if (z10 && Arrays.asList(sSLSocket.getSupportedCipherSuites()).contains("TLS_FALLBACK_SCSV")) {
            if (strArr == null) {
                strArr = sSLSocket.getEnabledCipherSuites();
            }
            int length = strArr.length + 1;
            String[] strArr2 = new String[length];
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            strArr2[length - 1] = "TLS_FALLBACK_SCSV";
            strArr = strArr2;
        }
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        return new b(this).g(strArr).j((String[]) h.c(String.class, this.f46455c, enabledProtocols)).e();
    }

    public void c(SSLSocket sSLSocket, boolean z10) {
        a e10 = e(sSLSocket, z10);
        sSLSocket.setEnabledProtocols(e10.f46455c);
        String[] strArr = e10.f46454b;
        if (strArr != null) {
            sSLSocket.setEnabledCipherSuites(strArr);
        }
    }

    public List<CipherSuite> d() {
        String[] strArr = this.f46454b;
        if (strArr == null) {
            return null;
        }
        CipherSuite[] cipherSuiteArr = new CipherSuite[strArr.length];
        int i10 = 0;
        while (true) {
            String[] strArr2 = this.f46454b;
            if (i10 < strArr2.length) {
                cipherSuiteArr[i10] = CipherSuite.forJavaName(strArr2[i10]);
                i10++;
            } else {
                return h.a(cipherSuiteArr);
            }
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        a aVar = (a) obj;
        boolean z10 = this.f46453a;
        if (z10 != aVar.f46453a) {
            return false;
        }
        if (z10 && (!Arrays.equals(this.f46454b, aVar.f46454b) || !Arrays.equals(this.f46455c, aVar.f46455c) || this.f46456d != aVar.f46456d)) {
            return false;
        }
        return true;
    }

    public boolean f() {
        return this.f46456d;
    }

    public List<TlsVersion> g() {
        TlsVersion[] tlsVersionArr = new TlsVersion[this.f46455c.length];
        int i10 = 0;
        while (true) {
            String[] strArr = this.f46455c;
            if (i10 < strArr.length) {
                tlsVersionArr[i10] = TlsVersion.forJavaName(strArr[i10]);
                i10++;
            } else {
                return h.a(tlsVersionArr);
            }
        }
    }

    public int hashCode() {
        if (this.f46453a) {
            return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Arrays.hashCode(this.f46454b)) * 31) + Arrays.hashCode(this.f46455c)) * 31) + (!this.f46456d ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        String obj;
        if (this.f46453a) {
            List<CipherSuite> d10 = d();
            if (d10 == null) {
                obj = "[use default]";
            } else {
                obj = d10.toString();
            }
            return "ConnectionSpec(cipherSuites=" + obj + ", tlsVersions=" + g() + ", supportsTlsExtensions=" + this.f46456d + ")";
        }
        return "ConnectionSpec()";
    }

    /* compiled from: ConnectionSpec.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f46457a;

        /* renamed from: b  reason: collision with root package name */
        private String[] f46458b;

        /* renamed from: c  reason: collision with root package name */
        private String[] f46459c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f46460d;

        public b(boolean z10) {
            this.f46457a = z10;
        }

        public a e() {
            return new a(this);
        }

        public b f(CipherSuite... cipherSuiteArr) {
            if (this.f46457a) {
                String[] strArr = new String[cipherSuiteArr.length];
                for (int i10 = 0; i10 < cipherSuiteArr.length; i10++) {
                    strArr[i10] = cipherSuiteArr[i10].javaName;
                }
                this.f46458b = strArr;
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public b g(String... strArr) {
            if (this.f46457a) {
                if (strArr == null) {
                    this.f46458b = null;
                } else {
                    this.f46458b = (String[]) strArr.clone();
                }
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public b h(boolean z10) {
            if (this.f46457a) {
                this.f46460d = z10;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public b i(TlsVersion... tlsVersionArr) {
            if (this.f46457a) {
                if (tlsVersionArr.length != 0) {
                    String[] strArr = new String[tlsVersionArr.length];
                    for (int i10 = 0; i10 < tlsVersionArr.length; i10++) {
                        strArr[i10] = tlsVersionArr[i10].javaName;
                    }
                    this.f46459c = strArr;
                    return this;
                }
                throw new IllegalArgumentException("At least one TlsVersion is required");
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public b j(String... strArr) {
            if (this.f46457a) {
                if (strArr == null) {
                    this.f46459c = null;
                } else {
                    this.f46459c = (String[]) strArr.clone();
                }
                return this;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public b(a aVar) {
            this.f46457a = aVar.f46453a;
            this.f46458b = aVar.f46454b;
            this.f46459c = aVar.f46455c;
            this.f46460d = aVar.f46456d;
        }
    }

    private a(b bVar) {
        this.f46453a = bVar.f46457a;
        this.f46454b = bVar.f46458b;
        this.f46455c = bVar.f46459c;
        this.f46456d = bVar.f46460d;
    }
}
