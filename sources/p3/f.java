package p3;

import java.util.ArrayList;
import java.util.List;
/* compiled from: ResourceEncoderRegistry.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<?>> f50017a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceEncoderRegistry.java */
    /* loaded from: classes.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f50018a;

        /* renamed from: b  reason: collision with root package name */
        final b3.f<T> f50019b;

        a(Class<T> cls, b3.f<T> fVar) {
            this.f50018a = cls;
            this.f50019b = fVar;
        }

        boolean a(Class<?> cls) {
            return this.f50018a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(Class<Z> cls, b3.f<Z> fVar) {
        this.f50017a.add(new a<>(cls, fVar));
    }

    public synchronized <Z> b3.f<Z> b(Class<Z> cls) {
        int size = this.f50017a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a<?> aVar = this.f50017a.get(i10);
            if (aVar.a(cls)) {
                return (b3.f<Z>) aVar.f50019b;
            }
        }
        return null;
    }
}
