package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import kotlin.text.x;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.h;
import yj.n;
import yj.z;
/* compiled from: CertificatePinner.kt */
/* loaded from: classes5.dex */
public final class CertificatePinner {
    public static final Companion Companion = new Companion(null);
    public static final CertificatePinner DEFAULT = new Builder().build();
    private final CertificateChainCleaner certificateChainCleaner;
    private final Set<Pin> pins;

    /* compiled from: CertificatePinner.kt */
    /* loaded from: classes5.dex */
    public static final class Builder {
        private final List<Pin> pins = new ArrayList();

        public final Builder add(String pattern, String... pins) {
            r.g(pattern, "pattern");
            r.g(pins, "pins");
            for (String str : pins) {
                this.pins.add(new Pin(pattern, str));
            }
            return this;
        }

        public final CertificatePinner build() {
            Set m02;
            m02 = z.m0(this.pins);
            return new CertificatePinner(m02, null, 2, null);
        }

        public final List<Pin> getPins() {
            return this.pins;
        }
    }

    /* compiled from: CertificatePinner.kt */
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }

        public final String pin(Certificate certificate) {
            r.g(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return "sha256/" + sha256Hash((X509Certificate) certificate).a();
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }

        public final h sha1Hash(X509Certificate x509Certificate) {
            r.g(x509Certificate, "<this>");
            h.a aVar = h.f49610d;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            r.f(encoded, "publicKey.encoded");
            return h.a.g(aVar, encoded, 0, 0, 3, null).s();
        }

        public final h sha256Hash(X509Certificate x509Certificate) {
            r.g(x509Certificate, "<this>");
            h.a aVar = h.f49610d;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            r.f(encoded, "publicKey.encoded");
            return h.a.g(aVar, encoded, 0, 0, 3, null).t();
        }
    }

    /* compiled from: CertificatePinner.kt */
    /* loaded from: classes5.dex */
    public static final class Pin {
        private final h hash;
        private final String hashAlgorithm;
        private final String pattern;

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0024, code lost:
            if (r0 != (-1)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
            if (r0 != (-1)) goto L36;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Pin(java.lang.String r12, java.lang.String r13) {
            /*
                Method dump skipped, instructions count: 266
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.CertificatePinner.Pin.<init>(java.lang.String, java.lang.String):void");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pin)) {
                return false;
            }
            Pin pin = (Pin) obj;
            if (r.b(this.pattern, pin.pattern) && r.b(this.hashAlgorithm, pin.hashAlgorithm) && r.b(this.hash, pin.hash)) {
                return true;
            }
            return false;
        }

        public final h getHash() {
            return this.hash;
        }

        public final String getHashAlgorithm() {
            return this.hashAlgorithm;
        }

        public final String getPattern() {
            return this.pattern;
        }

        public int hashCode() {
            return (((this.pattern.hashCode() * 31) + this.hashAlgorithm.hashCode()) * 31) + this.hash.hashCode();
        }

        public final boolean matchesCertificate(X509Certificate certificate) {
            r.g(certificate, "certificate");
            String str = this.hashAlgorithm;
            if (r.b(str, "sha256")) {
                return r.b(this.hash, CertificatePinner.Companion.sha256Hash(certificate));
            }
            if (r.b(str, "sha1")) {
                return r.b(this.hash, CertificatePinner.Companion.sha1Hash(certificate));
            }
            return false;
        }

        public final boolean matchesHostname(String hostname) {
            boolean K;
            boolean K2;
            boolean B;
            int f02;
            boolean B2;
            r.g(hostname, "hostname");
            K = u.K(this.pattern, "**.", false, 2, null);
            if (!K) {
                K2 = u.K(this.pattern, "*.", false, 2, null);
                if (K2) {
                    int length = this.pattern.length() - 1;
                    int length2 = hostname.length() - length;
                    B = u.B(hostname, hostname.length() - length, this.pattern, 1, length, false, 16, null);
                    if (B) {
                        f02 = x.f0(hostname, '.', length2 - 1, false, 4, null);
                        if (f02 != -1) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    return r.b(hostname, this.pattern);
                }
            } else {
                int length3 = this.pattern.length() - 3;
                int length4 = hostname.length() - length3;
                B2 = u.B(hostname, hostname.length() - length3, this.pattern, 3, length3, false, 16, null);
                if (!B2) {
                    return false;
                }
                if (length4 != 0 && hostname.charAt(length4 - 1) != '.') {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return this.hashAlgorithm + '/' + this.hash.a();
        }
    }

    public CertificatePinner(Set<Pin> pins, CertificateChainCleaner certificateChainCleaner) {
        r.g(pins, "pins");
        this.pins = pins;
        this.certificateChainCleaner = certificateChainCleaner;
    }

    public static final String pin(Certificate certificate) {
        return Companion.pin(certificate);
    }

    public static final h sha1Hash(X509Certificate x509Certificate) {
        return Companion.sha1Hash(x509Certificate);
    }

    public static final h sha256Hash(X509Certificate x509Certificate) {
        return Companion.sha256Hash(x509Certificate);
    }

    public final void check(String hostname, List<? extends Certificate> peerCertificates) {
        r.g(hostname, "hostname");
        r.g(peerCertificates, "peerCertificates");
        check$okhttp(hostname, new CertificatePinner$check$1(this, peerCertificates, hostname));
    }

    public final void check$okhttp(String hostname, jk.a<? extends List<? extends X509Certificate>> cleanedPeerCertificatesFn) {
        r.g(hostname, "hostname");
        r.g(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        List<Pin> findMatchingPins = findMatchingPins(hostname);
        if (findMatchingPins.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> invoke = cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : invoke) {
            h hVar = null;
            h hVar2 = null;
            for (Pin pin : findMatchingPins) {
                String hashAlgorithm = pin.getHashAlgorithm();
                if (r.b(hashAlgorithm, "sha256")) {
                    if (hVar == null) {
                        hVar = Companion.sha256Hash(x509Certificate);
                    }
                    if (r.b(pin.getHash(), hVar)) {
                        return;
                    }
                } else if (r.b(hashAlgorithm, "sha1")) {
                    if (hVar2 == null) {
                        hVar2 = Companion.sha1Hash(x509Certificate);
                    }
                    if (r.b(pin.getHash(), hVar2)) {
                        return;
                    }
                } else {
                    throw new AssertionError("unsupported hashAlgorithm: " + pin.getHashAlgorithm());
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Certificate pinning failure!");
        sb2.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : invoke) {
            sb2.append("\n    ");
            sb2.append(Companion.pin(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(hostname);
        sb2.append(":");
        for (Pin pin2 : findMatchingPins) {
            sb2.append("\n    ");
            sb2.append(pin2);
        }
        String sb3 = sb2.toString();
        r.f(sb3, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(sb3);
    }

    public boolean equals(Object obj) {
        if (obj instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) obj;
            if (r.b(certificatePinner.pins, this.pins) && r.b(certificatePinner.certificateChainCleaner, this.certificateChainCleaner)) {
                return true;
            }
        }
        return false;
    }

    public final List<Pin> findMatchingPins(String hostname) {
        List<Pin> j10;
        r.g(hostname, "hostname");
        Set<Pin> set = this.pins;
        j10 = yj.r.j();
        for (Object obj : set) {
            if (((Pin) obj).matchesHostname(hostname)) {
                if (j10.isEmpty()) {
                    j10 = new ArrayList<>();
                }
                r.e(j10, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal.Util.filterList>");
                k0.b(j10).add(obj);
            }
        }
        return j10;
    }

    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }

    public final Set<Pin> getPins() {
        return this.pins;
    }

    public int hashCode() {
        int i10;
        int hashCode = (1517 + this.pins.hashCode()) * 41;
        CertificateChainCleaner certificateChainCleaner = this.certificateChainCleaner;
        if (certificateChainCleaner != null) {
            i10 = certificateChainCleaner.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    public final CertificatePinner withCertificateChainCleaner$okhttp(CertificateChainCleaner certificateChainCleaner) {
        r.g(certificateChainCleaner, "certificateChainCleaner");
        if (r.b(this.certificateChainCleaner, certificateChainCleaner)) {
            return this;
        }
        return new CertificatePinner(this.pins, certificateChainCleaner);
    }

    public final void check(String hostname, Certificate... peerCertificates) {
        List<? extends Certificate> L;
        r.g(hostname, "hostname");
        r.g(peerCertificates, "peerCertificates");
        L = n.L(peerCertificates);
        check(hostname, L);
    }

    public /* synthetic */ CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner, int i10, j jVar) {
        this(set, (i10 & 2) != 0 ? null : certificateChainCleaner);
    }
}
