package g3;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: ModelLoaderRegistry.java */
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private final s f42806a;

    /* renamed from: b  reason: collision with root package name */
    private final a f42807b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ModelLoaderRegistry.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<Class<?>, C0544a<?>> f42808a = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ModelLoaderRegistry.java */
        /* renamed from: g3.q$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0544a<Model> {

            /* renamed from: a  reason: collision with root package name */
            final List<o<Model, ?>> f42809a;

            public C0544a(List<o<Model, ?>> list) {
                this.f42809a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f42808a.clear();
        }

        public <Model> List<o<Model, ?>> b(Class<Model> cls) {
            C0544a<?> c0544a = this.f42808a.get(cls);
            if (c0544a == null) {
                return null;
            }
            return (List<o<Model, ?>>) c0544a.f42809a;
        }

        public <Model> void c(Class<Model> cls, List<o<Model, ?>> list) {
            if (this.f42808a.put(cls, new C0544a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public q(androidx.core.util.f<List<Throwable>> fVar) {
        this(new s(fVar));
    }

    private static <A> Class<A> b(A a10) {
        return (Class<A>) a10.getClass();
    }

    private synchronized <A> List<o<A, ?>> e(Class<A> cls) {
        List<o<A, ?>> b10;
        b10 = this.f42807b.b(cls);
        if (b10 == null) {
            b10 = Collections.unmodifiableList(this.f42806a.e(cls));
            this.f42807b.c(cls, b10);
        }
        return b10;
    }

    private <Model, Data> void g(List<p<? extends Model, ? extends Data>> list) {
        for (p<? extends Model, ? extends Data> pVar : list) {
            pVar.d();
        }
    }

    public synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        this.f42806a.b(cls, cls2, pVar);
        this.f42807b.a();
    }

    public synchronized List<Class<?>> c(Class<?> cls) {
        return this.f42806a.g(cls);
    }

    public <A> List<o<A, ?>> d(A a10) {
        List<o<A, ?>> e10 = e(b(a10));
        if (!e10.isEmpty()) {
            int size = e10.size();
            List<o<A, ?>> emptyList = Collections.emptyList();
            boolean z10 = true;
            for (int i10 = 0; i10 < size; i10++) {
                o<A, ?> oVar = e10.get(i10);
                if (oVar.b(a10)) {
                    if (z10) {
                        emptyList = new ArrayList<>(size - i10);
                        z10 = false;
                    }
                    emptyList.add(oVar);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new Registry.NoModelLoaderAvailableException(a10, e10);
        }
        throw new Registry.NoModelLoaderAvailableException(a10);
    }

    public synchronized <Model, Data> void f(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        g(this.f42806a.j(cls, cls2, pVar));
        this.f42807b.a();
    }

    private q(s sVar) {
        this.f42807b = new a();
        this.f42806a = sVar;
    }
}
