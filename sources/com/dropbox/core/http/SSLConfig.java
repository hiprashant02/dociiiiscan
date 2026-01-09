package com.dropbox.core.http;

import com.dropbox.core.util.IOUtil;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import r8.c;
import r8.d;
/* loaded from: classes2.dex */
public class SSLConfig {

    /* renamed from: f  reason: collision with root package name */
    private static a f15528f;

    /* renamed from: a  reason: collision with root package name */
    private static final X509TrustManager f15523a = e();

    /* renamed from: b  reason: collision with root package name */
    private static final SSLSocketFactory f15524b = d();

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f15525c = {"TLSv1.2"};

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f15526d = {"TLSv1.1"};

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f15527e = {"TLSv1"};

    /* renamed from: g  reason: collision with root package name */
    private static final HashSet<String> f15529g = new HashSet<>(Arrays.asList("SSL_ECDHE_RSA_WITH_AES_256_GCM_SHA384", "SSL_ECDHE_RSA_WITH_AES_256_CBC_SHA384", "SSL_ECDHE_RSA_WITH_AES_256_CBC_SHA", "SSL_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "SSL_ECDHE_RSA_WITH_AES_128_CBC_SHA256", "SSL_ECDHE_RSA_WITH_AES_128_CBC_SHA", "SSL_ECDHE_RSA_WITH_RC4_128_SHA", "SSL_DHE_RSA_WITH_AES_256_GCM_SHA384", "SSL_DHE_RSA_WITH_AES_256_CBC_SHA256", "SSL_DHE_RSA_WITH_AES_256_CBC_SHA", "SSL_DHE_RSA_WITH_AES_128_GCM_SHA256", "SSL_DHE_RSA_WITH_AES_128_CBC_SHA256", "SSL_DHE_RSA_WITH_AES_128_CBC_SHA", "SSL_RSA_WITH_AES_256_GCM_SHA384", "SSL_RSA_WITH_AES_256_CBC_SHA256", "SSL_RSA_WITH_AES_256_CBC_SHA", "SSL_RSA_WITH_AES_128_GCM_SHA256", "SSL_RSA_WITH_AES_128_CBC_SHA256", "SSL_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_RC4_128_SHA", "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", "TLS_RSA_WITH_AES_256_GCM_SHA384", "TLS_RSA_WITH_AES_256_CBC_SHA256", "TLS_RSA_WITH_AES_256_CBC_SHA", "TLS_RSA_WITH_AES_128_GCM_SHA256", "TLS_RSA_WITH_AES_128_CBC_SHA256", "TLS_RSA_WITH_AES_128_CBC_SHA", "ECDHE-RSA-AES256-GCM-SHA384", "ECDHE-RSA-AES256-SHA384", "ECDHE-RSA-AES256-SHA", "ECDHE-RSA-AES128-GCM-SHA256", "ECDHE-RSA-AES128-SHA256", "ECDHE-RSA-AES128-SHA", "ECDHE-RSA-RC4-SHA", "DHE-RSA-AES256-GCM-SHA384", "DHE-RSA-AES256-SHA256", "DHE-RSA-AES256-SHA", "DHE-RSA-AES128-GCM-SHA256", "DHE-RSA-AES128-SHA256", "DHE-RSA-AES128-SHA", "AES256-GCM-SHA384", "AES256-SHA256", "AES256-SHA", "AES128-GCM-SHA256", "AES128-SHA256", "AES128-SHA"));

    /* loaded from: classes2.dex */
    public static final class LoadException extends Exception {
        public LoadException(String str, Throwable th2) {
            super(str, th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String[] f15530a;

        /* renamed from: b  reason: collision with root package name */
        private final String[] f15531b;

        public a(String[] strArr, String[] strArr2) {
            this.f15530a = strArr;
            this.f15531b = strArr2;
        }
    }

    public static void b(HttpsURLConnection httpsURLConnection) {
        httpsURLConnection.setSSLSocketFactory(f15524b);
    }

    private static SSLContext c(TrustManager[] trustManagerArr) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            try {
                sSLContext.init(null, trustManagerArr, null);
                return sSLContext;
            } catch (KeyManagementException e10) {
                throw c.a("Couldn't initialize SSLContext", e10);
            }
        } catch (NoSuchAlgorithmException e11) {
            throw c.a("Couldn't create SSLContext", e11);
        }
    }

    private static SSLSocketFactory d() {
        return new b(c(new TrustManager[]{f15523a}).getSocketFactory());
    }

    private static X509TrustManager e() {
        return f(k("/com/dropbox/core/trusted-certs.raw"));
    }

    private static X509TrustManager f(KeyStore keyStore) {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            try {
                trustManagerFactory.init(keyStore);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        return (X509TrustManager) trustManager;
                    }
                    throw new AssertionError("TrustManager not of type X509: " + trustManagers[0].getClass());
                }
                throw new AssertionError("More than 1 TrustManager created.");
            } catch (KeyStoreException e10) {
                throw c.a("Unable to initialize TrustManagerFactory with key store", e10);
            }
        } catch (NoSuchAlgorithmException e11) {
            throw c.a("Unable to create TrustManagerFactory", e11);
        }
    }

    private static List<X509Certificate> g(CertificateFactory certificateFactory, InputStream inputStream) {
        ArrayList arrayList = new ArrayList();
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        byte[] bArr = new byte[10240];
        while (true) {
            int readUnsignedShort = dataInputStream.readUnsignedShort();
            if (readUnsignedShort == 0) {
                if (dataInputStream.read() < 0) {
                    return arrayList;
                }
                throw new LoadException("Found data after after zero-length header.", null);
            } else if (readUnsignedShort <= 10240) {
                dataInputStream.readFully(bArr, 0, readUnsignedShort);
                arrayList.add((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArr, 0, readUnsignedShort)));
            } else {
                throw new LoadException("Invalid length for certificate entry: " + readUnsignedShort, null);
            }
        }
    }

    private static String[] h(String[] strArr) {
        a aVar = f15528f;
        if (aVar != null && Arrays.equals(aVar.f15530a, strArr)) {
            return aVar.f15531b;
        }
        ArrayList arrayList = new ArrayList(f15529g.size());
        for (String str : strArr) {
            if (f15529g.contains(str)) {
                arrayList.add(str);
            }
        }
        String[] strArr2 = (String[]) arrayList.toArray(new String[arrayList.size()]);
        f15528f = new a(strArr, strArr2);
        return strArr2;
    }

    private static String[] i(String[] strArr) {
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (String str : strArr) {
            if (str.equals("TLSv1.2")) {
                z10 = true;
            } else if (str.equals("TLSv1.1")) {
                z11 = true;
            } else if (str.equals("TLSv1")) {
                z12 = true;
            }
        }
        if (z10) {
            return f15525c;
        }
        if (z11) {
            return f15526d;
        }
        if (z12) {
            return f15527e;
        }
        throw new SSLException("Socket's available protocols doesn't overlap with our allowed protocols: " + d.i(strArr) + ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(SSLSocket sSLSocket) {
        sSLSocket.setEnabledProtocols(i(sSLSocket.getEnabledProtocols()));
        sSLSocket.setEnabledCipherSuites(h(sSLSocket.getEnabledCipherSuites()));
    }

    private static KeyStore k(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, new char[0]);
            InputStream resourceAsStream = SSLConfig.class.getResourceAsStream(str);
            try {
                if (resourceAsStream != null) {
                    try {
                        try {
                            l(keyStore, resourceAsStream);
                            return keyStore;
                        } catch (KeyStoreException e10) {
                            throw c.a("Error loading from \"" + str + "\"", e10);
                        }
                    } catch (LoadException e11) {
                        throw c.a("Error loading from \"" + str + "\"", e11);
                    } catch (IOException e12) {
                        throw c.a("Error loading from \"" + str + "\"", e12);
                    }
                }
                throw new AssertionError("Couldn't find resource \"" + str + "\"");
            } finally {
                IOUtil.a(resourceAsStream);
            }
        } catch (IOException e13) {
            throw c.a("Couldn't initialize KeyStore", e13);
        } catch (KeyStoreException e14) {
            throw c.a("Couldn't initialize KeyStore", e14);
        } catch (NoSuchAlgorithmException e15) {
            throw c.a("Couldn't initialize KeyStore", e15);
        } catch (CertificateException e16) {
            throw c.a("Couldn't initialize KeyStore", e16);
        }
    }

    private static void l(KeyStore keyStore, InputStream inputStream) {
        try {
            try {
                for (X509Certificate x509Certificate : g(CertificateFactory.getInstance("X.509"), inputStream)) {
                    try {
                        keyStore.setCertificateEntry(x509Certificate.getSubjectX500Principal().getName(), x509Certificate);
                    } catch (KeyStoreException e10) {
                        throw new LoadException("Error loading certificate: " + e10.getMessage(), e10);
                    }
                }
            } catch (CertificateException e11) {
                throw new LoadException("Error loading certificate: " + e11.getMessage(), e11);
            }
        } catch (CertificateException e12) {
            throw c.a("Couldn't initialize X.509 CertificateFactory", e12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class b extends SSLSocketFactory {

        /* renamed from: a  reason: collision with root package name */
        private final SSLSocketFactory f15532a;

        public b(SSLSocketFactory sSLSocketFactory) {
            this.f15532a = sSLSocketFactory;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i10) {
            Socket createSocket = this.f15532a.createSocket(str, i10);
            SSLConfig.j((SSLSocket) createSocket);
            return createSocket;
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getDefaultCipherSuites() {
            return this.f15532a.getDefaultCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getSupportedCipherSuites() {
            return this.f15532a.getSupportedCipherSuites();
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i10) {
            Socket createSocket = this.f15532a.createSocket(inetAddress, i10);
            SSLConfig.j((SSLSocket) createSocket);
            return createSocket;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) {
            Socket createSocket = this.f15532a.createSocket(str, i10, inetAddress, i11);
            SSLConfig.j((SSLSocket) createSocket);
            return createSocket;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) {
            Socket createSocket = this.f15532a.createSocket(inetAddress, i10, inetAddress2, i11);
            SSLConfig.j((SSLSocket) createSocket);
            return createSocket;
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket, String str, int i10, boolean z10) {
            Socket createSocket = this.f15532a.createSocket(socket, str, i10, z10);
            SSLConfig.j((SSLSocket) createSocket);
            return createSocket;
        }
    }
}
