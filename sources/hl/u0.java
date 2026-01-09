package hl;

import kotlin.NoWhenBranchMatchedException;
/* compiled from: TreeJsonDecoder.kt */
/* loaded from: classes5.dex */
public final class u0 {
    public static final <T> T a(kotlinx.serialization.json.a aVar, kotlinx.serialization.json.h element, cl.b<T> deserializer) {
        boolean b10;
        fl.e b0Var;
        kotlin.jvm.internal.r.g(aVar, "<this>");
        kotlin.jvm.internal.r.g(element, "element");
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        if (element instanceof kotlinx.serialization.json.u) {
            b0Var = new f0(aVar, (kotlinx.serialization.json.u) element, null, null, 12, null);
        } else if (element instanceof kotlinx.serialization.json.b) {
            b0Var = new h0(aVar, (kotlinx.serialization.json.b) element);
        } else {
            if (element instanceof kotlinx.serialization.json.p) {
                b10 = true;
            } else {
                b10 = kotlin.jvm.internal.r.b(element, kotlinx.serialization.json.s.f48187c);
            }
            if (b10) {
                b0Var = new b0(aVar, (kotlinx.serialization.json.x) element);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return (T) b0Var.o(deserializer);
    }

    public static final <T> T b(kotlinx.serialization.json.a aVar, String discriminator, kotlinx.serialization.json.u element, cl.b<T> deserializer) {
        kotlin.jvm.internal.r.g(aVar, "<this>");
        kotlin.jvm.internal.r.g(discriminator, "discriminator");
        kotlin.jvm.internal.r.g(element, "element");
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        return (T) new f0(aVar, element, discriminator, deserializer.getDescriptor()).o(deserializer);
    }
}
