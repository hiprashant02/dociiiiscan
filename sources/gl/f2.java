package gl;

import el.e;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class f2 implements cl.c<String> {

    /* renamed from: a  reason: collision with root package name */
    public static final f2 f43867a = new f2();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43868b = new w1("kotlin.String", e.i.f42154a);

    private f2() {
    }

    @Override // cl.b
    /* renamed from: a */
    public String deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return decoder.x();
    }

    @Override // cl.i
    /* renamed from: b */
    public void serialize(fl.f encoder, String value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        encoder.G(value);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43868b;
    }
}
