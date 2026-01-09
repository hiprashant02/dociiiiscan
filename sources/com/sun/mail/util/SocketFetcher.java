package com.sun.mail.util;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Properties;
import java.util.StringTokenizer;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
/* loaded from: classes3.dex */
public class SocketFetcher {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sun.mail.util.SocketFetcher$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements PrivilegedAction {
        AnonymousClass1() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Thread.currentThread().getContextClassLoader();
            } catch (SecurityException unused) {
                return null;
            }
        }
    }

    private SocketFetcher() {
    }

    private static void configureSSLSocket(Socket socket, Properties properties, String str) {
        if (!(socket instanceof SSLSocket)) {
            return;
        }
        SSLSocket sSLSocket = (SSLSocket) socket;
        String property = properties.getProperty(String.valueOf(str) + ".ssl.protocols", null);
        if (property != null) {
            sSLSocket.setEnabledProtocols(stringArray(property));
        } else {
            sSLSocket.setEnabledProtocols(new String[]{"TLSv1"});
        }
        String property2 = properties.getProperty(String.valueOf(str) + ".ssl.ciphersuites", null);
        if (property2 != null) {
            sSLSocket.setEnabledCipherSuites(stringArray(property2));
        }
    }

    private static Socket createSocket(InetAddress inetAddress, int i10, String str, int i11, int i12, SocketFactory socketFactory, boolean z10) {
        Socket socket;
        if (socketFactory != null) {
            socket = socketFactory.createSocket();
        } else if (z10) {
            socket = SSLSocketFactory.getDefault().createSocket();
        } else {
            socket = new Socket();
        }
        if (inetAddress != null) {
            socket.bind(new InetSocketAddress(inetAddress, i10));
        }
        if (i12 >= 0) {
            socket.connect(new InetSocketAddress(str, i11), i12);
        } else {
            socket.connect(new InetSocketAddress(str, i11));
        }
        return socket;
    }

    private static ClassLoader getContextClassLoader() {
        return (ClassLoader) AccessController.doPrivileged(new AnonymousClass1());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:22|(12:59|60|(1:26)(1:58)|27|28|29|30|(1:32)|(2:39|40)|(1:35)|36|37)|24|(0)(0)|27|28|29|30|(0)|(0)|(0)|36|37) */
    /* JADX WARN: Can't wrap try/catch for region: R(25:(1:2)(1:85)|(1:4)(1:84)|5|(22:79|80|81|8|(1:10)(1:78)|11|(16:73|74|75|14|(1:72)|18|19|20|(13:22|(12:59|60|(1:26)(1:58)|27|28|29|30|(1:32)|(2:39|40)|(1:35)|36|37)|24|(0)(0)|27|28|29|30|(0)|(0)|(0)|36|37)|66|67|(0)|(0)|(0)|36|37)|13|14|(1:16)|72|18|19|20|(0)|66|67|(0)|(0)|(0)|36|37)|7|8|(0)(0)|11|(0)|13|14|(0)|72|18|19|20|(0)|66|67|(0)|(0)|(0)|36|37|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e9, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ea, code lost:
        r5 = r0;
        r0 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f1, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f2, code lost:
        r3 = r11;
        r5 = r0;
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f9, code lost:
        if ((r5 instanceof java.lang.reflect.InvocationTargetException) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fb, code lost:
        r1 = ((java.lang.reflect.InvocationTargetException) r5).getTargetException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0104, code lost:
        if ((r1 instanceof java.lang.Exception) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0106, code lost:
        r5 = (java.lang.Exception) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010b, code lost:
        if ((r5 instanceof java.io.IOException) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010f, code lost:
        throw ((java.io.IOException) r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0110, code lost:
        r1 = new java.io.IOException("Couldn't connect using \"" + r3 + "\" socket factory to host, port: " + r18 + ", " + r0 + "; Exception: " + r5);
        r1.initCause(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
        throw r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1 A[Catch: Exception -> 0x00f1, SocketTimeoutException -> 0x0161, TRY_LEAVE, TryCatch #4 {SocketTimeoutException -> 0x0161, blocks: (B:29:0x00ab, B:31:0x00b1, B:33:0x00c5, B:42:0x00e1), top: B:82:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.net.Socket getSocket(java.lang.String r18, int r19, java.util.Properties r20, java.lang.String r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sun.mail.util.SocketFetcher.getSocket(java.lang.String, int, java.util.Properties, java.lang.String, boolean):java.net.Socket");
    }

    private static SocketFactory getSocketFactory(String str) {
        Class<?> cls = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        ClassLoader contextClassLoader = getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                cls = contextClassLoader.loadClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        if (cls == null) {
            cls = Class.forName(str);
        }
        return (SocketFactory) cls.getMethod("getDefault", new Class[0]).invoke(new Object(), new Object[0]);
    }

    public static Socket startTLS(Socket socket) {
        return startTLS(socket, new Properties(), "socket");
    }

    private static String[] stringArray(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str);
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static Socket startTLS(Socket socket, Properties properties, String str) {
        SSLSocketFactory sSLSocketFactory;
        String hostName = socket.getInetAddress().getHostName();
        int port = socket.getPort();
        try {
            SocketFactory socketFactory = getSocketFactory(properties.getProperty(String.valueOf(str) + ".socketFactory.class", null));
            if (socketFactory != null && (socketFactory instanceof SSLSocketFactory)) {
                sSLSocketFactory = (SSLSocketFactory) socketFactory;
            } else {
                sSLSocketFactory = (SSLSocketFactory) SSLSocketFactory.getDefault();
            }
            Socket createSocket = sSLSocketFactory.createSocket(socket, hostName, port, true);
            configureSSLSocket(createSocket, properties, str);
            return createSocket;
        } catch (Exception e10) {
            e = e10;
            if (e instanceof InvocationTargetException) {
                Throwable targetException = ((InvocationTargetException) e).getTargetException();
                if (targetException instanceof Exception) {
                    e = (Exception) targetException;
                }
            }
            if (e instanceof IOException) {
                throw ((IOException) e);
            }
            IOException iOException = new IOException("Exception in startTLS: host " + hostName + ", port " + port + "; Exception: " + e);
            iOException.initCause(e);
            throw iOException;
        }
    }

    public static Socket getSocket(String str, int i10, Properties properties, String str2) {
        return getSocket(str, i10, properties, str2, false);
    }
}
