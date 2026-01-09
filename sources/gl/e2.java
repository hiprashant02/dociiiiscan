package gl;

import el.e;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class e2 implements cl.c<Short> {

    /* renamed from: a  reason: collision with root package name */
    public static final e2 f43862a = new e2();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43863b = new w1("kotlin.Short", e.h.f42153a);

    private e2() {
    }

    @Override // cl.b
    /* renamed from: a */
    public Short deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return Short.valueOf(decoder.p());
    }

    public void b(fl.f encoder, short s10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.q(s10);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43863b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((Number) obj).shortValue());
    }
}
