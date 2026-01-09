package gl;

import el.e;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class b1 implements cl.c<Long> {

    /* renamed from: a  reason: collision with root package name */
    public static final b1 f43830a = new b1();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43831b = new w1("kotlin.Long", e.g.f42152a);

    private b1() {
    }

    @Override // cl.b
    /* renamed from: a */
    public Long deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return Long.valueOf(decoder.j());
    }

    public void b(fl.f encoder, long j10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.o(j10);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43831b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((Number) obj).longValue());
    }
}
