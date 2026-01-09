package n3;

import java.util.ArrayList;
import java.util.List;
/* compiled from: TranscoderRegistry.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<?, ?>> f49052a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TranscoderRegistry.java */
    /* loaded from: classes.dex */
    public static final class a<Z, R> {

        /* renamed from: a  reason: collision with root package name */
        final Class<Z> f49053a;

        /* renamed from: b  reason: collision with root package name */
        final Class<R> f49054b;

        /* renamed from: c  reason: collision with root package name */
        final e<Z, R> f49055c;

        a(Class<Z> cls, Class<R> cls2, e<Z, R> eVar) {
            this.f49053a = cls;
            this.f49054b = cls2;
            this.f49055c = eVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            if (this.f49053a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f49054b)) {
                return true;
            }
            return false;
        }
    }

    public synchronized <Z, R> e<Z, R> a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.b();
        }
        for (a<?, ?> aVar : this.f49052a) {
            if (aVar.a(cls, cls2)) {
                return (e<Z, R>) aVar.f49055c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized <Z, R> List<Class<R>> b(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a<?, ?> aVar : this.f49052a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f49054b)) {
                arrayList.add(aVar.f49054b);
            }
        }
        return arrayList;
    }

    public synchronized <Z, R> void c(Class<Z> cls, Class<R> cls2, e<Z, R> eVar) {
        this.f49052a.add(new a<>(cls, cls2, eVar));
    }
}
