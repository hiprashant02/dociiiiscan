package kotlinx.serialization.json;

import el.j;
import kotlinx.serialization.json.internal.JsonDecodingException;
/* compiled from: JsonElementSerializers.kt */
/* loaded from: classes5.dex */
public final class t implements cl.c<s> {

    /* renamed from: a  reason: collision with root package name */
    public static final t f48191a = new t();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f48192b = el.i.d("kotlinx.serialization.json.JsonNull", j.b.f42177a, new el.f[0], null, 8, null);

    private t() {
    }

    @Override // cl.b
    /* renamed from: a */
    public s deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        l.g(decoder);
        if (!decoder.z()) {
            decoder.h();
            return s.f48187c;
        }
        throw new JsonDecodingException("Expected 'null' literal");
    }

    @Override // cl.i
    /* renamed from: b */
    public void serialize(fl.f encoder, s value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        l.h(encoder);
        encoder.p();
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f48192b;
    }
}
