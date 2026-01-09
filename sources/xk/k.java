package xk;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
/* compiled from: FastServiceLoader.kt */
/* loaded from: classes5.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final k f54906a = new k();

    private k() {
    }

    private final <S> S a(String str, ClassLoader classLoader, Class<S> cls) {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    private final <S> List<S> b(Class<S> cls, ClassLoader classLoader) {
        List<S> i02;
        try {
            return d(cls, classLoader);
        } catch (Throwable unused) {
            i02 = yj.z.i0(ServiceLoader.load(cls, classLoader));
            return i02;
        }
    }

    private final List<String> e(URL url) {
        boolean K;
        String L0;
        String S0;
        String L02;
        String url2 = url.toString();
        K = kotlin.text.u.K(url2, "jar", false, 2, null);
        if (K) {
            L0 = kotlin.text.x.L0(url2, "jar:file:", null, 2, null);
            S0 = kotlin.text.x.S0(L0, '!', null, 2, null);
            L02 = kotlin.text.x.L0(url2, "!/", null, 2, null);
            JarFile jarFile = new JarFile(S0, false);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(L02)), "UTF-8"));
                List<String> f10 = f54906a.f(bufferedReader);
                hk.b.a(bufferedReader, null);
                jarFile.close();
                return f10;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        jarFile.close();
                        throw th3;
                    } catch (Throwable th4) {
                        xj.f.a(th2, th4);
                        throw th2;
                    }
                }
            }
        }
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(url.openStream()));
        try {
            List<String> f11 = f54906a.f(bufferedReader2);
            hk.b.a(bufferedReader2, null);
            return f11;
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                hk.b.a(bufferedReader2, th5);
                throw th6;
            }
        }
    }

    private final List<String> f(BufferedReader bufferedReader) {
        List<String> i02;
        String T0;
        CharSequence U0;
        boolean z10;
        boolean z11;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                i02 = yj.z.i0(linkedHashSet);
                return i02;
            }
            T0 = kotlin.text.x.T0(readLine, "#", null, 2, null);
            U0 = kotlin.text.x.U0(T0);
            String obj = U0.toString();
            boolean z12 = false;
            int i10 = 0;
            while (true) {
                if (i10 < obj.length()) {
                    char charAt = obj.charAt(i10);
                    if (charAt != '.' && !Character.isJavaIdentifierPart(charAt)) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (!z11) {
                        z10 = false;
                        break;
                    }
                    i10++;
                } else {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                if (obj.length() > 0) {
                    z12 = true;
                }
                if (z12) {
                    linkedHashSet.add(obj);
                }
            } else {
                throw new IllegalArgumentException(("Illegal service provider class name: " + obj).toString());
            }
        }
    }

    public final List<u> c() {
        u uVar;
        if (!l.a()) {
            return b(u.class, u.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            u uVar2 = null;
            try {
                uVar = (u) u.class.cast(Class.forName("tk.a", true, u.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused) {
                uVar = null;
            }
            if (uVar != null) {
                arrayList.add(uVar);
            }
            try {
                uVar2 = (u) u.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, u.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused2) {
            }
            if (uVar2 != null) {
                arrayList.add(uVar2);
                return arrayList;
            }
            return arrayList;
        } catch (Throwable unused3) {
            return b(u.class, u.class.getClassLoader());
        }
    }

    public final <S> List<S> d(Class<S> cls, ClassLoader classLoader) {
        Set<String> m02;
        int t10;
        ArrayList<URL> list = Collections.list(classLoader.getResources("META-INF/services/" + cls.getName()));
        kotlin.jvm.internal.r.f(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            yj.w.y(arrayList, f54906a.e(url));
        }
        m02 = yj.z.m0(arrayList);
        if (!m02.isEmpty()) {
            t10 = yj.s.t(m02, 10);
            ArrayList arrayList2 = new ArrayList(t10);
            for (String str : m02) {
                arrayList2.add(f54906a.a(str, classLoader, cls));
            }
            return arrayList2;
        }
        throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
    }
}
