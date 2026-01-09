package gl;

import fl.c;
import java.util.ArrayList;
/*  JADX ERROR: JadxRuntimeException in pass: ClassModifier
    jadx.core.utils.exceptions.JadxRuntimeException: Not class type: T
    	at jadx.core.dex.info.ClassInfo.checkClassType(ClassInfo.java:53)
    	at jadx.core.dex.info.ClassInfo.fromType(ClassInfo.java:31)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticFields(ClassModifier.java:83)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:61)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:55)
    */
/* compiled from: Tagged.kt */
/* loaded from: classes5.dex */
public abstract class g2<Tag> implements fl.e, fl.c {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Tag> f43872a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f43873b;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Tagged.kt */
    /* loaded from: classes5.dex */
    static final class a<T> extends kotlin.jvm.internal.s implements jk.a<T> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ g2<Tag> f43874e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ cl.b<T> f43875f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ T f43876g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g2<Tag> g2Var, cl.b<T> bVar, T t10) {
            super(0);
            this.f43874e = g2Var;
            this.f43875f = bVar;
            this.f43876g = t10;
        }

        @Override // jk.a
        public final T invoke() {
            if (this.f43874e.z()) {
                return (T) this.f43874e.I(this.f43875f, this.f43876g);
            }
            return (T) this.f43874e.h();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Tagged.kt */
    /* loaded from: classes5.dex */
    static final class b<T> extends kotlin.jvm.internal.s implements jk.a<T> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ g2<Tag> f43877e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ cl.b<T> f43878f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ T f43879g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g2<Tag> g2Var, cl.b<T> bVar, T t10) {
            super(0);
            this.f43877e = g2Var;
            this.f43878f = bVar;
            this.f43879g = t10;
        }

        @Override // jk.a
        public final T invoke() {
            return (T) this.f43877e.I(this.f43878f, this.f43879g);
        }
    }

    public g2() {
    }

    private final <E> E Y(Tag tag, jk.a<? extends E> aVar) {
        X(tag);
        E invoke = aVar.invoke();
        if (!this.f43873b) {
            W();
        }
        this.f43873b = false;
        return invoke;
    }

    @Override // fl.c
    public final float A(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return O(V(descriptor, i10));
    }

    @Override // fl.c
    public final fl.e B(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return P(V(descriptor, i10), descriptor.h(i10));
    }

    @Override // fl.e
    public final fl.e C(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return P(W(), descriptor);
    }

    @Override // fl.c
    public final <T> T D(el.f descriptor, int i10, cl.b<T> deserializer, T t10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        return (T) Y(V(descriptor, i10), new a(this, deserializer, t10));
    }

    @Override // fl.e
    public final byte F() {
        return K(W());
    }

    @Override // fl.c
    public final <T> T G(el.f descriptor, int i10, cl.b<T> deserializer, T t10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        return (T) Y(V(descriptor, i10), new b(this, deserializer, t10));
    }

    @Override // fl.c
    public final long H(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return R(V(descriptor, i10));
    }

    protected <T> T I(cl.b<T> deserializer, T t10) {
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        return (T) o(deserializer);
    }

    protected abstract boolean J(Tag tag);

    protected abstract byte K(Tag tag);

    protected abstract char L(Tag tag);

    protected abstract double M(Tag tag);

    protected abstract int N(Tag tag, el.f fVar);

    protected abstract float O(Tag tag);

    /* JADX INFO: Access modifiers changed from: protected */
    public fl.e P(Tag tag, el.f inlineDescriptor) {
        kotlin.jvm.internal.r.g(inlineDescriptor, "inlineDescriptor");
        X(tag);
        return this;
    }

    protected abstract int Q(Tag tag);

    protected abstract long R(Tag tag);

    protected abstract short S(Tag tag);

    protected abstract String T(Tag tag);

    /* JADX INFO: Access modifiers changed from: protected */
    public final Tag U() {
        Object U;
        U = yj.z.U(this.f43872a);
        return (Tag) U;
    }

    protected abstract Tag V(el.f fVar, int i10);

    protected final Tag W() {
        int l10;
        ArrayList<Tag> arrayList = this.f43872a;
        l10 = yj.r.l(arrayList);
        Tag remove = arrayList.remove(l10);
        this.f43873b = true;
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void X(Tag tag) {
        this.f43872a.add(tag);
    }

    @Override // fl.e
    public final int e(el.f enumDescriptor) {
        kotlin.jvm.internal.r.g(enumDescriptor, "enumDescriptor");
        return N(W(), enumDescriptor);
    }

    @Override // fl.e
    public final int g() {
        return Q(W());
    }

    @Override // fl.e
    public final Void h() {
        return null;
    }

    @Override // fl.c
    public int i(el.f fVar) {
        return c.a.a(this, fVar);
    }

    @Override // fl.e
    public final long j() {
        return R(W());
    }

    @Override // fl.c
    public final String k(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return T(V(descriptor, i10));
    }

    @Override // fl.c
    public final byte l(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return K(V(descriptor, i10));
    }

    @Override // fl.c
    public final boolean m(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return J(V(descriptor, i10));
    }

    @Override // fl.c
    public boolean n() {
        return c.a.b(this);
    }

    @Override // fl.e
    public abstract <T> T o(cl.b<T> bVar);

    @Override // fl.e
    public final short p() {
        return S(W());
    }

    @Override // fl.c
    public final char q(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return L(V(descriptor, i10));
    }

    @Override // fl.e
    public final float r() {
        return O(W());
    }

    @Override // fl.c
    public final short s(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return S(V(descriptor, i10));
    }

    @Override // fl.c
    public final double t(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return M(V(descriptor, i10));
    }

    @Override // fl.e
    public final double u() {
        return M(W());
    }

    @Override // fl.e
    public final boolean v() {
        return J(W());
    }

    @Override // fl.e
    public final char w() {
        return L(W());
    }

    @Override // fl.e
    public final String x() {
        return T(W());
    }

    @Override // fl.c
    public final int y(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return Q(V(descriptor, i10));
    }

    @Override // fl.e
    public abstract boolean z();
}
