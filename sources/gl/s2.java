package gl;
/* compiled from: ValueClasses.kt */
/* loaded from: classes5.dex */
public final class s2 implements cl.c<xj.z> {

    /* renamed from: a  reason: collision with root package name */
    public static final s2 f43961a = new s2();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43962b = o0.a("kotlin.ULong", dl.a.z(kotlin.jvm.internal.t.f48071a));

    private s2() {
    }

    public long a(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return xj.z.b(decoder.C(getDescriptor()).j());
    }

    public void b(fl.f encoder, long j10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.y(getDescriptor()).o(j10);
    }

    @Override // cl.b
    public /* bridge */ /* synthetic */ Object deserialize(fl.e eVar) {
        return xj.z.a(a(eVar));
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43962b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((xj.z) obj).f());
    }
}
