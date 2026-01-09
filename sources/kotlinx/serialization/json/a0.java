package kotlinx.serialization.json;

import hl.v0;
/* compiled from: JsonTransformingSerializer.kt */
/* loaded from: classes5.dex */
public abstract class a0<T> implements cl.c<T> {
    private final cl.c<T> tSerializer;

    public a0(cl.c<T> tSerializer) {
        kotlin.jvm.internal.r.g(tSerializer, "tSerializer");
        this.tSerializer = tSerializer;
    }

    @Override // cl.b
    public final T deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        g d10 = l.d(decoder);
        return (T) d10.d().d(this.tSerializer, transformDeserialize(d10.f()));
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    @Override // cl.i
    public final void serialize(fl.f encoder, T value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        m e10 = l.e(encoder);
        e10.A(transformSerialize(v0.c(e10.d(), value, this.tSerializer)));
    }

    protected h transformDeserialize(h element) {
        kotlin.jvm.internal.r.g(element, "element");
        return element;
    }

    protected h transformSerialize(h element) {
        kotlin.jvm.internal.r.g(element, "element");
        return element;
    }
}
