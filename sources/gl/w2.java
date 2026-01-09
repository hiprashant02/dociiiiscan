package gl;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class w2 implements cl.c<xj.e0> {

    /* renamed from: b  reason: collision with root package name */
    public static final w2 f43980b = new w2();

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ j1<xj.e0> f43981a = new j1<>("kotlin.Unit", xj.e0.f54843a);

    private w2() {
    }

    public void a(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        this.f43981a.deserialize(decoder);
    }

    @Override // cl.i
    /* renamed from: b */
    public void serialize(fl.f encoder, xj.e0 value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        this.f43981a.serialize(encoder, value);
    }

    @Override // cl.b
    public /* bridge */ /* synthetic */ Object deserialize(fl.e eVar) {
        a(eVar);
        return xj.e0.f54843a;
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43981a.getDescriptor();
    }
}
