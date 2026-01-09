package gl;

import el.e;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class r implements cl.c<Character> {

    /* renamed from: a  reason: collision with root package name */
    public static final r f43952a = new r();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f43953b = new w1("kotlin.Char", e.c.f42148a);

    private r() {
    }

    @Override // cl.b
    /* renamed from: a */
    public Character deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return Character.valueOf(decoder.w());
    }

    public void b(fl.f encoder, char c10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        encoder.v(c10);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f43953b;
    }

    @Override // cl.i
    public /* bridge */ /* synthetic */ void serialize(fl.f fVar, Object obj) {
        b(fVar, ((Character) obj).charValue());
    }
}
