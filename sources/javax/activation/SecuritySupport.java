package javax.activation;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.ArrayList;
import java.util.Enumeration;
/* loaded from: classes5.dex */
class SecuritySupport {

    /* renamed from: javax.activation.SecuritySupport$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements PrivilegedAction {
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

    /* renamed from: javax.activation.SecuritySupport$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 implements PrivilegedExceptionAction {
        private final /* synthetic */ Class val$c;
        private final /* synthetic */ String val$name;

        AnonymousClass2(Class cls, String str) {
            this.val$c = cls;
            this.val$name = str;
        }

        @Override // java.security.PrivilegedExceptionAction
        public Object run() {
            return this.val$c.getResourceAsStream(this.val$name);
        }
    }

    /* renamed from: javax.activation.SecuritySupport$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 implements PrivilegedAction {
        private final /* synthetic */ ClassLoader val$cl;
        private final /* synthetic */ String val$name;

        AnonymousClass3(ClassLoader classLoader, String str) {
            this.val$cl = classLoader;
            this.val$name = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            URL[] urlArr = null;
            try {
                ArrayList arrayList = new ArrayList();
                Enumeration<URL> resources = this.val$cl.getResources(this.val$name);
                while (resources != null && resources.hasMoreElements()) {
                    URL nextElement = resources.nextElement();
                    if (nextElement != null) {
                        arrayList.add(nextElement);
                    }
                }
                if (arrayList.size() <= 0) {
                    return null;
                }
                urlArr = new URL[arrayList.size()];
                return (URL[]) arrayList.toArray(urlArr);
            } catch (IOException | SecurityException unused) {
                return urlArr;
            }
        }
    }

    /* renamed from: javax.activation.SecuritySupport$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass4 implements PrivilegedAction {
        private final /* synthetic */ String val$name;

        AnonymousClass4(String str) {
            this.val$name = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            URL[] urlArr = null;
            try {
                ArrayList arrayList = new ArrayList();
                Enumeration<URL> systemResources = ClassLoader.getSystemResources(this.val$name);
                while (systemResources != null && systemResources.hasMoreElements()) {
                    URL nextElement = systemResources.nextElement();
                    if (nextElement != null) {
                        arrayList.add(nextElement);
                    }
                }
                if (arrayList.size() <= 0) {
                    return null;
                }
                urlArr = new URL[arrayList.size()];
                return (URL[]) arrayList.toArray(urlArr);
            } catch (IOException | SecurityException unused) {
                return urlArr;
            }
        }
    }

    /* renamed from: javax.activation.SecuritySupport$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass5 implements PrivilegedExceptionAction {
        private final /* synthetic */ URL val$url;

        AnonymousClass5(URL url) {
            this.val$url = url;
        }

        @Override // java.security.PrivilegedExceptionAction
        public Object run() {
            return this.val$url.openStream();
        }
    }

    private SecuritySupport() {
    }

    public static ClassLoader getContextClassLoader() {
        return (ClassLoader) AccessController.doPrivileged(new AnonymousClass1());
    }

    public static InputStream getResourceAsStream(Class cls, String str) {
        try {
            return (InputStream) AccessController.doPrivileged(new AnonymousClass2(cls, str));
        } catch (PrivilegedActionException e10) {
            throw ((IOException) e10.getException());
        }
    }

    public static URL[] getResources(ClassLoader classLoader, String str) {
        return (URL[]) AccessController.doPrivileged(new AnonymousClass3(classLoader, str));
    }

    public static URL[] getSystemResources(String str) {
        return (URL[]) AccessController.doPrivileged(new AnonymousClass4(str));
    }

    public static InputStream openStream(URL url) {
        try {
            return (InputStream) AccessController.doPrivileged(new AnonymousClass5(url));
        } catch (PrivilegedActionException e10) {
            throw ((IOException) e10.getException());
        }
    }
}
