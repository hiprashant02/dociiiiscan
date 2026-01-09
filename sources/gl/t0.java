package gl;

import fl.c;
import kotlinx.serialization.SerializationException;
/* compiled from: Tuples.kt */
/* loaded from: classes5.dex */
public abstract class t0<K, V, R> implements cl.c<R> {

    /* renamed from: a  reason: collision with root package name */
    private final cl.c<K> f43965a;

    /* renamed from: b  reason: collision with root package name */
    private final cl.c<V> f43966b;

    public /* synthetic */ t0(cl.c cVar, cl.c cVar2, kotlin.jvm.internal.j jVar) {
        this(cVar, cVar2);
    }

    protected abstract K a(R r10);

    protected abstract V b(R r10);

    protected abstract R c(K k10, V v10);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cl.b
    public R deserialize(fl.e decoder) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        kotlin.jvm.internal.r.g(decoder, "decoder");
        fl.c c10 = decoder.c(getDescriptor());
        if (!c10.n()) {
            obj = j2.f43903a;
            obj2 = j2.f43903a;
            Object obj5 = obj2;
            while (true) {
                int E = c10.E(getDescriptor());
                if (E != -1) {
                    if (E != 0) {
                        if (E == 1) {
                            obj5 = c.a.c(c10, getDescriptor(), 1, this.f43966b, null, 8, null);
                        } else {
                            throw new SerializationException("Invalid index: " + E);
                        }
                    } else {
                        obj = c.a.c(c10, getDescriptor(), 0, this.f43965a, null, 8, null);
                    }
                } else {
                    c10.b(getDescriptor());
                    obj3 = j2.f43903a;
                    if (obj != obj3) {
                        obj4 = j2.f43903a;
                        if (obj5 != obj4) {
                            return (R) c(obj, obj5);
                        }
                        throw new SerializationException("Element 'value' is missing");
                    }
                    throw new SerializationException("Element 'key' is missing");
                }
            }
        } else {
            return (R) c(c.a.c(c10, getDescriptor(), 0, this.f43965a, null, 8, null), c.a.c(c10, getDescriptor(), 1, this.f43966b, null, 8, null));
        }
    }

    @Override // cl.i
    public void serialize(fl.f encoder, R r10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        fl.d c10 = encoder.c(getDescriptor());
        c10.z(getDescriptor(), 0, this.f43965a, a(r10));
        c10.z(getDescriptor(), 1, this.f43966b, b(r10));
        c10.b(getDescriptor());
    }

    private t0(cl.c<K> cVar, cl.c<V> cVar2) {
        this.f43965a = cVar;
        this.f43966b = cVar2;
    }
}
