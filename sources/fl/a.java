package fl;

import fl.c;
import fl.e;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
import kotlinx.serialization.SerializationException;
/* compiled from: AbstractDecoder.kt */
/* loaded from: classes5.dex */
public abstract class a implements e, c {
    @Override // fl.c
    public final float A(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return r();
    }

    @Override // fl.c
    public e B(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return C(descriptor.h(i10));
    }

    @Override // fl.e
    public e C(el.f descriptor) {
        r.g(descriptor, "descriptor");
        return this;
    }

    @Override // fl.c
    public final <T> T D(el.f descriptor, int i10, cl.b<T> deserializer, T t10) {
        r.g(descriptor, "descriptor");
        r.g(deserializer, "deserializer");
        if (!deserializer.getDescriptor().b() && !z()) {
            return (T) h();
        }
        return (T) I(deserializer, t10);
    }

    @Override // fl.e
    public abstract byte F();

    @Override // fl.c
    public <T> T G(el.f descriptor, int i10, cl.b<T> deserializer, T t10) {
        r.g(descriptor, "descriptor");
        r.g(deserializer, "deserializer");
        return (T) I(deserializer, t10);
    }

    @Override // fl.c
    public final long H(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return j();
    }

    public <T> T I(cl.b<T> deserializer, T t10) {
        r.g(deserializer, "deserializer");
        return (T) o(deserializer);
    }

    public Object J() {
        throw new SerializationException(g0.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // fl.c
    public void b(el.f descriptor) {
        r.g(descriptor, "descriptor");
    }

    @Override // fl.e
    public c c(el.f descriptor) {
        r.g(descriptor, "descriptor");
        return this;
    }

    @Override // fl.e
    public int e(el.f enumDescriptor) {
        r.g(enumDescriptor, "enumDescriptor");
        Object J = J();
        r.e(J, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) J).intValue();
    }

    @Override // fl.e
    public abstract int g();

    @Override // fl.e
    public Void h() {
        return null;
    }

    @Override // fl.c
    public int i(el.f fVar) {
        return c.a.a(this, fVar);
    }

    @Override // fl.e
    public abstract long j();

    @Override // fl.c
    public final String k(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return x();
    }

    @Override // fl.c
    public final byte l(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return F();
    }

    @Override // fl.c
    public final boolean m(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return v();
    }

    @Override // fl.c
    public boolean n() {
        return c.a.b(this);
    }

    @Override // fl.e
    public <T> T o(cl.b<T> bVar) {
        return (T) e.a.a(this, bVar);
    }

    @Override // fl.e
    public abstract short p();

    @Override // fl.c
    public final char q(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return w();
    }

    @Override // fl.e
    public float r() {
        Object J = J();
        r.e(J, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) J).floatValue();
    }

    @Override // fl.c
    public final short s(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return p();
    }

    @Override // fl.c
    public final double t(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return u();
    }

    @Override // fl.e
    public double u() {
        Object J = J();
        r.e(J, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) J).doubleValue();
    }

    @Override // fl.e
    public boolean v() {
        Object J = J();
        r.e(J, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) J).booleanValue();
    }

    @Override // fl.e
    public char w() {
        Object J = J();
        r.e(J, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) J).charValue();
    }

    @Override // fl.e
    public String x() {
        Object J = J();
        r.e(J, "null cannot be cast to non-null type kotlin.String");
        return (String) J;
    }

    @Override // fl.c
    public final int y(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return g();
    }

    @Override // fl.e
    public boolean z() {
        return true;
    }
}
