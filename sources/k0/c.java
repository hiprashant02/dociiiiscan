package k0;

import androidx.camera.core.n1;
import androidx.camera.extensions.impl.ExtensionVersionImpl;
/* compiled from: ExtensionVersion.java */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    private static volatile c f47331a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExtensionVersion.java */
    /* loaded from: classes.dex */
    public static class a extends c {
        a() {
        }

        @Override // k0.c
        e c() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExtensionVersion.java */
    /* loaded from: classes.dex */
    public static class b extends c {

        /* renamed from: c  reason: collision with root package name */
        private static ExtensionVersionImpl f47332c;

        /* renamed from: b  reason: collision with root package name */
        private e f47333b;

        b() {
            if (f47332c == null) {
                f47332c = new ExtensionVersionImpl();
            }
            e i10 = e.i(f47332c.checkApiVersion(k0.b.a().d()));
            if (i10 != null && k0.b.a().b().f() == i10.f()) {
                this.f47333b = i10;
            }
            n1.a("ExtenderVersion", "Selected vendor runtime: " + this.f47333b);
        }

        @Override // k0.c
        e c() {
            return this.f47333b;
        }
    }

    private static c a() {
        if (f47331a != null) {
            return f47331a;
        }
        synchronized (c.class) {
            if (f47331a == null) {
                try {
                    f47331a = new b();
                } catch (NoClassDefFoundError unused) {
                    n1.a("ExtenderVersion", "No versioning extender found. Falling back to default.");
                    f47331a = new a();
                }
            }
        }
        return f47331a;
    }

    public static e b() {
        return a().c();
    }

    public static boolean d(e eVar) {
        if (b().a(eVar.f(), eVar.g()) >= 0) {
            return true;
        }
        return false;
    }

    abstract e c();
}
