package fl;

import cl.i;
import fl.d;
import fl.f;
import gl.h1;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
import kotlinx.serialization.SerializationException;
/* compiled from: AbstractEncoder.kt */
/* loaded from: classes5.dex */
public abstract class b implements f, d {
    @Override // fl.f
    public <T> void B(i<? super T> iVar, T t10) {
        f.a.d(this, iVar, t10);
    }

    @Override // fl.f
    public abstract void C(int i10);

    @Override // fl.f
    public d D(el.f fVar, int i10) {
        return f.a.a(this, fVar, i10);
    }

    @Override // fl.d
    public final void E(el.f descriptor, int i10, double d10) {
        r.g(descriptor, "descriptor");
        if (H(descriptor, i10)) {
            g(d10);
        }
    }

    @Override // fl.d
    public final void F(el.f descriptor, int i10, long j10) {
        r.g(descriptor, "descriptor");
        if (H(descriptor, i10)) {
            o(j10);
        }
    }

    @Override // fl.f
    public void G(String value) {
        r.g(value, "value");
        J(value);
    }

    public boolean H(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        return true;
    }

    public <T> void I(i<? super T> iVar, T t10) {
        f.a.c(this, iVar, t10);
    }

    public void J(Object value) {
        r.g(value, "value");
        throw new SerializationException("Non-serializable " + g0.b(value.getClass()) + " is not supported by " + g0.b(getClass()) + " encoder");
    }

    @Override // fl.d
    public void b(el.f descriptor) {
        r.g(descriptor, "descriptor");
    }

    @Override // fl.f
    public d c(el.f descriptor) {
        r.g(descriptor, "descriptor");
        return this;
    }

    @Override // fl.d
    public final void e(el.f descriptor, int i10, float f10) {
        r.g(descriptor, "descriptor");
        if (H(descriptor, i10)) {
            u(f10);
        }
    }

    @Override // fl.d
    public final void f(el.f descriptor, int i10, boolean z10) {
        r.g(descriptor, "descriptor");
        if (H(descriptor, i10)) {
            r(z10);
        }
    }

    @Override // fl.f
    public void g(double d10) {
        J(Double.valueOf(d10));
    }

    @Override // fl.f
    public abstract void h(byte b10);

    @Override // fl.d
    public final void i(el.f descriptor, int i10, int i11) {
        r.g(descriptor, "descriptor");
        if (H(descriptor, i10)) {
            C(i11);
        }
    }

    @Override // fl.d
    public final void j(el.f descriptor, int i10, byte b10) {
        r.g(descriptor, "descriptor");
        if (H(descriptor, i10)) {
            h(b10);
        }
    }

    @Override // fl.d
    public <T> void k(el.f descriptor, int i10, i<? super T> serializer, T t10) {
        r.g(descriptor, "descriptor");
        r.g(serializer, "serializer");
        if (H(descriptor, i10)) {
            I(serializer, t10);
        }
    }

    @Override // fl.d
    public final void l(el.f descriptor, int i10, String value) {
        r.g(descriptor, "descriptor");
        r.g(value, "value");
        if (H(descriptor, i10)) {
            G(value);
        }
    }

    @Override // fl.d
    public boolean m(el.f fVar, int i10) {
        return d.a.a(this, fVar, i10);
    }

    @Override // fl.d
    public final void n(el.f descriptor, int i10, char c10) {
        r.g(descriptor, "descriptor");
        if (H(descriptor, i10)) {
            v(c10);
        }
    }

    @Override // fl.f
    public abstract void o(long j10);

    @Override // fl.f
    public void p() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // fl.f
    public abstract void q(short s10);

    @Override // fl.f
    public void r(boolean z10) {
        J(Boolean.valueOf(z10));
    }

    @Override // fl.d
    public final void s(el.f descriptor, int i10, short s10) {
        r.g(descriptor, "descriptor");
        if (H(descriptor, i10)) {
            q(s10);
        }
    }

    @Override // fl.d
    public final f t(el.f descriptor, int i10) {
        r.g(descriptor, "descriptor");
        if (H(descriptor, i10)) {
            return y(descriptor.h(i10));
        }
        return h1.f43883a;
    }

    @Override // fl.f
    public void u(float f10) {
        J(Float.valueOf(f10));
    }

    @Override // fl.f
    public void v(char c10) {
        J(Character.valueOf(c10));
    }

    @Override // fl.f
    public void w(el.f enumDescriptor, int i10) {
        r.g(enumDescriptor, "enumDescriptor");
        J(Integer.valueOf(i10));
    }

    @Override // fl.f
    public void x() {
        f.a.b(this);
    }

    @Override // fl.f
    public f y(el.f descriptor) {
        r.g(descriptor, "descriptor");
        return this;
    }

    @Override // fl.d
    public <T> void z(el.f descriptor, int i10, i<? super T> serializer, T t10) {
        r.g(descriptor, "descriptor");
        r.g(serializer, "serializer");
        if (H(descriptor, i10)) {
            B(serializer, t10);
        }
    }
}
