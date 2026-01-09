package com.microsoft.identity.common.java.net;

import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HandshakeCompletedEvent;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class SSLSocketFactoryWrapper extends SSLSocketFactory {
    private static final String TAG = "SSLSocketFactoryWrapper";
    private static final String TLS_AES_128_GCM_SHA256 = "TLS_AES_128_GCM_SHA256";
    private static final String TLS_AES_256_GCM_SHA384 = "TLS_AES_256_GCM_SHA384";
    private static final String TLS_CHACHA20_POLY1305_SHA256 = "TLS_CHACHA20_POLY1305_SHA256";
    private final SSLSocketFactory mBaseSocketFactory;
    private final List<String> mEnabledSSLProtocol;
    public static final List<String> SUPPORTED_SSL_PROTOCOLS = Collections.unmodifiableList(Arrays.asList("SSLv2Hello", "SSLv3", "TLSv1", "TLSv1.1", "TLSv1.2", "TLSv1.3"));
    private static String sLastHandshakeTLSversion = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.net.SSLSocketFactoryWrapper$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements HandshakeCompletedListener {
        AnonymousClass1() {
        }

        @Override // javax.net.ssl.HandshakeCompletedListener
        public void handshakeCompleted(HandshakeCompletedEvent handshakeCompletedEvent) {
            SSLSocketFactoryWrapper.setLastHandshakeTLSversion(handshakeCompletedEvent.getSession().getProtocol());
        }
    }

    public SSLSocketFactoryWrapper(@NonNull SSLSocketFactory sSLSocketFactory, List<String> list) {
        if (sSLSocketFactory != null) {
            this.mBaseSocketFactory = sSLSocketFactory;
            this.mEnabledSSLProtocol = list == null ? SUPPORTED_SSL_PROTOCOLS : list;
            return;
        }
        throw new NullPointerException("baseSocketFactory is marked non-null but is null");
    }

    private String[] getEnabledCipherSuites(@NonNull SSLSocket sSLSocket) {
        if (sSLSocket != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, sSLSocket.getEnabledCipherSuites());
            List asList = Arrays.asList(sSLSocket.getSupportedCipherSuites());
            if (asList.contains(TLS_AES_128_GCM_SHA256)) {
                arrayList.add(TLS_AES_128_GCM_SHA256);
            }
            if (asList.contains(TLS_AES_256_GCM_SHA384)) {
                arrayList.add(TLS_AES_256_GCM_SHA384);
            }
            if (asList.contains(TLS_CHACHA20_POLY1305_SHA256)) {
                arrayList.add(TLS_CHACHA20_POLY1305_SHA256);
            }
            String[] strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
            return strArr;
        }
        throw new NullPointerException("sslSocket is marked non-null but is null");
    }

    private String[] getEnabledProtocols(@NonNull SSLSocket sSLSocket) {
        if (sSLSocket != null) {
            ArrayList arrayList = new ArrayList();
            List asList = Arrays.asList(sSLSocket.getSupportedProtocols());
            for (String str : this.mEnabledSSLProtocol) {
                if (asList.contains(str)) {
                    arrayList.add(str);
                }
            }
            String[] strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
            return strArr;
        }
        throw new NullPointerException("sslSocket is marked non-null but is null");
    }

    static synchronized String getLastHandshakeTLSversion() {
        String str;
        synchronized (SSLSocketFactoryWrapper.class) {
            str = sLastHandshakeTLSversion;
        }
        return str;
    }

    private Socket modifyEnabledSockets(Socket socket) {
        if (socket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socket;
            sSLSocket.setEnabledProtocols(getEnabledProtocols(sSLSocket));
            sSLSocket.setEnabledCipherSuites(getEnabledCipherSuites(sSLSocket));
            sSLSocket.addHandshakeCompletedListener(new AnonymousClass1());
        }
        return socket;
    }

    static void setLastHandshakeTLSversion(String str) {
        sLastHandshakeTLSversion = str;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i10, boolean z10) {
        return modifyEnabledSockets(this.mBaseSocketFactory.createSocket(socket, str, i10, z10));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.mBaseSocketFactory.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.mBaseSocketFactory.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i10) {
        return modifyEnabledSockets(this.mBaseSocketFactory.createSocket(str, i10));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) {
        return modifyEnabledSockets(this.mBaseSocketFactory.createSocket(str, i10, inetAddress, i11));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i10) {
        return modifyEnabledSockets(this.mBaseSocketFactory.createSocket(inetAddress, i10));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) {
        return modifyEnabledSockets(this.mBaseSocketFactory.createSocket(inetAddress, i10, inetAddress2, i11));
    }
}
