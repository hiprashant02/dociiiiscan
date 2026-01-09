package hl;

import el.j;
import el.k;
import gl.g1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TreeJsonEncoder.kt */
/* loaded from: classes5.dex */
public abstract class d extends g1 implements kotlinx.serialization.json.m {

    /* renamed from: b  reason: collision with root package name */
    private final kotlinx.serialization.json.a f44563b;

    /* renamed from: c  reason: collision with root package name */
    private final jk.l<kotlinx.serialization.json.h, xj.e0> f44564c;

    /* renamed from: d  reason: collision with root package name */
    protected final kotlinx.serialization.json.f f44565d;

    /* renamed from: e  reason: collision with root package name */
    private String f44566e;

    /* compiled from: TreeJsonEncoder.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.l<kotlinx.serialization.json.h, xj.e0> {
        a() {
            super(1);
        }

        public final void a(kotlinx.serialization.json.h node) {
            kotlin.jvm.internal.r.g(node, "node");
            d dVar = d.this;
            dVar.s0(d.e0(dVar), node);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(kotlinx.serialization.json.h hVar) {
            a(hVar);
            return xj.e0.f54843a;
        }
    }

    /* compiled from: TreeJsonEncoder.kt */
    /* loaded from: classes5.dex */
    public static final class b extends fl.b {

        /* renamed from: a  reason: collision with root package name */
        private final il.c f44568a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f44570c;

        b(String str) {
            this.f44570c = str;
            this.f44568a = d.this.d().a();
        }

        @Override // fl.b, fl.f
        public void C(int i10) {
            K(e.a(xj.x.b(i10)));
        }

        public final void K(String s10) {
            kotlin.jvm.internal.r.g(s10, "s");
            d.this.s0(this.f44570c, new kotlinx.serialization.json.p(s10, false));
        }

        @Override // fl.f
        public il.c a() {
            return this.f44568a;
        }

        @Override // fl.b, fl.f
        public void h(byte b10) {
            K(xj.v.e(xj.v.b(b10)));
        }

        @Override // fl.b, fl.f
        public void o(long j10) {
            String a10;
            a10 = h.a(xj.z.b(j10), 10);
            K(a10);
        }

        @Override // fl.b, fl.f
        public void q(short s10) {
            K(xj.c0.e(xj.c0.b(s10)));
        }
    }

    public /* synthetic */ d(kotlinx.serialization.json.a aVar, jk.l lVar, kotlin.jvm.internal.j jVar) {
        this(aVar, lVar);
    }

    public static final /* synthetic */ String e0(d dVar) {
        return dVar.V();
    }

    @Override // kotlinx.serialization.json.m
    public void A(kotlinx.serialization.json.h element) {
        kotlin.jvm.internal.r.g(element, "element");
        B(kotlinx.serialization.json.k.f48174a, element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gl.h2, fl.f
    public <T> void B(cl.i<? super T> serializer, T t10) {
        kotlin.jvm.internal.r.g(serializer, "serializer");
        if (W() == null && v0.a(w0.a(serializer.getDescriptor(), a()))) {
            c0 c0Var = new c0(this.f44563b, this.f44564c);
            c0Var.B(serializer, t10);
            c0Var.U(serializer.getDescriptor());
        } else if ((serializer instanceof gl.b) && !d().e().k()) {
            gl.b bVar = (gl.b) serializer;
            String c10 = n0.c(serializer.getDescriptor(), d());
            kotlin.jvm.internal.r.e(t10, "null cannot be cast to non-null type kotlin.Any");
            cl.i b10 = cl.f.b(bVar, this, t10);
            n0.f(bVar, b10, c10);
            n0.b(b10.getDescriptor().d());
            this.f44566e = c10;
            b10.serialize(this, t10);
        } else {
            serializer.serialize(this, t10);
        }
    }

    @Override // gl.h2
    protected void U(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        this.f44564c.invoke(r0());
    }

    @Override // fl.f
    public final il.c a() {
        return this.f44563b.a();
    }

    @Override // gl.g1
    protected String a0(String parentName, String childName) {
        kotlin.jvm.internal.r.g(parentName, "parentName");
        kotlin.jvm.internal.r.g(childName, "childName");
        return childName;
    }

    @Override // fl.f
    public fl.d c(el.f descriptor) {
        jk.l aVar;
        boolean z10;
        d g0Var;
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        if (W() == null) {
            aVar = this.f44564c;
        } else {
            aVar = new a();
        }
        el.j d10 = descriptor.d();
        if (kotlin.jvm.internal.r.b(d10, k.b.f42179a)) {
            z10 = true;
        } else {
            z10 = d10 instanceof el.d;
        }
        if (z10) {
            g0Var = new i0(this.f44563b, aVar);
        } else if (kotlin.jvm.internal.r.b(d10, k.c.f42180a)) {
            kotlinx.serialization.json.a aVar2 = this.f44563b;
            el.f a10 = w0.a(descriptor.h(0), aVar2.a());
            el.j d11 = a10.d();
            if (!(d11 instanceof el.e) && !kotlin.jvm.internal.r.b(d11, j.b.f42177a)) {
                if (aVar2.e().b()) {
                    g0Var = new i0(this.f44563b, aVar);
                } else {
                    throw y.d(a10);
                }
            } else {
                g0Var = new k0(this.f44563b, aVar);
            }
        } else {
            g0Var = new g0(this.f44563b, aVar);
        }
        String str = this.f44566e;
        if (str != null) {
            kotlin.jvm.internal.r.d(str);
            g0Var.s0(str, kotlinx.serialization.json.j.c(descriptor.i()));
            this.f44566e = null;
        }
        return g0Var;
    }

    @Override // kotlinx.serialization.json.m
    public final kotlinx.serialization.json.a d() {
        return this.f44563b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: f0 */
    public void J(String tag, boolean z10) {
        kotlin.jvm.internal.r.g(tag, "tag");
        s0(tag, kotlinx.serialization.json.j.a(Boolean.valueOf(z10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: g0 */
    public void K(String tag, byte b10) {
        kotlin.jvm.internal.r.g(tag, "tag");
        s0(tag, kotlinx.serialization.json.j.b(Byte.valueOf(b10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: h0 */
    public void L(String tag, char c10) {
        kotlin.jvm.internal.r.g(tag, "tag");
        s0(tag, kotlinx.serialization.json.j.c(String.valueOf(c10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: i0 */
    public void M(String tag, double d10) {
        boolean z10;
        kotlin.jvm.internal.r.g(tag, "tag");
        s0(tag, kotlinx.serialization.json.j.b(Double.valueOf(d10)));
        if (!this.f44565d.a()) {
            if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw y.c(Double.valueOf(d10), tag, r0().toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: j0 */
    public void N(String tag, el.f enumDescriptor, int i10) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(enumDescriptor, "enumDescriptor");
        s0(tag, kotlinx.serialization.json.j.c(enumDescriptor.f(i10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: k0 */
    public void O(String tag, float f10) {
        boolean z10;
        kotlin.jvm.internal.r.g(tag, "tag");
        s0(tag, kotlinx.serialization.json.j.b(Float.valueOf(f10)));
        if (!this.f44565d.a()) {
            if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw y.c(Float.valueOf(f10), tag, r0().toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: l0 */
    public fl.f P(String tag, el.f inlineDescriptor) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(inlineDescriptor, "inlineDescriptor");
        if (r0.a(inlineDescriptor)) {
            return new b(tag);
        }
        return super.P(tag, inlineDescriptor);
    }

    @Override // fl.d
    public boolean m(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return this.f44565d.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: m0 */
    public void Q(String tag, int i10) {
        kotlin.jvm.internal.r.g(tag, "tag");
        s0(tag, kotlinx.serialization.json.j.b(Integer.valueOf(i10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: n0 */
    public void R(String tag, long j10) {
        kotlin.jvm.internal.r.g(tag, "tag");
        s0(tag, kotlinx.serialization.json.j.b(Long.valueOf(j10)));
    }

    protected void o0(String tag) {
        kotlin.jvm.internal.r.g(tag, "tag");
        s0(tag, kotlinx.serialization.json.s.f48187c);
    }

    @Override // fl.f
    public void p() {
        String W = W();
        if (W == null) {
            this.f44564c.invoke(kotlinx.serialization.json.s.f48187c);
        } else {
            o0(W);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: p0 */
    public void S(String tag, short s10) {
        kotlin.jvm.internal.r.g(tag, "tag");
        s0(tag, kotlinx.serialization.json.j.b(Short.valueOf(s10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: q0 */
    public void T(String tag, String value) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(value, "value");
        s0(tag, kotlinx.serialization.json.j.c(value));
    }

    public abstract kotlinx.serialization.json.h r0();

    public abstract void s0(String str, kotlinx.serialization.json.h hVar);

    /* JADX WARN: Multi-variable type inference failed */
    private d(kotlinx.serialization.json.a aVar, jk.l<? super kotlinx.serialization.json.h, xj.e0> lVar) {
        this.f44563b = aVar;
        this.f44564c = lVar;
        this.f44565d = aVar.e();
    }

    @Override // fl.f
    public void x() {
    }
}
