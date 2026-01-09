package hl;

import el.j;
import el.k;
import il.e;
import java.util.List;
/* compiled from: PolymorphismValidator.kt */
/* loaded from: classes5.dex */
public final class o0 implements il.e {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f44611a;

    /* renamed from: b  reason: collision with root package name */
    private final String f44612b;

    public o0(boolean z10, String discriminator) {
        kotlin.jvm.internal.r.g(discriminator, "discriminator");
        this.f44611a = z10;
        this.f44612b = discriminator;
    }

    private final void f(el.f fVar, pk.c<?> cVar) {
        int e10 = fVar.e();
        for (int i10 = 0; i10 < e10; i10++) {
            String f10 = fVar.f(i10);
            if (kotlin.jvm.internal.r.b(f10, this.f44612b)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + cVar + " has property '" + f10 + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    private final void g(el.f fVar, pk.c<?> cVar) {
        el.j d10 = fVar.d();
        if (!(d10 instanceof el.d) && !kotlin.jvm.internal.r.b(d10, j.a.f42176a)) {
            if (this.f44611a) {
                return;
            }
            if (!kotlin.jvm.internal.r.b(d10, k.b.f42179a) && !kotlin.jvm.internal.r.b(d10, k.c.f42180a) && !(d10 instanceof el.e) && !(d10 instanceof j.b)) {
                return;
            }
            throw new IllegalArgumentException("Serializer for " + cVar.e() + " of kind " + d10 + " cannot be serialized polymorphically with class discriminator.");
        }
        throw new IllegalArgumentException("Serializer for " + cVar.e() + " can't be registered as a subclass for polymorphic serialization because its kind " + d10 + " is not concrete. To work with multiple hierarchies, register it as a base class.");
    }

    @Override // il.e
    public <T> void a(pk.c<T> cVar, cl.c<T> cVar2) {
        e.a.a(this, cVar, cVar2);
    }

    @Override // il.e
    public <T> void b(pk.c<T> kClass, jk.l<? super List<? extends cl.c<?>>, ? extends cl.c<?>> provider) {
        kotlin.jvm.internal.r.g(kClass, "kClass");
        kotlin.jvm.internal.r.g(provider, "provider");
    }

    @Override // il.e
    public <Base> void c(pk.c<Base> baseClass, jk.l<? super String, ? extends cl.b<? extends Base>> defaultDeserializerProvider) {
        kotlin.jvm.internal.r.g(baseClass, "baseClass");
        kotlin.jvm.internal.r.g(defaultDeserializerProvider, "defaultDeserializerProvider");
    }

    @Override // il.e
    public <Base, Sub extends Base> void d(pk.c<Base> baseClass, pk.c<Sub> actualClass, cl.c<Sub> actualSerializer) {
        kotlin.jvm.internal.r.g(baseClass, "baseClass");
        kotlin.jvm.internal.r.g(actualClass, "actualClass");
        kotlin.jvm.internal.r.g(actualSerializer, "actualSerializer");
        el.f descriptor = actualSerializer.getDescriptor();
        g(descriptor, actualClass);
        if (!this.f44611a) {
            f(descriptor, actualClass);
        }
    }

    @Override // il.e
    public <Base> void e(pk.c<Base> baseClass, jk.l<? super Base, ? extends cl.i<? super Base>> defaultSerializerProvider) {
        kotlin.jvm.internal.r.g(baseClass, "baseClass");
        kotlin.jvm.internal.r.g(defaultSerializerProvider, "defaultSerializerProvider");
    }
}
