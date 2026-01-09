package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: AppInitializer.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d  reason: collision with root package name */
    private static volatile a f6596d;

    /* renamed from: e  reason: collision with root package name */
    private static final Object f6597e = new Object();

    /* renamed from: c  reason: collision with root package name */
    final Context f6600c;

    /* renamed from: b  reason: collision with root package name */
    final Set<Class<? extends x1.a<?>>> f6599b = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    final Map<Class<?>, Object> f6598a = new HashMap();

    a(Context context) {
        this.f6600c = context.getApplicationContext();
    }

    private <T> T d(Class<? extends x1.a<?>> cls, Set<Class<?>> set) {
        T t10;
        if (y1.a.d()) {
            try {
                y1.a.a(cls.getSimpleName());
            } finally {
                y1.a.b();
            }
        }
        if (!set.contains(cls)) {
            if (!this.f6598a.containsKey(cls)) {
                set.add(cls);
                x1.a<?> newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class<? extends x1.a<?>>> a10 = newInstance.a();
                if (!a10.isEmpty()) {
                    for (Class<? extends x1.a<?>> cls2 : a10) {
                        if (!this.f6598a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                t10 = (T) newInstance.b(this.f6600c);
                set.remove(cls);
                this.f6598a.put(cls, t10);
            } else {
                t10 = (T) this.f6598a.get(cls);
            }
            return t10;
        }
        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
    }

    public static a e(Context context) {
        if (f6596d == null) {
            synchronized (f6597e) {
                if (f6596d == null) {
                    f6596d = new a(context);
                }
            }
        }
        return f6596d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        try {
            try {
                y1.a.a("Startup");
                b(this.f6600c.getPackageManager().getProviderInfo(new ComponentName(this.f6600c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e10) {
                throw new StartupException(e10);
            }
        } finally {
            y1.a.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void b(Bundle bundle) {
        String string = this.f6600c.getString(R$string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (x1.a.class.isAssignableFrom(cls)) {
                            this.f6599b.add(cls);
                        }
                    }
                }
                for (Class<? extends x1.a<?>> cls2 : this.f6599b) {
                    d(cls2, hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new StartupException(e10);
            }
        }
    }

    <T> T c(Class<? extends x1.a<?>> cls) {
        T t10;
        synchronized (f6597e) {
            t10 = (T) this.f6598a.get(cls);
            if (t10 == null) {
                t10 = (T) d(cls, new HashSet());
            }
        }
        return t10;
    }

    public <T> T f(Class<? extends x1.a<T>> cls) {
        return (T) c(cls);
    }

    public boolean g(Class<? extends x1.a<?>> cls) {
        return this.f6599b.contains(cls);
    }
}
