package gl;

import el.e;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class l implements cl.c<Byte> {

    /* renamed from: a  reason: collision with root package name */
    public static final l f43911a = new l();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43912b = new w1("kotlin.Byte", e.b.f42147a);

    private l() {
    }

    @Override // cl.b
    /* renamed from: a */
    public Byte deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return Byte.valueOf(decoder.F());
    }

    public void b(fl.f encoder, byte b10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.h(b10);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43912b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((Number) obj).byteValue());
    }
}
