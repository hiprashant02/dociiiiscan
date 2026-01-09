package p3;

import java.util.ArrayList;
import java.util.List;
/* compiled from: EncoderRegistry.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final List<C0658a<?>> f50003a = new ArrayList();

    /* compiled from: EncoderRegistry.java */
    /* renamed from: p3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0658a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f50004a;

        /* renamed from: b  reason: collision with root package name */
        final b3.a<T> f50005b;

        C0658a(Class<T> cls, b3.a<T> aVar) {
            this.f50004a = cls;
            this.f50005b = aVar;
        }

        boolean a(Class<?> cls) {
            return this.f50004a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(Class<T> cls, b3.a<T> aVar) {
        this.f50003a.add(new C0658a<>(cls, aVar));
    }

    public synchronized <T> b3.a<T> b(Class<T> cls) {
        for (C0658a<?> c0658a : this.f50003a) {
            if (c0658a.a(cls)) {
                return (b3.a<T>) c0658a.f50005b;
            }
        }
        return null;
    }
}
