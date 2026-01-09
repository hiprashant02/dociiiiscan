package kotlinx.serialization.json;

import el.e;
import kotlin.jvm.internal.g0;
/* compiled from: JsonElementSerializers.kt */
/* loaded from: classes5.dex */
public final class y implements cl.c<x> {

    /* renamed from: a  reason: collision with root package name */
    public static final y f48203a = new y();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f48204b = el.i.d("kotlinx.serialization.json.JsonPrimitive", e.i.f42154a, new el.f[0], null, 8, null);

    private y() {
    }

    @Override // cl.b
    /* renamed from: a */
    public x deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        h f10 = l.d(decoder).f();
        if (f10 instanceof x) {
            return (x) f10;
        }
        throw hl.y.f(-1, "Unexpected JSON element, expected JsonPrimitive, had " + g0.b(f10.getClass()), f10.toString());
    }

    @Override // cl.i
    /* renamed from: b */
    public void serialize(fl.f encoder, x value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        l.h(encoder);
        if (value instanceof s) {
            encoder.B(t.f48191a, s.f48187c);
        } else {
            encoder.B(q.f48185a, (p) value);
        }
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f48204b;
    }
}
