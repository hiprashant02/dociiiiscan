package kotlinx.serialization.json;

import el.e;
import kotlin.jvm.internal.g0;
import kotlin.text.e0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JsonElementSerializers.kt */
/* loaded from: classes5.dex */
public final class q implements cl.c<p> {

    /* renamed from: a  reason: collision with root package name */
    public static final q f48185a = new q();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f48186b = el.i.a("kotlinx.serialization.json.JsonLiteral", e.i.f42154a);

    private q() {
    }

    @Override // cl.b
    /* renamed from: a */
    public p deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        h f10 = l.d(decoder).f();
        if (f10 instanceof p) {
            return (p) f10;
        }
        throw hl.y.f(-1, "Unexpected JSON element, expected JsonLiteral, had " + g0.b(f10.getClass()), f10.toString());
    }

    @Override // cl.i
    /* renamed from: b */
    public void serialize(fl.f encoder, p value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        l.h(encoder);
        if (value.b()) {
            encoder.G(value.a());
            return;
        }
        Long n10 = j.n(value);
        if (n10 != null) {
            encoder.o(n10.longValue());
            return;
        }
        xj.z h10 = e0.h(value.a());
        if (h10 != null) {
            encoder.y(dl.a.F(xj.z.f54880b).getDescriptor()).o(h10.f());
            return;
        }
        Double h11 = j.h(value);
        if (h11 != null) {
            encoder.g(h11.doubleValue());
            return;
        }
        Boolean e10 = j.e(value);
        if (e10 != null) {
            encoder.r(e10.booleanValue());
        } else {
            encoder.G(value.a());
        }
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f48186b;
    }
}
