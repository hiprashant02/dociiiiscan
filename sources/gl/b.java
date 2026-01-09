package gl;

import fl.c;
import kotlinx.serialization.SerializationException;
/* compiled from: AbstractPolymorphicSerializer.kt */
/* loaded from: classes5.dex */
public abstract class b<T> implements cl.c<T> {
    /* JADX INFO: Access modifiers changed from: private */
    public final T b(fl.c cVar) {
        return (T) c.a.c(cVar, getDescriptor(), 1, cl.f.a(this, cVar, cVar.k(getDescriptor(), 0)), null, 8, null);
    }

    public cl.b<? extends T> c(fl.c decoder, String str) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return decoder.a().d(e(), str);
    }

    public cl.i<T> d(fl.f encoder, T value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        return encoder.a().e(e(), value);
    }

    @Override // cl.b
    public final T deserialize(fl.e decoder) {
        T t10;
        kotlin.jvm.internal.r.g(decoder, "decoder");
        el.f descriptor = getDescriptor();
        fl.c c10 = decoder.c(descriptor);
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        if (c10.n()) {
            t10 = (T) b(c10);
        } else {
            t10 = null;
            while (true) {
                int E = c10.E(getDescriptor());
                if (E != -1) {
                    if (E != 0) {
                        if (E != 1) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Invalid index in polymorphic deserialization of ");
                            String str = (String) f0Var.f48048a;
                            if (str == null) {
                                str = "unknown class";
                            }
                            sb2.append(str);
                            sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                            sb2.append(E);
                            throw new SerializationException(sb2.toString());
                        }
                        T t11 = f0Var.f48048a;
                        if (t11 != null) {
                            f0Var.f48048a = t11;
                            t10 = (T) c.a.c(c10, getDescriptor(), E, cl.f.a(this, c10, (String) t11), null, 8, null);
                        } else {
                            throw new IllegalArgumentException("Cannot read polymorphic value before its type token".toString());
                        }
                    } else {
                        f0Var.f48048a = (T) c10.k(getDescriptor(), E);
                    }
                } else if (t10 != null) {
                    kotlin.jvm.internal.r.e(t10, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer.deserialize$lambda$3");
                } else {
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) f0Var.f48048a)).toString());
                }
            }
        }
        c10.b(descriptor);
        return t10;
    }

    public abstract pk.c<T> e();

    @Override // cl.i
    public final void serialize(fl.f encoder, T value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        cl.i<? super T> b10 = cl.f.b(this, encoder, value);
        el.f descriptor = getDescriptor();
        fl.d c10 = encoder.c(descriptor);
        c10.l(getDescriptor(), 0, b10.getDescriptor().i());
        el.f descriptor2 = getDescriptor();
        kotlin.jvm.internal.r.e(b10, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        c10.z(descriptor2, 1, b10, value);
        c10.b(descriptor);
    }
}
