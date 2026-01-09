package cl;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
/* compiled from: PolymorphicSerializer.kt */
/* loaded from: classes5.dex */
public final class f {
    public static final <T> b<? extends T> a(gl.b<T> bVar, fl.c decoder, String str) {
        r.g(bVar, "<this>");
        r.g(decoder, "decoder");
        b<? extends T> c10 = bVar.c(decoder, str);
        if (c10 != null) {
            return c10;
        }
        gl.c.a(str, bVar.e());
        throw new KotlinNothingValueException();
    }

    public static final <T> i<T> b(gl.b<T> bVar, fl.f encoder, T value) {
        r.g(bVar, "<this>");
        r.g(encoder, "encoder");
        r.g(value, "value");
        i<T> d10 = bVar.d(encoder, value);
        if (d10 != null) {
            return d10;
        }
        gl.c.b(g0.b(value.getClass()), bVar.e());
        throw new KotlinNothingValueException();
    }
}
