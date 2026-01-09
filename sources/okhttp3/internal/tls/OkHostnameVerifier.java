package okhttp3.internal.tls;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import kotlin.text.x;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okio.f0;
import yj.z;
/* compiled from: OkHostnameVerifier.kt */
/* loaded from: classes5.dex */
public final class OkHostnameVerifier implements HostnameVerifier {
    private static final int ALT_DNS_NAME = 2;
    private static final int ALT_IPA_NAME = 7;
    public static final OkHostnameVerifier INSTANCE = new OkHostnameVerifier();

    private OkHostnameVerifier() {
    }

    private final String asciiToLowercase(String str) {
        if (isAscii(str)) {
            Locale US = Locale.US;
            r.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            return lowerCase;
        }
        return str;
    }

    private final List<String> getSubjectAltNames(X509Certificate x509Certificate, int i10) {
        List<String> j10;
        Object obj;
        List<String> j11;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                j11 = yj.r.j();
                return j11;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && r.b(list.get(0), Integer.valueOf(i10)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            j10 = yj.r.j();
            return j10;
        }
    }

    private final boolean isAscii(String str) {
        if (str.length() != ((int) f0.b(str, 0, 0, 3, null))) {
            return false;
        }
        return true;
    }

    private final boolean verifyHostname(String str, X509Certificate x509Certificate) {
        String asciiToLowercase = asciiToLowercase(str);
        List<String> subjectAltNames = getSubjectAltNames(x509Certificate, 2);
        if ((subjectAltNames instanceof Collection) && subjectAltNames.isEmpty()) {
            return false;
        }
        for (String str2 : subjectAltNames) {
            if (INSTANCE.verifyHostname(asciiToLowercase, str2)) {
                return true;
            }
        }
        return false;
    }

    private final boolean verifyIpAddress(String str, X509Certificate x509Certificate) {
        String canonicalHost = HostnamesKt.toCanonicalHost(str);
        List<String> subjectAltNames = getSubjectAltNames(x509Certificate, 7);
        if ((subjectAltNames instanceof Collection) && subjectAltNames.isEmpty()) {
            return false;
        }
        for (String str2 : subjectAltNames) {
            if (r.b(canonicalHost, HostnamesKt.toCanonicalHost(str2))) {
                return true;
            }
        }
        return false;
    }

    public final List<String> allSubjectAltNames(X509Certificate certificate) {
        List<String> W;
        r.g(certificate, "certificate");
        W = z.W(getSubjectAltNames(certificate, 7), getSubjectAltNames(certificate, 2));
        return W;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String host, SSLSession session) {
        Certificate certificate;
        r.g(host, "host");
        r.g(session, "session");
        if (isAscii(host)) {
            try {
                certificate = session.getPeerCertificates()[0];
                r.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            } catch (SSLException unused) {
                return false;
            }
        }
        return verify(host, (X509Certificate) certificate);
    }

    public final boolean verify(String host, X509Certificate certificate) {
        r.g(host, "host");
        r.g(certificate, "certificate");
        return Util.canParseAsIpAddress(host) ? verifyIpAddress(host, certificate) : verifyHostname(host, certificate);
    }

    private final boolean verifyHostname(String str, String str2) {
        boolean K;
        boolean w10;
        boolean K2;
        boolean w11;
        boolean w12;
        boolean w13;
        String str3;
        boolean Q;
        boolean K3;
        int Z;
        boolean w14;
        int f02;
        String str4 = str;
        if (!(str4 == null || str.length() == 0)) {
            K = u.K(str4, ".", false, 2, null);
            if (!K) {
                w10 = u.w(str4, "..", false, 2, null);
                if (!w10) {
                    if (!(str2 == null || str2.length() == 0)) {
                        K2 = u.K(str2, ".", false, 2, null);
                        if (!K2) {
                            w11 = u.w(str2, "..", false, 2, null);
                            if (!w11) {
                                w12 = u.w(str4, ".", false, 2, null);
                                if (!w12) {
                                    str4 = str4 + '.';
                                }
                                String str5 = str4;
                                w13 = u.w(str2, ".", false, 2, null);
                                if (w13) {
                                    str3 = str2;
                                } else {
                                    str3 = str2 + '.';
                                }
                                String asciiToLowercase = asciiToLowercase(str3);
                                Q = x.Q(asciiToLowercase, "*", false, 2, null);
                                if (Q) {
                                    K3 = u.K(asciiToLowercase, "*.", false, 2, null);
                                    if (K3) {
                                        Z = x.Z(asciiToLowercase, '*', 1, false, 4, null);
                                        if (Z == -1 && str5.length() >= asciiToLowercase.length() && !r.b("*.", asciiToLowercase)) {
                                            String substring = asciiToLowercase.substring(1);
                                            r.f(substring, "this as java.lang.String).substring(startIndex)");
                                            w14 = u.w(str5, substring, false, 2, null);
                                            if (w14) {
                                                int length = str5.length() - substring.length();
                                                if (length > 0) {
                                                    f02 = x.f0(str5, '.', length - 1, false, 4, null);
                                                    if (f02 != -1) {
                                                        return false;
                                                    }
                                                }
                                                return true;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return r.b(str5, asciiToLowercase);
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return false;
    }
}
