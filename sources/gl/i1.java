package gl;
/* compiled from: NullableSerializer.kt */
/* loaded from: classes5.dex */
public final class i1<T> implements cl.c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final cl.c<T> f43888a;

    /* renamed from: b  reason: collision with root package name */
    private final el.f f43889b;

    public i1(cl.c<T> serializer) {
        kotlin.jvm.internal.r.g(serializer, "serializer");
        this.f43888a = serializer;
        this.f43889b = new z1(serializer.getDescriptor());
    }

    @Override // cl.b
    public T deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        if (decoder.z()) {
            return (T) decoder.o(this.f43888a);
        }
        return (T) decoder.h();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kotlin.jvm.internal.r.b(kotlin.jvm.internal.g0.b(i1.class), kotlin.jvm.internal.g0.b(obj.getClass())) && kotlin.jvm.internal.r.b(this.f43888a, ((i1) obj).f43888a)) {
            return true;
        }
        return false;
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43889b;
    }

    public int hashCode() {
        return this.f43888a.hashCode();
    }

    @Override // cl.i
    public void serialize(fl.f encoder, T t10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        if (t10 != null) {
            encoder.x();
            encoder.B(this.f43888a, t10);
            return;
        }
        encoder.p();
    }
}
