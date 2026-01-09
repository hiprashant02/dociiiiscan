package javax.mail;

import com.ironsource.b9;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.sun.mail.util.LineInputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.Vector;
import javax.mail.Provider;
/* loaded from: classes5.dex */
public final class Session {
    private static Session defaultSession;
    private final Authenticator authenticator;
    private boolean debug;
    private PrintStream out;
    private final Properties props;
    private final Hashtable authTable = new Hashtable();
    private final Vector providers = new Vector();
    private final Hashtable providersByProtocol = new Hashtable();
    private final Hashtable providersByClassName = new Hashtable();
    private final Properties addressMap = new Properties();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: javax.mail.Session$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements StreamLoader {
        AnonymousClass1() {
        }

        @Override // javax.mail.StreamLoader
        public void load(InputStream inputStream) {
            Session.this.loadProvidersFromStream(inputStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: javax.mail.Session$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements StreamLoader {
        AnonymousClass2() {
        }

        @Override // javax.mail.StreamLoader
        public void load(InputStream inputStream) {
            Session.this.addressMap.load(inputStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: javax.mail.Session$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 implements PrivilegedAction {
        AnonymousClass3() {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: javax.mail.Session$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass4 implements PrivilegedExceptionAction {
        private final /* synthetic */ Class val$c;
        private final /* synthetic */ String val$name;

        AnonymousClass4(Class cls, String str) {
            this.val$c = cls;
            this.val$name = str;
        }

        @Override // java.security.PrivilegedExceptionAction
        public Object run() {
            return this.val$c.getResourceAsStream(this.val$name);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: javax.mail.Session$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass5 implements PrivilegedAction {
        private final /* synthetic */ ClassLoader val$cl;
        private final /* synthetic */ String val$name;

        AnonymousClass5(ClassLoader classLoader, String str) {
            this.val$cl = classLoader;
            this.val$name = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            URL[] urlArr = null;
            try {
                Vector vector = new Vector();
                Enumeration<URL> resources = this.val$cl.getResources(this.val$name);
                while (resources != null && resources.hasMoreElements()) {
                    URL nextElement = resources.nextElement();
                    if (nextElement != null) {
                        vector.addElement(nextElement);
                    }
                }
                if (vector.size() <= 0) {
                    return null;
                }
                urlArr = new URL[vector.size()];
                vector.copyInto(urlArr);
                return urlArr;
            } catch (IOException | SecurityException unused) {
                return urlArr;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: javax.mail.Session$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass6 implements PrivilegedAction {
        private final /* synthetic */ String val$name;

        AnonymousClass6(String str) {
            this.val$name = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            URL[] urlArr = null;
            try {
                Vector vector = new Vector();
                Enumeration<URL> systemResources = ClassLoader.getSystemResources(this.val$name);
                while (systemResources != null && systemResources.hasMoreElements()) {
                    URL nextElement = systemResources.nextElement();
                    if (nextElement != null) {
                        vector.addElement(nextElement);
                    }
                }
                if (vector.size() <= 0) {
                    return null;
                }
                urlArr = new URL[vector.size()];
                vector.copyInto(urlArr);
                return urlArr;
            } catch (IOException | SecurityException unused) {
                return urlArr;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: javax.mail.Session$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass7 implements PrivilegedExceptionAction {
        private final /* synthetic */ URL val$url;

        AnonymousClass7(URL url) {
            this.val$url = url;
        }

        @Override // java.security.PrivilegedExceptionAction
        public Object run() {
            return this.val$url.openStream();
        }
    }

    private Session(Properties properties, Authenticator authenticator) {
        Class<?> cls;
        this.debug = false;
        this.props = properties;
        this.authenticator = authenticator;
        if (Boolean.valueOf(properties.getProperty("mail.debug")).booleanValue()) {
            this.debug = true;
        }
        if (this.debug) {
            pr("DEBUG: JavaMail version 1.4.1");
        }
        if (authenticator != null) {
            cls = authenticator.getClass();
        } else {
            cls = Session.class;
        }
        loadProviders(cls);
        loadAddressMap(cls);
    }

    private static ClassLoader getContextClassLoader() {
        return (ClassLoader) AccessController.doPrivileged(new AnonymousClass3());
    }

    public static synchronized Session getDefaultInstance(Properties properties, Authenticator authenticator) {
        Session session;
        synchronized (Session.class) {
            Session session2 = defaultSession;
            if (session2 == null) {
                defaultSession = new Session(properties, authenticator);
            } else {
                Authenticator authenticator2 = session2.authenticator;
                if (authenticator2 != authenticator && (authenticator2 == null || authenticator == null || authenticator2.getClass().getClassLoader() != authenticator.getClass().getClassLoader())) {
                    throw new SecurityException("Access to default session denied");
                }
            }
            session = defaultSession;
        }
        return session;
    }

    public static Session getInstance(Properties properties, Authenticator authenticator) {
        return new Session(properties, authenticator);
    }

    private static InputStream getResourceAsStream(Class cls, String str) {
        try {
            return (InputStream) AccessController.doPrivileged(new AnonymousClass4(cls, str));
        } catch (PrivilegedActionException e10) {
            throw ((IOException) e10.getException());
        }
    }

    private static URL[] getResources(ClassLoader classLoader, String str) {
        return (URL[]) AccessController.doPrivileged(new AnonymousClass5(classLoader, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038 A[Catch: Exception -> 0x0041, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0041, blocks: (B:9:0x0026, B:11:0x002c, B:15:0x0038), top: B:40:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object getService(javax.mail.Provider r8, javax.mail.URLName r9) {
        /*
            r7 = this;
            if (r8 == 0) goto L8f
            if (r9 != 0) goto L13
            javax.mail.URLName r9 = new javax.mail.URLName
            java.lang.String r1 = r8.getProtocol()
            r2 = 0
            r3 = -1
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
        L13:
            javax.mail.Authenticator r0 = r7.authenticator
            java.lang.Class<javax.mail.Session> r1 = javax.mail.Session.class
            if (r0 == 0) goto L22
            java.lang.Class r0 = r0.getClass()
            java.lang.ClassLoader r0 = r0.getClassLoader()
            goto L26
        L22:
            java.lang.ClassLoader r0 = r1.getClassLoader()
        L26:
            java.lang.ClassLoader r2 = getContextClassLoader()     // Catch: java.lang.Exception -> L41
            if (r2 == 0) goto L35
            java.lang.String r3 = r8.getClassName()     // Catch: java.lang.ClassNotFoundException -> L35 java.lang.Exception -> L41
            java.lang.Class r2 = r2.loadClass(r3)     // Catch: java.lang.ClassNotFoundException -> L35 java.lang.Exception -> L41
            goto L36
        L35:
            r2 = 0
        L36:
            if (r2 != 0) goto L49
            java.lang.String r2 = r8.getClassName()     // Catch: java.lang.Exception -> L41
            java.lang.Class r2 = r0.loadClass(r2)     // Catch: java.lang.Exception -> L41
            goto L49
        L41:
            java.lang.String r0 = r8.getClassName()     // Catch: java.lang.Exception -> L79
            java.lang.Class r2 = java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> L79
        L49:
            r0 = 2
            java.lang.Class[] r3 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L63
            r4 = 0
            r3[r4] = r1     // Catch: java.lang.Exception -> L63
            java.lang.Class<javax.mail.URLName> r1 = javax.mail.URLName.class
            r5 = 1
            r3[r5] = r1     // Catch: java.lang.Exception -> L63
            java.lang.reflect.Constructor r1 = r2.getConstructor(r3)     // Catch: java.lang.Exception -> L63
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L63
            r0[r4] = r7     // Catch: java.lang.Exception -> L63
            r0[r5] = r9     // Catch: java.lang.Exception -> L63
            java.lang.Object r8 = r1.newInstance(r0)     // Catch: java.lang.Exception -> L63
            return r8
        L63:
            r9 = move-exception
            boolean r0 = r7.debug
            if (r0 == 0) goto L6f
            java.io.PrintStream r0 = r7.getDebugOut()
            r9.printStackTrace(r0)
        L6f:
            javax.mail.NoSuchProviderException r9 = new javax.mail.NoSuchProviderException
            java.lang.String r8 = r8.getProtocol()
            r9.<init>(r8)
            throw r9
        L79:
            r9 = move-exception
            boolean r0 = r7.debug
            if (r0 == 0) goto L85
            java.io.PrintStream r0 = r7.getDebugOut()
            r9.printStackTrace(r0)
        L85:
            javax.mail.NoSuchProviderException r9 = new javax.mail.NoSuchProviderException
            java.lang.String r8 = r8.getProtocol()
            r9.<init>(r8)
            throw r9
        L8f:
            javax.mail.NoSuchProviderException r8 = new javax.mail.NoSuchProviderException
            java.lang.String r9 = "null"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.Session.getService(javax.mail.Provider, javax.mail.URLName):java.lang.Object");
    }

    private static URL[] getSystemResources(String str) {
        return (URL[]) AccessController.doPrivileged(new AnonymousClass6(str));
    }

    private void loadAddressMap(Class cls) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        loadResource("/META-INF/javamail.default.address.map", cls, anonymousClass2);
        loadAllResources("META-INF/javamail.address.map", cls, anonymousClass2);
        try {
            StringBuilder sb2 = new StringBuilder(String.valueOf(System.getProperty("java.home")));
            String str = File.separator;
            sb2.append(str);
            sb2.append("lib");
            sb2.append(str);
            sb2.append("javamail.address.map");
            loadFile(sb2.toString(), anonymousClass2);
        } catch (SecurityException e10) {
            if (this.debug) {
                pr("DEBUG: can't get java.home: " + e10);
            }
        }
        if (this.addressMap.isEmpty()) {
            if (this.debug) {
                pr("DEBUG: failed to load address map, using defaults");
            }
            this.addressMap.put("rfc822", "smtp");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loadAllResources(java.lang.String r9, java.lang.Class r10, javax.mail.StreamLoader r11) {
        /*
            r8 = this;
            java.lang.String r0 = "DEBUG: "
            r1 = 0
            java.lang.ClassLoader r2 = getContextClassLoader()     // Catch: java.lang.Exception -> Lb1
            if (r2 != 0) goto Ld
            java.lang.ClassLoader r2 = r10.getClassLoader()     // Catch: java.lang.Exception -> Lb1
        Ld:
            if (r2 == 0) goto L14
            java.net.URL[] r2 = getResources(r2, r9)     // Catch: java.lang.Exception -> Lb1
            goto L18
        L14:
            java.net.URL[] r2 = getSystemResources(r9)     // Catch: java.lang.Exception -> Lb1
        L18:
            if (r2 == 0) goto Lc5
            r3 = r1
        L1b:
            int r4 = r2.length     // Catch: java.lang.Exception -> Lae
            if (r1 < r4) goto L21
            r1 = r3
            goto Lc5
        L21:
            r4 = r2[r1]     // Catch: java.lang.Exception -> Lae
            boolean r5 = r8.debug     // Catch: java.lang.Exception -> Lae
            if (r5 == 0) goto L38
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lae
            java.lang.String r6 = "DEBUG: URL "
            r5.<init>(r6)     // Catch: java.lang.Exception -> Lae
            r5.append(r4)     // Catch: java.lang.Exception -> Lae
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> Lae
            r8.pr(r5)     // Catch: java.lang.Exception -> Lae
        L38:
            r5 = 0
            java.io.InputStream r5 = openStream(r4)     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            if (r5 == 0) goto L59
            r11.load(r5)     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            r3 = 1
            boolean r6 = r8.debug     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            if (r6 == 0) goto L6e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            java.lang.String r7 = "DEBUG: successfully loaded resource: "
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            r6.append(r4)     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            r8.pr(r4)     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            goto L6e
        L59:
            boolean r6 = r8.debug     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            if (r6 == 0) goto L6e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            java.lang.String r7 = "DEBUG: not loading resource: "
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            r6.append(r4)     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
            r8.pr(r4)     // Catch: java.lang.Throwable -> L74 java.lang.SecurityException -> L76 java.io.IOException -> L8d
        L6e:
            if (r5 == 0) goto La4
        L70:
            r5.close()     // Catch: java.io.IOException -> La4 java.lang.Exception -> Lae
            goto La4
        L74:
            r1 = move-exception
            goto La8
        L76:
            r4 = move-exception
            boolean r6 = r8.debug     // Catch: java.lang.Throwable -> L74
            if (r6 == 0) goto L8a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L74
            r6.append(r4)     // Catch: java.lang.Throwable -> L74
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> L74
            r8.pr(r4)     // Catch: java.lang.Throwable -> L74
        L8a:
            if (r5 == 0) goto La4
            goto L70
        L8d:
            r4 = move-exception
            boolean r6 = r8.debug     // Catch: java.lang.Throwable -> L74
            if (r6 == 0) goto La1
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L74
            r6.append(r4)     // Catch: java.lang.Throwable -> L74
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> L74
            r8.pr(r4)     // Catch: java.lang.Throwable -> L74
        La1:
            if (r5 == 0) goto La4
            goto L70
        La4:
            int r1 = r1 + 1
            goto L1b
        La8:
            if (r5 == 0) goto Lad
            r5.close()     // Catch: java.io.IOException -> Lad java.lang.Exception -> Lae
        Lad:
            throw r1     // Catch: java.lang.Exception -> Lae
        Lae:
            r2 = move-exception
            r1 = r3
            goto Lb2
        Lb1:
            r2 = move-exception
        Lb2:
            boolean r3 = r8.debug
            if (r3 == 0) goto Lc5
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
            r8.pr(r0)
        Lc5:
            if (r1 != 0) goto Le1
            boolean r0 = r8.debug
            if (r0 == 0) goto Ld0
            java.lang.String r0 = "DEBUG: !anyLoaded"
            r8.pr(r0)
        Ld0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "/"
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r8.loadResource(r9, r10, r11)
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.Session.loadAllResources(java.lang.String, java.lang.Class, javax.mail.StreamLoader):void");
    }

    private void loadFile(String str, StreamLoader streamLoader) {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
                } catch (IOException unused) {
                    return;
                }
            } catch (IOException e10) {
                e = e10;
            } catch (SecurityException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            streamLoader.load(bufferedInputStream);
            if (this.debug) {
                pr("DEBUG: successfully loaded file: " + str);
            }
            bufferedInputStream.close();
        } catch (IOException e12) {
            e = e12;
            bufferedInputStream2 = bufferedInputStream;
            if (this.debug) {
                pr("DEBUG: not loading file: " + str);
                pr("DEBUG: " + e);
            }
            if (bufferedInputStream2 == null) {
                return;
            }
            bufferedInputStream2.close();
        } catch (SecurityException e13) {
            e = e13;
            bufferedInputStream2 = bufferedInputStream;
            if (this.debug) {
                pr("DEBUG: not loading file: " + str);
                pr("DEBUG: " + e);
            }
            if (bufferedInputStream2 == null) {
                return;
            }
            bufferedInputStream2.close();
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    private void loadProviders(Class cls) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        try {
            StringBuilder sb2 = new StringBuilder(String.valueOf(System.getProperty("java.home")));
            String str = File.separator;
            sb2.append(str);
            sb2.append("lib");
            sb2.append(str);
            sb2.append("javamail.providers");
            loadFile(sb2.toString(), anonymousClass1);
        } catch (SecurityException e10) {
            if (this.debug) {
                pr("DEBUG: can't get java.home: " + e10);
            }
        }
        loadAllResources("META-INF/javamail.providers", cls, anonymousClass1);
        loadResource("/META-INF/javamail.default.providers", cls, anonymousClass1);
        if (this.providers.size() == 0) {
            if (this.debug) {
                pr("DEBUG: failed to load any providers, using defaults");
            }
            Provider.Type type = Provider.Type.STORE;
            addProvider(new Provider(type, "imap", "com.sun.mail.imap.IMAPStore", "Sun Microsystems, Inc.", Version.version));
            addProvider(new Provider(type, "imaps", "com.sun.mail.imap.IMAPSSLStore", "Sun Microsystems, Inc.", Version.version));
            addProvider(new Provider(type, "pop3", "com.sun.mail.pop3.POP3Store", "Sun Microsystems, Inc.", Version.version));
            addProvider(new Provider(type, "pop3s", "com.sun.mail.pop3.POP3SSLStore", "Sun Microsystems, Inc.", Version.version));
            Provider.Type type2 = Provider.Type.TRANSPORT;
            addProvider(new Provider(type2, "smtp", "com.sun.mail.smtp.SMTPTransport", "Sun Microsystems, Inc.", Version.version));
            addProvider(new Provider(type2, "smtps", "com.sun.mail.smtp.SMTPSSLTransport", "Sun Microsystems, Inc.", Version.version));
        }
        if (this.debug) {
            pr("DEBUG: Tables of loaded providers");
            pr("DEBUG: Providers Listed By Class Name: " + this.providersByClassName.toString());
            pr("DEBUG: Providers Listed By Protocol: " + this.providersByProtocol.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadProvidersFromStream(InputStream inputStream) {
        if (inputStream != null) {
            LineInputStream lineInputStream = new LineInputStream(inputStream);
            while (true) {
                String readLine = lineInputStream.readLine();
                if (readLine != null) {
                    if (!readLine.startsWith("#")) {
                        StringTokenizer stringTokenizer = new StringTokenizer(readLine, AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER);
                        Provider.Type type = null;
                        String str = null;
                        String str2 = null;
                        String str3 = null;
                        String str4 = null;
                        while (stringTokenizer.hasMoreTokens()) {
                            String trim = stringTokenizer.nextToken().trim();
                            int indexOf = trim.indexOf(b9.i.f23662b);
                            if (trim.startsWith("protocol=")) {
                                str = trim.substring(indexOf + 1);
                            } else if (trim.startsWith("type=")) {
                                String substring = trim.substring(indexOf + 1);
                                if (substring.equalsIgnoreCase(b9.h.U)) {
                                    type = Provider.Type.STORE;
                                } else if (substring.equalsIgnoreCase("transport")) {
                                    type = Provider.Type.TRANSPORT;
                                }
                            } else if (trim.startsWith("class=")) {
                                str2 = trim.substring(indexOf + 1);
                            } else if (trim.startsWith("vendor=")) {
                                str3 = trim.substring(indexOf + 1);
                            } else if (trim.startsWith("version=")) {
                                str4 = trim.substring(indexOf + 1);
                            }
                        }
                        if (type != null && str != null && str2 != null && str.length() > 0 && str2.length() > 0) {
                            addProvider(new Provider(type, str, str2, str3, str4));
                        } else if (this.debug) {
                            pr("DEBUG: Bad provider entry: " + readLine);
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    private void loadResource(String str, Class cls, StreamLoader streamLoader) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = getResourceAsStream(cls, str);
                if (inputStream != null) {
                    streamLoader.load(inputStream);
                    if (this.debug) {
                        pr("DEBUG: successfully loaded resource: " + str);
                    }
                } else if (this.debug) {
                    pr("DEBUG: not loading resource: " + str);
                }
                if (inputStream == null) {
                    return;
                }
            } catch (IOException e10) {
                if (this.debug) {
                    pr("DEBUG: " + e10);
                }
                if (0 == 0) {
                    return;
                }
            } catch (SecurityException e11) {
                if (this.debug) {
                    pr("DEBUG: " + e11);
                }
                if (0 == 0) {
                    return;
                }
            }
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th2;
        }
    }

    private static InputStream openStream(URL url) {
        try {
            return (InputStream) AccessController.doPrivileged(new AnonymousClass7(url));
        } catch (PrivilegedActionException e10) {
            throw ((IOException) e10.getException());
        }
    }

    private void pr(String str) {
        getDebugOut().println(str);
    }

    public synchronized void addProvider(Provider provider) {
        this.providers.addElement(provider);
        this.providersByClassName.put(provider.getClassName(), provider);
        if (!this.providersByProtocol.containsKey(provider.getProtocol())) {
            this.providersByProtocol.put(provider.getProtocol(), provider);
        }
    }

    public synchronized boolean getDebug() {
        return this.debug;
    }

    public synchronized PrintStream getDebugOut() {
        PrintStream printStream = this.out;
        if (printStream == null) {
            return System.out;
        }
        return printStream;
    }

    public Folder getFolder(URLName uRLName) {
        Store store = getStore(uRLName);
        store.connect();
        return store.getFolder(uRLName);
    }

    public PasswordAuthentication getPasswordAuthentication(URLName uRLName) {
        return (PasswordAuthentication) this.authTable.get(uRLName);
    }

    public Properties getProperties() {
        return this.props;
    }

    public String getProperty(String str) {
        return this.props.getProperty(str);
    }

    public synchronized Provider getProvider(String str) {
        Provider provider;
        if (str != null) {
            if (str.length() > 0) {
                Properties properties = this.props;
                String property = properties.getProperty("mail." + str + ".class");
                if (property != null) {
                    if (this.debug) {
                        pr("DEBUG: mail." + str + ".class property exists and points to " + property);
                    }
                    provider = (Provider) this.providersByClassName.get(property);
                } else {
                    provider = null;
                }
                if (provider != null) {
                    return provider;
                }
                Provider provider2 = (Provider) this.providersByProtocol.get(str);
                if (provider2 != null) {
                    if (this.debug) {
                        pr("DEBUG: getProvider() returning " + provider2.toString());
                    }
                    return provider2;
                }
                throw new NoSuchProviderException("No provider for " + str);
            }
        }
        throw new NoSuchProviderException("Invalid protocol: null");
    }

    public synchronized Provider[] getProviders() {
        Provider[] providerArr;
        providerArr = new Provider[this.providers.size()];
        this.providers.copyInto(providerArr);
        return providerArr;
    }

    public Store getStore() {
        return getStore(getProperty("mail.store.protocol"));
    }

    public Transport getTransport() {
        return getTransport(getProperty("mail.transport.protocol"));
    }

    public PasswordAuthentication requestPasswordAuthentication(InetAddress inetAddress, int i10, String str, String str2, String str3) {
        Authenticator authenticator = this.authenticator;
        if (authenticator != null) {
            return authenticator.requestPasswordAuthentication(inetAddress, i10, str, str2, str3);
        }
        return null;
    }

    public synchronized void setDebug(boolean z10) {
        this.debug = z10;
        if (z10) {
            pr("DEBUG: setDebug: JavaMail version 1.4.1");
        }
    }

    public synchronized void setDebugOut(PrintStream printStream) {
        this.out = printStream;
    }

    public void setPasswordAuthentication(URLName uRLName, PasswordAuthentication passwordAuthentication) {
        if (passwordAuthentication == null) {
            this.authTable.remove(uRLName);
        } else {
            this.authTable.put(uRLName, passwordAuthentication);
        }
    }

    public synchronized void setProtocolForAddress(String str, String str2) {
        if (str2 == null) {
            this.addressMap.remove(str);
        } else {
            this.addressMap.put(str, str2);
        }
    }

    public synchronized void setProvider(Provider provider) {
        if (provider != null) {
            this.providersByProtocol.put(provider.getProtocol(), provider);
            Properties properties = this.props;
            properties.put("mail." + provider.getProtocol() + ".class", provider.getClassName());
        } else {
            throw new NoSuchProviderException("Can't set null provider");
        }
    }

    public static Session getInstance(Properties properties) {
        return new Session(properties, null);
    }

    public Store getStore(String str) {
        return getStore(new URLName(str, null, -1, null, null, null));
    }

    public Transport getTransport(String str) {
        return getTransport(new URLName(str, null, -1, null, null, null));
    }

    public Store getStore(URLName uRLName) {
        return getStore(getProvider(uRLName.getProtocol()), uRLName);
    }

    public Transport getTransport(URLName uRLName) {
        return getTransport(getProvider(uRLName.getProtocol()), uRLName);
    }

    public Store getStore(Provider provider) {
        return getStore(provider, null);
    }

    public Transport getTransport(Provider provider) {
        return getTransport(provider, null);
    }

    private Store getStore(Provider provider, URLName uRLName) {
        if (provider != null && provider.getType() == Provider.Type.STORE) {
            try {
                return (Store) getService(provider, uRLName);
            } catch (ClassCastException unused) {
                throw new NoSuchProviderException("incorrect class");
            }
        }
        throw new NoSuchProviderException("invalid provider");
    }

    public Transport getTransport(Address address) {
        String str = (String) this.addressMap.get(address.getType());
        if (str != null) {
            return getTransport(str);
        }
        throw new NoSuchProviderException("No provider for Address type: " + address.getType());
    }

    public static Session getDefaultInstance(Properties properties) {
        return getDefaultInstance(properties, null);
    }

    private Transport getTransport(Provider provider, URLName uRLName) {
        if (provider != null && provider.getType() == Provider.Type.TRANSPORT) {
            try {
                return (Transport) getService(provider, uRLName);
            } catch (ClassCastException unused) {
                throw new NoSuchProviderException("incorrect class");
            }
        }
        throw new NoSuchProviderException("invalid provider");
    }
}
