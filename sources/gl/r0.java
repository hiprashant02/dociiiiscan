package gl;

import el.e;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class r0 implements cl.c<Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final r0 f43954a = new r0();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43955b = new w1("kotlin.Int", e.f.f42151a);

    private r0() {
    }

    @Override // cl.b
    /* renamed from: a */
    public Integer deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return Integer.valueOf(decoder.g());
    }

    public void b(fl.f encoder, int i10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.C(i10);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43955b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((Number) obj).intValue());
    }
}
