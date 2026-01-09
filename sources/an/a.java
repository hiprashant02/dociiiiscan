package an;

import java.security.AccessController;
import java.security.PrivilegedAction;
/* loaded from: classes5.dex */
public class a {

    /* renamed from: an.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static class C0009a implements PrivilegedAction {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f574a;

        C0009a(String str) {
            this.f574a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Class.forName(this.f574a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static Class a(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            if (classLoader != null) {
                return classLoader.loadClass(str);
            }
            return (Class) AccessController.doPrivileged(new C0009a(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
