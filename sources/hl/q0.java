package hl;

import kotlinx.serialization.json.internal.WriteMode;
/* compiled from: StreamingJsonEncoder.kt */
/* loaded from: classes5.dex */
public final class q0 extends fl.b implements kotlinx.serialization.json.m {

    /* renamed from: a  reason: collision with root package name */
    private final k f44623a;

    /* renamed from: b  reason: collision with root package name */
    private final kotlinx.serialization.json.a f44624b;

    /* renamed from: c  reason: collision with root package name */
    private final WriteMode f44625c;

    /* renamed from: d  reason: collision with root package name */
    private final kotlinx.serialization.json.m[] f44626d;

    /* renamed from: e  reason: collision with root package name */
    private final il.c f44627e;

    /* renamed from: f  reason: collision with root package name */
    private final kotlinx.serialization.json.f f44628f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f44629g;

    /* renamed from: h  reason: collision with root package name */
    private String f44630h;

    /* compiled from: StreamingJsonEncoder.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f44631a;

        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[WriteMode.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WriteMode.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WriteMode.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f44631a = iArr;
        }
    }

    public q0(k composer, kotlinx.serialization.json.a json, WriteMode mode, kotlinx.serialization.json.m[] mVarArr) {
        kotlin.jvm.internal.r.g(composer, "composer");
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(mode, "mode");
        this.f44623a = composer;
        this.f44624b = json;
        this.f44625c = mode;
        this.f44626d = mVarArr;
        this.f44627e = d().a();
        this.f44628f = d().e();
        int ordinal = mode.ordinal();
        if (mVarArr != null) {
            kotlinx.serialization.json.m mVar = mVarArr[ordinal];
            if (mVar == null && mVar == this) {
                return;
            }
            mVarArr[ordinal] = this;
        }
    }

    private final k K() {
        k kVar = this.f44623a;
        if (!(kVar instanceof r)) {
            return new r(kVar.f44594a, this.f44629g);
        }
        return kVar;
    }

    private final void L(el.f fVar) {
        this.f44623a.c();
        String str = this.f44630h;
        kotlin.jvm.internal.r.d(str);
        G(str);
        this.f44623a.e(':');
        this.f44623a.o();
        G(fVar.i());
    }

    @Override // kotlinx.serialization.json.m
    public void A(kotlinx.serialization.json.h element) {
        kotlin.jvm.internal.r.g(element, "element");
        B(kotlinx.serialization.json.k.f48174a, element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fl.b, fl.f
    public <T> void B(cl.i<? super T> serializer, T t10) {
        kotlin.jvm.internal.r.g(serializer, "serializer");
        if ((serializer instanceof gl.b) && !d().e().k()) {
            gl.b bVar = (gl.b) serializer;
            String c10 = n0.c(serializer.getDescriptor(), d());
            kotlin.jvm.internal.r.e(t10, "null cannot be cast to non-null type kotlin.Any");
            cl.i b10 = cl.f.b(bVar, this, t10);
            n0.f(bVar, b10, c10);
            n0.b(b10.getDescriptor().d());
            this.f44630h = c10;
            b10.serialize(this, t10);
            return;
        }
        serializer.serialize(this, t10);
    }

    @Override // fl.b, fl.f
    public void C(int i10) {
        if (this.f44629g) {
            G(String.valueOf(i10));
        } else {
            this.f44623a.h(i10);
        }
    }

    @Override // fl.b, fl.f
    public void G(String value) {
        kotlin.jvm.internal.r.g(value, "value");
        this.f44623a.m(value);
    }

    @Override // fl.b
    public boolean H(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        int i11 = a.f44631a[this.f44625c.ordinal()];
        if (i11 != 1) {
            boolean z10 = false;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (!this.f44623a.a()) {
                        this.f44623a.e(',');
                    }
                    this.f44623a.c();
                    G(descriptor.f(i10));
                    this.f44623a.e(':');
                    this.f44623a.o();
                } else {
                    if (i10 == 0) {
                        this.f44629g = true;
                    }
                    if (i10 == 1) {
                        this.f44623a.e(',');
                        this.f44623a.o();
                        this.f44629g = false;
                    }
                }
            } else if (!this.f44623a.a()) {
                if (i10 % 2 == 0) {
                    this.f44623a.e(',');
                    this.f44623a.c();
                    z10 = true;
                } else {
                    this.f44623a.e(':');
                    this.f44623a.o();
                }
                this.f44629g = z10;
            } else {
                this.f44629g = true;
                this.f44623a.c();
            }
        } else {
            if (!this.f44623a.a()) {
                this.f44623a.e(',');
            }
            this.f44623a.c();
        }
        return true;
    }

    @Override // fl.f
    public il.c a() {
        return this.f44627e;
    }

    @Override // fl.b, fl.d
    public void b(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        if (this.f44625c.end != 0) {
            this.f44623a.p();
            this.f44623a.c();
            this.f44623a.e(this.f44625c.end);
        }
    }

    @Override // fl.b, fl.f
    public fl.d c(el.f descriptor) {
        kotlinx.serialization.json.m mVar;
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        WriteMode b10 = w0.b(d(), descriptor);
        char c10 = b10.begin;
        if (c10 != 0) {
            this.f44623a.e(c10);
            this.f44623a.b();
        }
        if (this.f44630h != null) {
            L(descriptor);
            this.f44630h = null;
        }
        if (this.f44625c == b10) {
            return this;
        }
        kotlinx.serialization.json.m[] mVarArr = this.f44626d;
        if (mVarArr == null || (mVar = mVarArr[b10.ordinal()]) == null) {
            return new q0(this.f44623a, d(), b10, this.f44626d);
        }
        return mVar;
    }

    @Override // kotlinx.serialization.json.m
    public kotlinx.serialization.json.a d() {
        return this.f44624b;
    }

    @Override // fl.b, fl.f
    public void g(double d10) {
        boolean z10;
        if (this.f44629g) {
            G(String.valueOf(d10));
        } else {
            this.f44623a.f(d10);
        }
        if (!this.f44628f.a()) {
            if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw y.b(Double.valueOf(d10), this.f44623a.f44594a.toString());
            }
        }
    }

    @Override // fl.b, fl.f
    public void h(byte b10) {
        if (this.f44629g) {
            G(String.valueOf((int) b10));
        } else {
            this.f44623a.d(b10);
        }
    }

    @Override // fl.b, fl.d
    public <T> void k(el.f descriptor, int i10, cl.i<? super T> serializer, T t10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(serializer, "serializer");
        if (t10 != null || this.f44628f.f()) {
            super.k(descriptor, i10, serializer, t10);
        }
    }

    @Override // fl.b, fl.d
    public boolean m(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return this.f44628f.e();
    }

    @Override // fl.b, fl.f
    public void o(long j10) {
        if (this.f44629g) {
            G(String.valueOf(j10));
        } else {
            this.f44623a.i(j10);
        }
    }

    @Override // fl.b, fl.f
    public void p() {
        this.f44623a.j("null");
    }

    @Override // fl.b, fl.f
    public void q(short s10) {
        if (this.f44629g) {
            G(String.valueOf((int) s10));
        } else {
            this.f44623a.k(s10);
        }
    }

    @Override // fl.b, fl.f
    public void r(boolean z10) {
        if (this.f44629g) {
            G(String.valueOf(z10));
        } else {
            this.f44623a.l(z10);
        }
    }

    @Override // fl.b, fl.f
    public void u(float f10) {
        boolean z10;
        if (this.f44629g) {
            G(String.valueOf(f10));
        } else {
            this.f44623a.g(f10);
        }
        if (!this.f44628f.a()) {
            if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw y.b(Float.valueOf(f10), this.f44623a.f44594a.toString());
            }
        }
    }

    @Override // fl.b, fl.f
    public void v(char c10) {
        G(String.valueOf(c10));
    }

    @Override // fl.b, fl.f
    public void w(el.f enumDescriptor, int i10) {
        kotlin.jvm.internal.r.g(enumDescriptor, "enumDescriptor");
        G(enumDescriptor.f(i10));
    }

    @Override // fl.b, fl.f
    public fl.f y(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        if (r0.a(descriptor)) {
            return new q0(K(), d(), this.f44625c, (kotlinx.serialization.json.m[]) null);
        }
        return super.y(descriptor);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q0(m0 output, kotlinx.serialization.json.a json, WriteMode mode, kotlinx.serialization.json.m[] modeReuseCache) {
        this(t.a(output, json), json, mode, modeReuseCache);
        kotlin.jvm.internal.r.g(output, "output");
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(mode, "mode");
        kotlin.jvm.internal.r.g(modeReuseCache, "modeReuseCache");
    }
}
