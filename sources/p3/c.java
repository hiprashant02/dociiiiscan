package p3;

import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.engine.r;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import n3.g;
import t3.j;
/* compiled from: LoadPathCache.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: c  reason: collision with root package name */
    private static final r<?, ?, ?> f50007c = new r<>(Object.class, Object.class, Object.class, Collections.singletonList(new h(Object.class, Object.class, Object.class, Collections.emptyList(), new g(), null)), null);

    /* renamed from: a  reason: collision with root package name */
    private final androidx.collection.a<j, r<?, ?, ?>> f50008a = new androidx.collection.a<>();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<j> f50009b = new AtomicReference<>();

    private j b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        j andSet = this.f50009b.getAndSet(null);
        if (andSet == null) {
            andSet = new j();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public <Data, TResource, Transcode> r<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        r<Data, TResource, Transcode> rVar;
        j b10 = b(cls, cls2, cls3);
        synchronized (this.f50008a) {
            rVar = (r<Data, TResource, Transcode>) this.f50008a.get(b10);
        }
        this.f50009b.set(b10);
        return rVar;
    }

    public boolean c(r<?, ?, ?> rVar) {
        return f50007c.equals(rVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, r<?, ?, ?> rVar) {
        synchronized (this.f50008a) {
            androidx.collection.a<j, r<?, ?, ?>> aVar = this.f50008a;
            j jVar = new j(cls, cls2, cls3);
            if (rVar == null) {
                rVar = f50007c;
            }
            aVar.put(jVar, rVar);
        }
    }
}
