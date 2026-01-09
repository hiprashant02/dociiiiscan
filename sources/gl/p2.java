package gl;
/* compiled from: ValueClasses.kt */
/* loaded from: classes5.dex */
public final class p2 implements cl.c<xj.x> {

    /* renamed from: a  reason: collision with root package name */
    public static final p2 f43930a = new p2();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43931b = o0.a("kotlin.UInt", dl.a.y(kotlin.jvm.internal.q.f48070a));

    private p2() {
    }

    public int a(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return xj.x.b(decoder.C(getDescriptor()).g());
    }

    public void b(fl.f encoder, int i10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.y(getDescriptor()).C(i10);
    }

    @Override // cl.b
    public /* bridge */ /* synthetic */ Object deserialize(fl.e eVar) {
        return xj.x.a(a(eVar));
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43931b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((xj.x) obj).f());
    }
}
