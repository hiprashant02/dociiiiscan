package gl;
/* compiled from: ValueClasses.kt */
/* loaded from: classes5.dex */
public final class m2 implements cl.c<xj.v> {

    /* renamed from: a  reason: collision with root package name */
    public static final m2 f43917a = new m2();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43918b = o0.a("kotlin.UByte", dl.a.u(kotlin.jvm.internal.d.f48043a));

    private m2() {
    }

    public byte a(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return xj.v.b(decoder.C(getDescriptor()).F());
    }

    public void b(fl.f encoder, byte b10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.y(getDescriptor()).h(b10);
    }

    @Override // cl.b
    public /* bridge */ /* synthetic */ Object deserialize(fl.e eVar) {
        return xj.v.a(a(eVar));
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43918b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((xj.v) obj).f());
    }
}
