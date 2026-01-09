package gl;

import el.e;
/* compiled from: BuiltInSerializers.kt */
/* loaded from: classes5.dex */
public final class b0 implements cl.c<rk.a> {

    /* renamed from: a  reason: collision with root package name */
    public static final b0 f43828a = new b0();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43829b = new w1("kotlin.time.Duration", e.i.f42154a);

    private b0() {
    }

    public long a(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return rk.a.f51954b.c(decoder.x());
    }

    public void b(fl.f encoder, long j10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.G(rk.a.C(j10));
    }

    @Override // cl.b
    public /* bridge */ /* synthetic */ Object deserialize(fl.e eVar) {
        return rk.a.e(a(eVar));
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43829b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((rk.a) obj).G());
    }
}
