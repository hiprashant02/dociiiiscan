package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
/* compiled from: ViewModel.java */
/* loaded from: classes.dex */
public abstract class i0 {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f5741a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Set<Closeable> f5742b = new LinkedHashSet();

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f5743c = false;

    private static void c(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        this.f5743c = true;
        Map<String, Object> map = this.f5741a;
        if (map != null) {
            synchronized (map) {
                for (Object obj : this.f5741a.values()) {
                    c(obj);
                }
            }
        }
        Set<Closeable> set = this.f5742b;
        if (set != null) {
            synchronized (set) {
                for (Closeable closeable : this.f5742b) {
                    c(closeable);
                }
            }
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> T d(String str) {
        T t10;
        Map<String, Object> map = this.f5741a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t10 = (T) this.f5741a.get(str);
        }
        return t10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> T f(String str, T t10) {
        Object obj;
        synchronized (this.f5741a) {
            obj = this.f5741a.get(str);
            if (obj == null) {
                this.f5741a.put(str, t10);
            }
        }
        if (obj != null) {
            t10 = obj;
        }
        if (this.f5743c) {
            c(t10);
        }
        return t10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
    }
}
