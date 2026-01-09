package gl;

import el.e;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class h0 implements cl.c<Float> {

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f43881a = new h0();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43882b = new w1("kotlin.Float", e.C0523e.f42150a);

    private h0() {
    }

    @Override // cl.b
    /* renamed from: a */
    public Float deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return Float.valueOf(decoder.r());
    }

    public void b(fl.f encoder, float f10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.u(f10);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43882b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((Number) obj).floatValue());
    }
}
