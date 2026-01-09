package io.grpc.okhttp;

import com.google.common.base.o;
import com.ironsource.b9;
import io.grpc.okhttp.internal.Protocol;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
/* compiled from: OkHttpTlsUpgrader.java */
/* loaded from: classes5.dex */
final class j {

    /* renamed from: a  reason: collision with root package name */
    static final List<Protocol> f46480a = Collections.unmodifiableList(Arrays.asList(Protocol.HTTP_2));

    static String a(String str) {
        if (str.startsWith(b9.i.f23666d) && str.endsWith(b9.i.f23668e)) {
            return str.substring(1, str.length() - 1);
        }
        return str;
    }

    public static SSLSocket b(SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, Socket socket, String str, int i10, io.grpc.okhttp.internal.a aVar) {
        List<Protocol> list;
        o.o(sSLSocketFactory, "sslSocketFactory");
        o.o(socket, "socket");
        o.o(aVar, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i10, true);
        aVar.c(sSLSocket, false);
        g e10 = g.e();
        if (aVar.f()) {
            list = f46480a;
        } else {
            list = null;
        }
        String h10 = e10.h(sSLSocket, str, list);
        List<Protocol> list2 = f46480a;
        boolean contains = list2.contains(Protocol.get(h10));
        o.w(contains, "Only " + list2 + " are supported, but negotiated protocol is %s", h10);
        if (hostnameVerifier == null) {
            hostnameVerifier = io.grpc.okhttp.internal.e.f46470a;
        }
        if (hostnameVerifier.verify(a(str), sSLSocket.getSession())) {
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: " + str);
    }
}
