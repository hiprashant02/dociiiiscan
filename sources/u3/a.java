package u3;

import android.util.Log;
import androidx.core.util.h;
import java.util.ArrayList;
import java.util.List;
/* compiled from: FactoryPools.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final g<Object> f53324a = new C0715a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public class b<T> implements d<List<T>> {
        b() {
        }

        @Override // u3.a.d
        /* renamed from: a */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public class c<T> implements g<List<T>> {
        c() {
        }

        @Override // u3.a.g
        /* renamed from: b */
        public void a(List<T> list) {
            list.clear();
        }
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface d<T> {
        T create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public static final class e<T> implements androidx.core.util.f<T> {

        /* renamed from: a  reason: collision with root package name */
        private final d<T> f53325a;

        /* renamed from: b  reason: collision with root package name */
        private final g<T> f53326b;

        /* renamed from: c  reason: collision with root package name */
        private final androidx.core.util.f<T> f53327c;

        e(androidx.core.util.f<T> fVar, d<T> dVar, g<T> gVar) {
            this.f53327c = fVar;
            this.f53325a = dVar;
            this.f53326b = gVar;
        }

        @Override // androidx.core.util.f
        public boolean a(T t10) {
            if (t10 instanceof f) {
                ((f) t10).a().b(true);
            }
            this.f53326b.a(t10);
            return this.f53327c.a(t10);
        }

        @Override // androidx.core.util.f
        public T b() {
            T b10 = this.f53327c.b();
            if (b10 == null) {
                b10 = this.f53325a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + b10.getClass());
                }
            }
            if (b10 instanceof f) {
                ((f) b10).a().b(false);
            }
            return b10;
        }
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface f {
        u3.c a();
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface g<T> {
        void a(T t10);
    }

    private static <T extends f> androidx.core.util.f<T> a(androidx.core.util.f<T> fVar, d<T> dVar) {
        return b(fVar, dVar, c());
    }

    private static <T> androidx.core.util.f<T> b(androidx.core.util.f<T> fVar, d<T> dVar, g<T> gVar) {
        return new e(fVar, dVar, gVar);
    }

    private static <T> g<T> c() {
        return (g<T>) f53324a;
    }

    public static <T extends f> androidx.core.util.f<T> d(int i10, d<T> dVar) {
        return a(new h(i10), dVar);
    }

    public static <T> androidx.core.util.f<List<T>> e() {
        return f(20);
    }

    public static <T> androidx.core.util.f<List<T>> f(int i10) {
        return b(new h(i10), new b(), new c());
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: u3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0715a implements g<Object> {
        C0715a() {
        }

        @Override // u3.a.g
        public void a(Object obj) {
        }
    }
}
