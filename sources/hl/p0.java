package hl;

import el.j;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.json.internal.WriteMode;
/* compiled from: StreamingJsonDecoder.kt */
/* loaded from: classes5.dex */
public class p0 extends fl.a implements kotlinx.serialization.json.g {

    /* renamed from: a  reason: collision with root package name */
    private final kotlinx.serialization.json.a f44613a;

    /* renamed from: b  reason: collision with root package name */
    private final WriteMode f44614b;

    /* renamed from: c  reason: collision with root package name */
    public final hl.a f44615c;

    /* renamed from: d  reason: collision with root package name */
    private final il.c f44616d;

    /* renamed from: e  reason: collision with root package name */
    private int f44617e;

    /* renamed from: f  reason: collision with root package name */
    private a f44618f;

    /* renamed from: g  reason: collision with root package name */
    private final kotlinx.serialization.json.f f44619g;

    /* renamed from: h  reason: collision with root package name */
    private final x f44620h;

    /* compiled from: StreamingJsonDecoder.kt */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f44621a;

        public a(String str) {
            this.f44621a = str;
        }
    }

    /* compiled from: StreamingJsonDecoder.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f44622a;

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
            try {
                iArr[WriteMode.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f44622a = iArr;
        }
    }

    public p0(kotlinx.serialization.json.a json, WriteMode mode, hl.a lexer, el.f descriptor, a aVar) {
        x xVar;
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(mode, "mode");
        kotlin.jvm.internal.r.g(lexer, "lexer");
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        this.f44613a = json;
        this.f44614b = mode;
        this.f44615c = lexer;
        this.f44616d = json.a();
        this.f44617e = -1;
        this.f44618f = aVar;
        kotlinx.serialization.json.f e10 = json.e();
        this.f44619g = e10;
        if (e10.f()) {
            xVar = null;
        } else {
            xVar = new x(descriptor);
        }
        this.f44620h = xVar;
    }

    private final void K() {
        if (this.f44615c.E() != 4) {
            return;
        }
        hl.a.y(this.f44615c, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean L(el.f fVar, int i10) {
        String F;
        kotlinx.serialization.json.a aVar = this.f44613a;
        el.f h10 = fVar.h(i10);
        if (!h10.b() && (!this.f44615c.M())) {
            return true;
        }
        if (!kotlin.jvm.internal.r.b(h10.d(), j.b.f42177a) || (F = this.f44615c.F(this.f44619g.l())) == null || z.d(h10, aVar, F) != -3) {
            return false;
        }
        this.f44615c.q();
        return true;
    }

    private final int M() {
        boolean L = this.f44615c.L();
        if (this.f44615c.f()) {
            int i10 = this.f44617e;
            if (i10 != -1 && !L) {
                hl.a.y(this.f44615c, "Expected end of the array or comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            int i11 = i10 + 1;
            this.f44617e = i11;
            return i11;
        } else if (!L) {
            return -1;
        } else {
            hl.a.y(this.f44615c, "Unexpected trailing comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    private final int N() {
        boolean z10;
        int i10;
        int i11;
        int i12 = this.f44617e;
        boolean z11 = false;
        if (i12 % 2 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i12 != -1) {
                z11 = this.f44615c.L();
            }
        } else {
            this.f44615c.o(':');
        }
        if (this.f44615c.f()) {
            if (z10) {
                if (this.f44617e == -1) {
                    hl.a aVar = this.f44615c;
                    boolean z12 = !z11;
                    i11 = aVar.f44550a;
                    if (!z12) {
                        hl.a.y(aVar, "Unexpected trailing comma", i11, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    hl.a aVar2 = this.f44615c;
                    i10 = aVar2.f44550a;
                    if (!z11) {
                        hl.a.y(aVar2, "Expected comma after the key-value pair", i10, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            int i13 = this.f44617e + 1;
            this.f44617e = i13;
            return i13;
        } else if (!z11) {
            return -1;
        } else {
            hl.a.y(this.f44615c, "Expected '}', but had ',' instead", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    private final int O(el.f fVar) {
        boolean z10;
        boolean L = this.f44615c.L();
        while (this.f44615c.f()) {
            String P = P();
            this.f44615c.o(':');
            int d10 = z.d(fVar, this.f44613a, P);
            boolean z11 = false;
            if (d10 != -3) {
                if (this.f44619g.d() && L(fVar, d10)) {
                    z10 = this.f44615c.L();
                } else {
                    x xVar = this.f44620h;
                    if (xVar != null) {
                        xVar.c(d10);
                    }
                    return d10;
                }
            } else {
                z11 = true;
                z10 = false;
            }
            if (z11) {
                L = Q(P);
            } else {
                L = z10;
            }
        }
        if (!L) {
            x xVar2 = this.f44620h;
            if (xVar2 != null) {
                return xVar2.d();
            }
            return -1;
        }
        hl.a.y(this.f44615c, "Unexpected trailing comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final String P() {
        if (this.f44619g.l()) {
            return this.f44615c.t();
        }
        return this.f44615c.k();
    }

    private final boolean Q(String str) {
        if (!this.f44619g.g() && !S(this.f44618f, str)) {
            this.f44615c.A(str);
        } else {
            this.f44615c.H(this.f44619g.l());
        }
        return this.f44615c.L();
    }

    private final void R(el.f fVar) {
        do {
        } while (E(fVar) != -1);
    }

    private final boolean S(a aVar, String str) {
        if (aVar == null || !kotlin.jvm.internal.r.b(aVar.f44621a, str)) {
            return false;
        }
        aVar.f44621a = null;
        return true;
    }

    @Override // fl.a, fl.e
    public fl.e C(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        if (r0.a(descriptor)) {
            return new w(this.f44615c, this.f44613a);
        }
        return super.C(descriptor);
    }

    @Override // fl.c
    public int E(el.f descriptor) {
        int N;
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        int i10 = b.f44622a[this.f44614b.ordinal()];
        if (i10 != 2) {
            if (i10 != 4) {
                N = M();
            } else {
                N = O(descriptor);
            }
        } else {
            N = N();
        }
        if (this.f44614b != WriteMode.MAP) {
            this.f44615c.f44551b.g(N);
        }
        return N;
    }

    @Override // fl.a, fl.e
    public byte F() {
        long p10 = this.f44615c.p();
        byte b10 = (byte) p10;
        if (p10 == b10) {
            return b10;
        }
        hl.a aVar = this.f44615c;
        hl.a.y(aVar, "Failed to parse byte for input '" + p10 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // fl.a, fl.c
    public <T> T G(el.f descriptor, int i10, cl.b<T> deserializer, T t10) {
        boolean z10;
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        if (this.f44614b == WriteMode.MAP && (i10 & 1) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f44615c.f44551b.d();
        }
        T t11 = (T) super.G(descriptor, i10, deserializer, t10);
        if (z10) {
            this.f44615c.f44551b.f(t11);
        }
        return t11;
    }

    @Override // fl.e, fl.c
    public il.c a() {
        return this.f44616d;
    }

    @Override // fl.a, fl.c
    public void b(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        if (this.f44613a.e().g() && descriptor.e() == 0) {
            R(descriptor);
        }
        this.f44615c.o(this.f44614b.end);
        this.f44615c.f44551b.b();
    }

    @Override // fl.a, fl.e
    public fl.c c(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        WriteMode b10 = w0.b(this.f44613a, descriptor);
        this.f44615c.f44551b.c(descriptor);
        this.f44615c.o(b10.begin);
        K();
        int i10 = b.f44622a[b10.ordinal()];
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            if (this.f44614b == b10 && this.f44613a.e().f()) {
                return this;
            }
            return new p0(this.f44613a, b10, this.f44615c, descriptor, this.f44618f);
        }
        return new p0(this.f44613a, b10, this.f44615c, descriptor, this.f44618f);
    }

    @Override // kotlinx.serialization.json.g
    public final kotlinx.serialization.json.a d() {
        return this.f44613a;
    }

    @Override // fl.a, fl.e
    public int e(el.f enumDescriptor) {
        kotlin.jvm.internal.r.g(enumDescriptor, "enumDescriptor");
        kotlinx.serialization.json.a aVar = this.f44613a;
        String x10 = x();
        return z.e(enumDescriptor, aVar, x10, " at path " + this.f44615c.f44551b.a());
    }

    @Override // kotlinx.serialization.json.g
    public kotlinx.serialization.json.h f() {
        return new l0(this.f44613a.e(), this.f44615c).e();
    }

    @Override // fl.a, fl.e
    public int g() {
        long p10 = this.f44615c.p();
        int i10 = (int) p10;
        if (p10 == i10) {
            return i10;
        }
        hl.a aVar = this.f44615c;
        hl.a.y(aVar, "Failed to parse int for input '" + p10 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // fl.a, fl.e
    public Void h() {
        return null;
    }

    @Override // fl.a, fl.e
    public long j() {
        return this.f44615c.p();
    }

    @Override // fl.a, fl.e
    public <T> T o(cl.b<T> deserializer) {
        cl.b<? extends T> bVar;
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        try {
            if ((deserializer instanceof gl.b) && !this.f44613a.e().k()) {
                String c10 = n0.c(deserializer.getDescriptor(), this.f44613a);
                String l10 = this.f44615c.l(c10, this.f44619g.l());
                if (l10 != null) {
                    bVar = ((gl.b) deserializer).c(this, l10);
                } else {
                    bVar = null;
                }
                if (bVar == null) {
                    return (T) n0.d(this, deserializer);
                }
                this.f44618f = new a(c10);
                return bVar.deserialize(this);
            }
            return deserializer.deserialize(this);
        } catch (MissingFieldException e10) {
            List<String> a10 = e10.a();
            throw new MissingFieldException(a10, e10.getMessage() + " at path: " + this.f44615c.f44551b.a(), e10);
        }
    }

    @Override // fl.a, fl.e
    public short p() {
        long p10 = this.f44615c.p();
        short s10 = (short) p10;
        if (p10 == s10) {
            return s10;
        }
        hl.a aVar = this.f44615c;
        hl.a.y(aVar, "Failed to parse short for input '" + p10 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // fl.a, fl.e
    public float r() {
        boolean z10;
        hl.a aVar = this.f44615c;
        String s10 = aVar.s();
        try {
            float parseFloat = Float.parseFloat(s10);
            if (!this.f44613a.e().a()) {
                if (!Float.isInfinite(parseFloat) && !Float.isNaN(parseFloat)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    y.j(this.f44615c, Float.valueOf(parseFloat));
                    throw new KotlinNothingValueException();
                }
            }
            return parseFloat;
        } catch (IllegalArgumentException unused) {
            hl.a.y(aVar, "Failed to parse type 'float' for input '" + s10 + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // fl.a, fl.e
    public double u() {
        boolean z10;
        hl.a aVar = this.f44615c;
        String s10 = aVar.s();
        try {
            double parseDouble = Double.parseDouble(s10);
            if (!this.f44613a.e().a()) {
                if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    y.j(this.f44615c, Double.valueOf(parseDouble));
                    throw new KotlinNothingValueException();
                }
            }
            return parseDouble;
        } catch (IllegalArgumentException unused) {
            hl.a.y(aVar, "Failed to parse type 'double' for input '" + s10 + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // fl.a, fl.e
    public boolean v() {
        if (this.f44619g.l()) {
            return this.f44615c.i();
        }
        return this.f44615c.g();
    }

    @Override // fl.a, fl.e
    public char w() {
        String s10 = this.f44615c.s();
        if (s10.length() == 1) {
            return s10.charAt(0);
        }
        hl.a aVar = this.f44615c;
        hl.a.y(aVar, "Expected single char, but got '" + s10 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // fl.a, fl.e
    public String x() {
        if (this.f44619g.l()) {
            return this.f44615c.t();
        }
        return this.f44615c.q();
    }

    @Override // fl.a, fl.e
    public boolean z() {
        boolean z10;
        x xVar = this.f44620h;
        if (xVar != null) {
            z10 = xVar.b();
        } else {
            z10 = false;
        }
        if (z10 || !this.f44615c.M()) {
            return false;
        }
        return true;
    }
}
