package gl;

import el.e;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class a0 implements cl.c<Double> {

    /* renamed from: a  reason: collision with root package name */
    public static final a0 f43825a = new a0();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43826b = new w1("kotlin.Double", e.d.f42149a);

    private a0() {
    }

    @Override // cl.b
    /* renamed from: a */
    public Double deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return Double.valueOf(decoder.u());
    }

    public void b(fl.f encoder, double d10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.g(d10);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43826b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((Number) obj).doubleValue());
    }
}
