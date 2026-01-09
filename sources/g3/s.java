package g3;

import com.bumptech.glide.Registry;
import g3.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* compiled from: MultiModelLoaderFactory.java */
/* loaded from: classes.dex */
public class s {

    /* renamed from: e  reason: collision with root package name */
    private static final c f42819e = new c();

    /* renamed from: f  reason: collision with root package name */
    private static final o<Object, Object> f42820f = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<b<?, ?>> f42821a;

    /* renamed from: b  reason: collision with root package name */
    private final c f42822b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<b<?, ?>> f42823c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.core.util.f<List<Throwable>> f42824d;

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    private static class a implements o<Object, Object> {
        a() {
        }

        @Override // g3.o
        public o.a<Object> a(Object obj, int i10, int i11, b3.d dVar) {
            return null;
        }

        @Override // g3.o
        public boolean b(Object obj) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    public static class b<Model, Data> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<Model> f42825a;

        /* renamed from: b  reason: collision with root package name */
        final Class<Data> f42826b;

        /* renamed from: c  reason: collision with root package name */
        final p<? extends Model, ? extends Data> f42827c;

        public b(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
            this.f42825a = cls;
            this.f42826b = cls2;
            this.f42827c = pVar;
        }

        public boolean a(Class<?> cls) {
            return this.f42825a.isAssignableFrom(cls);
        }

        public boolean b(Class<?> cls, Class<?> cls2) {
            if (a(cls) && this.f42826b.isAssignableFrom(cls2)) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    static class c {
        c() {
        }

        public <Model, Data> r<Model, Data> a(List<o<Model, Data>> list, androidx.core.util.f<List<Throwable>> fVar) {
            return new r<>(list, fVar);
        }
    }

    public s(androidx.core.util.f<List<Throwable>> fVar) {
        this(fVar, f42819e);
    }

    private <Model, Data> void a(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar, boolean z10) {
        int i10;
        b<?, ?> bVar = new b<>(cls, cls2, pVar);
        List<b<?, ?>> list = this.f42821a;
        if (z10) {
            i10 = list.size();
        } else {
            i10 = 0;
        }
        list.add(i10, bVar);
    }

    private <Model, Data> o<Model, Data> c(b<?, ?> bVar) {
        return (o) t3.k.d(bVar.f42827c.e(this));
    }

    private static <Model, Data> o<Model, Data> f() {
        return (o<Model, Data>) f42820f;
    }

    private <Model, Data> p<Model, Data> h(b<?, ?> bVar) {
        return (p<Model, Data>) bVar.f42827c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized <Model, Data> void b(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        a(cls, cls2, pVar, true);
    }

    public synchronized <Model, Data> o<Model, Data> d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b<?, ?> bVar : this.f42821a) {
                if (this.f42823c.contains(bVar)) {
                    z10 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f42823c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f42823c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f42822b.a(arrayList, this.f42824d);
            } else if (arrayList.size() == 1) {
                return (o) arrayList.get(0);
            } else if (z10) {
                return f();
            } else {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
        } catch (Throwable th2) {
            this.f42823c.clear();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized <Model> List<o<Model, ?>> e(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f42821a) {
                if (!this.f42823c.contains(bVar) && bVar.a(cls)) {
                    this.f42823c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f42823c.remove(bVar);
                }
            }
        } catch (Throwable th2) {
            this.f42823c.clear();
            throw th2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized List<Class<?>> g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f42821a) {
            if (!arrayList.contains(bVar.f42826b) && bVar.a(cls)) {
                arrayList.add(bVar.f42826b);
            }
        }
        return arrayList;
    }

    synchronized <Model, Data> List<p<? extends Model, ? extends Data>> i(Class<Model> cls, Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it2 = this.f42821a.iterator();
        while (it2.hasNext()) {
            b<?, ?> next = it2.next();
            if (next.b(cls, cls2)) {
                it2.remove();
                arrayList.add(h(next));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized <Model, Data> List<p<? extends Model, ? extends Data>> j(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        List<p<? extends Model, ? extends Data>> i10;
        i10 = i(cls, cls2);
        b(cls, cls2, pVar);
        return i10;
    }

    s(androidx.core.util.f<List<Throwable>> fVar, c cVar) {
        this.f42821a = new ArrayList();
        this.f42823c = new HashSet();
        this.f42824d = fVar;
        this.f42822b = cVar;
    }
}
