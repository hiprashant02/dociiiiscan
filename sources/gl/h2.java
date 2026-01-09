package gl;

import fl.f;
import java.util.ArrayList;
import kotlinx.serialization.SerializationException;
/* compiled from: Tagged.kt */
/* loaded from: classes5.dex */
public abstract class h2<Tag> implements fl.f, fl.d {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Tag> f43885a = new ArrayList<>();

    private final boolean H(el.f fVar, int i10) {
        Z(X(fVar, i10));
        return true;
    }

    @Override // fl.f
    public abstract <T> void B(cl.i<? super T> iVar, T t10);

    @Override // fl.f
    public final void C(int i10) {
        Q(Y(), i10);
    }

    @Override // fl.f
    public fl.d D(el.f fVar, int i10) {
        return f.a.a(this, fVar, i10);
    }

    @Override // fl.d
    public final void E(el.f descriptor, int i10, double d10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        M(X(descriptor, i10), d10);
    }

    @Override // fl.d
    public final void F(el.f descriptor, int i10, long j10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        R(X(descriptor, i10), j10);
    }

    @Override // fl.f
    public final void G(String value) {
        kotlin.jvm.internal.r.g(value, "value");
        T(Y(), value);
    }

    public <T> void I(cl.i<? super T> iVar, T t10) {
        f.a.c(this, iVar, t10);
    }

    protected abstract void J(Tag tag, boolean z10);

    protected abstract void K(Tag tag, byte b10);

    protected abstract void L(Tag tag, char c10);

    protected abstract void M(Tag tag, double d10);

    protected abstract void N(Tag tag, el.f fVar, int i10);

    protected abstract void O(Tag tag, float f10);

    /* JADX INFO: Access modifiers changed from: protected */
    public fl.f P(Tag tag, el.f inlineDescriptor) {
        kotlin.jvm.internal.r.g(inlineDescriptor, "inlineDescriptor");
        Z(tag);
        return this;
    }

    protected abstract void Q(Tag tag, int i10);

    protected abstract void R(Tag tag, long j10);

    protected abstract void S(Tag tag, short s10);

    protected abstract void T(Tag tag, String str);

    protected abstract void U(el.f fVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public final Tag V() {
        Object T;
        T = yj.z.T(this.f43885a);
        return (Tag) T;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Tag W() {
        Object U;
        U = yj.z.U(this.f43885a);
        return (Tag) U;
    }

    protected abstract Tag X(el.f fVar, int i10);

    protected final Tag Y() {
        int l10;
        if (!this.f43885a.isEmpty()) {
            ArrayList<Tag> arrayList = this.f43885a;
            l10 = yj.r.l(arrayList);
            return arrayList.remove(l10);
        }
        throw new SerializationException("No tag in stack for requested element");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Z(Tag tag) {
        this.f43885a.add(tag);
    }

    @Override // fl.d
    public final void b(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        if (!this.f43885a.isEmpty()) {
            Y();
        }
        U(descriptor);
    }

    @Override // fl.d
    public final void e(el.f descriptor, int i10, float f10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        O(X(descriptor, i10), f10);
    }

    @Override // fl.d
    public final void f(el.f descriptor, int i10, boolean z10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        J(X(descriptor, i10), z10);
    }

    @Override // fl.f
    public final void g(double d10) {
        M(Y(), d10);
    }

    @Override // fl.f
    public final void h(byte b10) {
        K(Y(), b10);
    }

    @Override // fl.d
    public final void i(el.f descriptor, int i10, int i11) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        Q(X(descriptor, i10), i11);
    }

    @Override // fl.d
    public final void j(el.f descriptor, int i10, byte b10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        K(X(descriptor, i10), b10);
    }

    @Override // fl.d
    public <T> void k(el.f descriptor, int i10, cl.i<? super T> serializer, T t10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(serializer, "serializer");
        if (H(descriptor, i10)) {
            I(serializer, t10);
        }
    }

    @Override // fl.d
    public final void l(el.f descriptor, int i10, String value) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(value, "value");
        T(X(descriptor, i10), value);
    }

    @Override // fl.d
    public final void n(el.f descriptor, int i10, char c10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        L(X(descriptor, i10), c10);
    }

    @Override // fl.f
    public final void o(long j10) {
        R(Y(), j10);
    }

    @Override // fl.f
    public final void q(short s10) {
        S(Y(), s10);
    }

    @Override // fl.f
    public final void r(boolean z10) {
        J(Y(), z10);
    }

    @Override // fl.d
    public final void s(el.f descriptor, int i10, short s10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        S(X(descriptor, i10), s10);
    }

    @Override // fl.d
    public final fl.f t(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return P(X(descriptor, i10), descriptor.h(i10));
    }

    @Override // fl.f
    public final void u(float f10) {
        O(Y(), f10);
    }

    @Override // fl.f
    public final void v(char c10) {
        L(Y(), c10);
    }

    @Override // fl.f
    public final void w(el.f enumDescriptor, int i10) {
        kotlin.jvm.internal.r.g(enumDescriptor, "enumDescriptor");
        N(Y(), enumDescriptor, i10);
    }

    @Override // fl.f
    public final fl.f y(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return P(Y(), descriptor);
    }

    @Override // fl.d
    public <T> void z(el.f descriptor, int i10, cl.i<? super T> serializer, T t10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(serializer, "serializer");
        if (H(descriptor, i10)) {
            B(serializer, t10);
        }
    }
}
