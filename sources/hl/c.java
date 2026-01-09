package hl;

import el.j;
import el.k;
import gl.f1;
import kotlin.KotlinNothingValueException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TreeJsonDecoder.kt */
/* loaded from: classes5.dex */
public abstract class c extends f1 implements kotlinx.serialization.json.g {

    /* renamed from: c  reason: collision with root package name */
    private final kotlinx.serialization.json.a f44559c;

    /* renamed from: d  reason: collision with root package name */
    private final kotlinx.serialization.json.h f44560d;

    /* renamed from: e  reason: collision with root package name */
    protected final kotlinx.serialization.json.f f44561e;

    public /* synthetic */ c(kotlinx.serialization.json.a aVar, kotlinx.serialization.json.h hVar, kotlin.jvm.internal.j jVar) {
        this(aVar, hVar);
    }

    private final kotlinx.serialization.json.p d0(kotlinx.serialization.json.x xVar, String str) {
        kotlinx.serialization.json.p pVar;
        if (xVar instanceof kotlinx.serialization.json.p) {
            pVar = (kotlinx.serialization.json.p) xVar;
        } else {
            pVar = null;
        }
        if (pVar != null) {
            return pVar;
        }
        throw y.e(-1, "Unexpected 'null' when " + str + " was expected");
    }

    private final kotlinx.serialization.json.h f0() {
        kotlinx.serialization.json.h e02;
        String U = U();
        if (U == null || (e02 = e0(U)) == null) {
            return s0();
        }
        return e02;
    }

    private final Void t0(String str) {
        throw y.f(-1, "Failed to parse '" + str + '\'', f0().toString());
    }

    @Override // gl.f1
    protected String Z(String parentName, String childName) {
        kotlin.jvm.internal.r.g(parentName, "parentName");
        kotlin.jvm.internal.r.g(childName, "childName");
        return childName;
    }

    @Override // fl.e, fl.c
    public il.c a() {
        return d().a();
    }

    @Override // fl.c
    public void b(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
    }

    @Override // fl.e
    public fl.c c(el.f descriptor) {
        boolean z10;
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlinx.serialization.json.h f02 = f0();
        el.j d10 = descriptor.d();
        if (kotlin.jvm.internal.r.b(d10, k.b.f42179a)) {
            z10 = true;
        } else {
            z10 = d10 instanceof el.d;
        }
        if (z10) {
            kotlinx.serialization.json.a d11 = d();
            if (f02 instanceof kotlinx.serialization.json.b) {
                return new h0(d11, (kotlinx.serialization.json.b) f02);
            }
            throw y.e(-1, "Expected " + kotlin.jvm.internal.g0.b(kotlinx.serialization.json.b.class) + " as the serialized body of " + descriptor.i() + ", but had " + kotlin.jvm.internal.g0.b(f02.getClass()));
        } else if (kotlin.jvm.internal.r.b(d10, k.c.f42180a)) {
            kotlinx.serialization.json.a d12 = d();
            el.f a10 = w0.a(descriptor.h(0), d12.a());
            el.j d13 = a10.d();
            if (!(d13 instanceof el.e) && !kotlin.jvm.internal.r.b(d13, j.b.f42177a)) {
                if (d12.e().b()) {
                    kotlinx.serialization.json.a d14 = d();
                    if (f02 instanceof kotlinx.serialization.json.b) {
                        return new h0(d14, (kotlinx.serialization.json.b) f02);
                    }
                    throw y.e(-1, "Expected " + kotlin.jvm.internal.g0.b(kotlinx.serialization.json.b.class) + " as the serialized body of " + descriptor.i() + ", but had " + kotlin.jvm.internal.g0.b(f02.getClass()));
                }
                throw y.d(a10);
            }
            kotlinx.serialization.json.a d15 = d();
            if (f02 instanceof kotlinx.serialization.json.u) {
                return new j0(d15, (kotlinx.serialization.json.u) f02);
            }
            throw y.e(-1, "Expected " + kotlin.jvm.internal.g0.b(kotlinx.serialization.json.u.class) + " as the serialized body of " + descriptor.i() + ", but had " + kotlin.jvm.internal.g0.b(f02.getClass()));
        } else {
            kotlinx.serialization.json.a d16 = d();
            if (f02 instanceof kotlinx.serialization.json.u) {
                return new f0(d16, (kotlinx.serialization.json.u) f02, null, null, 12, null);
            }
            throw y.e(-1, "Expected " + kotlin.jvm.internal.g0.b(kotlinx.serialization.json.u.class) + " as the serialized body of " + descriptor.i() + ", but had " + kotlin.jvm.internal.g0.b(f02.getClass()));
        }
    }

    @Override // kotlinx.serialization.json.g
    public kotlinx.serialization.json.a d() {
        return this.f44559c;
    }

    protected abstract kotlinx.serialization.json.h e0(String str);

    @Override // kotlinx.serialization.json.g
    public kotlinx.serialization.json.h f() {
        return f0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: g0 */
    public boolean J(String tag) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlinx.serialization.json.x r02 = r0(tag);
        if (!d().e().l() && d0(r02, "boolean").b()) {
            throw y.f(-1, "Boolean literal for key '" + tag + "' should be unquoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", f0().toString());
        }
        try {
            Boolean e10 = kotlinx.serialization.json.j.e(r02);
            if (e10 != null) {
                return e10.booleanValue();
            }
            throw new IllegalArgumentException();
        } catch (IllegalArgumentException unused) {
            t0("boolean");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: h0 */
    public byte K(String tag) {
        Byte b10;
        kotlin.jvm.internal.r.g(tag, "tag");
        try {
            int j10 = kotlinx.serialization.json.j.j(r0(tag));
            boolean z10 = false;
            if (-128 <= j10 && j10 <= 127) {
                z10 = true;
            }
            if (z10) {
                b10 = Byte.valueOf((byte) j10);
            } else {
                b10 = null;
            }
            if (b10 != null) {
                return b10.byteValue();
            }
            t0("byte");
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            t0("byte");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: i0 */
    public char L(String tag) {
        char Y0;
        kotlin.jvm.internal.r.g(tag, "tag");
        try {
            Y0 = kotlin.text.z.Y0(r0(tag).a());
            return Y0;
        } catch (IllegalArgumentException unused) {
            t0("char");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: j0 */
    public double M(String tag) {
        boolean z10;
        kotlin.jvm.internal.r.g(tag, "tag");
        try {
            double g10 = kotlinx.serialization.json.j.g(r0(tag));
            if (!d().e().a()) {
                if (!Double.isInfinite(g10) && !Double.isNaN(g10)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    throw y.a(Double.valueOf(g10), tag, f0().toString());
                }
            }
            return g10;
        } catch (IllegalArgumentException unused) {
            t0("double");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: k0 */
    public int N(String tag, el.f enumDescriptor) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(enumDescriptor, "enumDescriptor");
        return z.f(enumDescriptor, d(), r0(tag).a(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: l0 */
    public float O(String tag) {
        boolean z10;
        kotlin.jvm.internal.r.g(tag, "tag");
        try {
            float i10 = kotlinx.serialization.json.j.i(r0(tag));
            if (!d().e().a()) {
                if (!Float.isInfinite(i10) && !Float.isNaN(i10)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    throw y.a(Float.valueOf(i10), tag, f0().toString());
                }
            }
            return i10;
        } catch (IllegalArgumentException unused) {
            t0("float");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: m0 */
    public fl.e P(String tag, el.f inlineDescriptor) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(inlineDescriptor, "inlineDescriptor");
        if (r0.a(inlineDescriptor)) {
            return new w(new s0(r0(tag).a()), d());
        }
        return super.P(tag, inlineDescriptor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: n0 */
    public int Q(String tag) {
        kotlin.jvm.internal.r.g(tag, "tag");
        try {
            return kotlinx.serialization.json.j.j(r0(tag));
        } catch (IllegalArgumentException unused) {
            t0("int");
            throw new KotlinNothingValueException();
        }
    }

    @Override // gl.g2, fl.e
    public <T> T o(cl.b<T> deserializer) {
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        return (T) n0.d(this, deserializer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: o0 */
    public long R(String tag) {
        kotlin.jvm.internal.r.g(tag, "tag");
        try {
            return kotlinx.serialization.json.j.m(r0(tag));
        } catch (IllegalArgumentException unused) {
            t0("long");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: p0 */
    public short S(String tag) {
        Short sh2;
        kotlin.jvm.internal.r.g(tag, "tag");
        try {
            int j10 = kotlinx.serialization.json.j.j(r0(tag));
            boolean z10 = false;
            if (-32768 <= j10 && j10 <= 32767) {
                z10 = true;
            }
            if (z10) {
                sh2 = Short.valueOf((short) j10);
            } else {
                sh2 = null;
            }
            if (sh2 != null) {
                return sh2.shortValue();
            }
            t0("short");
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            t0("short");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: q0 */
    public String T(String tag) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlinx.serialization.json.x r02 = r0(tag);
        if (!d().e().l() && !d0(r02, "string").b()) {
            throw y.f(-1, "String literal for key '" + tag + "' should be quoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", f0().toString());
        } else if (!(r02 instanceof kotlinx.serialization.json.s)) {
            return r02.a();
        } else {
            throw y.f(-1, "Unexpected 'null' value instead of string literal", f0().toString());
        }
    }

    protected final kotlinx.serialization.json.x r0(String tag) {
        kotlinx.serialization.json.x xVar;
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlinx.serialization.json.h e02 = e0(tag);
        if (e02 instanceof kotlinx.serialization.json.x) {
            xVar = (kotlinx.serialization.json.x) e02;
        } else {
            xVar = null;
        }
        if (xVar != null) {
            return xVar;
        }
        throw y.f(-1, "Expected JsonPrimitive at " + tag + ", found " + e02, f0().toString());
    }

    public abstract kotlinx.serialization.json.h s0();

    @Override // gl.g2, fl.e
    public boolean z() {
        return !(f0() instanceof kotlinx.serialization.json.s);
    }

    private c(kotlinx.serialization.json.a aVar, kotlinx.serialization.json.h hVar) {
        this.f44559c = aVar;
        this.f44560d = hVar;
        this.f44561e = d().e();
    }
}
