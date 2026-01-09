package gl;
/* compiled from: ValueClasses.kt */
/* loaded from: classes5.dex */
public final class v2 implements cl.c<xj.c0> {

    /* renamed from: a  reason: collision with root package name */
    public static final v2 f43974a = new v2();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43975b = o0.a("kotlin.UShort", dl.a.A(kotlin.jvm.internal.i0.f48059a));

    private v2() {
    }

    public short a(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return xj.c0.b(decoder.C(getDescriptor()).p());
    }

    public void b(fl.f encoder, short s10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.y(getDescriptor()).q(s10);
    }

    @Override // cl.b
    public /* bridge */ /* synthetic */ Object deserialize(fl.e eVar) {
        return xj.c0.a(a(eVar));
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43975b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((xj.c0) obj).f());
    }
}
