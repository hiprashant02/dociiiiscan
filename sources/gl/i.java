package gl;

import el.e;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class i implements cl.c<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final i f43886a = new i();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43887b = new w1("kotlin.Boolean", e.a.f42146a);

    private i() {
    }

    @Override // cl.b
    /* renamed from: a */
    public Boolean deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return Boolean.valueOf(decoder.v());
    }

    public void b(fl.f encoder, boolean z10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.r(z10);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43887b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((Boolean) obj).booleanValue());
    }
}
