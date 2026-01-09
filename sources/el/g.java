package el;

import el.f;
import gl.n;
import gl.o1;
import gl.r1;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jk.l;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.u;
import yj.e0;
import yj.m0;
import yj.z;
/* compiled from: SerialDescriptors.kt */
/* loaded from: classes5.dex */
public final class g implements f, n {

    /* renamed from: a  reason: collision with root package name */
    private final String f42155a;

    /* renamed from: b  reason: collision with root package name */
    private final j f42156b;

    /* renamed from: c  reason: collision with root package name */
    private final int f42157c;

    /* renamed from: d  reason: collision with root package name */
    private final List<Annotation> f42158d;

    /* renamed from: e  reason: collision with root package name */
    private final Set<String> f42159e;

    /* renamed from: f  reason: collision with root package name */
    private final String[] f42160f;

    /* renamed from: g  reason: collision with root package name */
    private final f[] f42161g;

    /* renamed from: h  reason: collision with root package name */
    private final List<Annotation>[] f42162h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean[] f42163i;

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, Integer> f42164j;

    /* renamed from: k  reason: collision with root package name */
    private final f[] f42165k;

    /* renamed from: l  reason: collision with root package name */
    private final xj.j f42166l;

    /* compiled from: SerialDescriptors.kt */
    /* loaded from: classes5.dex */
    static final class a extends s implements jk.a<Integer> {
        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: b */
        public final Integer invoke() {
            g gVar = g.this;
            return Integer.valueOf(r1.a(gVar, gVar.f42165k));
        }
    }

    /* compiled from: SerialDescriptors.kt */
    /* loaded from: classes5.dex */
    static final class b extends s implements l<Integer, CharSequence> {
        b() {
            super(1);
        }

        public final CharSequence a(int i10) {
            return g.this.f(i10) + ": " + g.this.h(i10).i();
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            return a(num.intValue());
        }
    }

    public g(String serialName, j kind, int i10, List<? extends f> typeParameters, el.a builder) {
        HashSet g02;
        boolean[] e02;
        Iterable<e0> O;
        int t10;
        Map<String, Integer> r10;
        xj.j a10;
        r.g(serialName, "serialName");
        r.g(kind, "kind");
        r.g(typeParameters, "typeParameters");
        r.g(builder, "builder");
        this.f42155a = serialName;
        this.f42156b = kind;
        this.f42157c = i10;
        this.f42158d = builder.c();
        g02 = z.g0(builder.f());
        this.f42159e = g02;
        Object[] array = builder.f().toArray(new String[0]);
        r.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        this.f42160f = strArr;
        this.f42161g = o1.b(builder.e());
        Object[] array2 = builder.d().toArray(new List[0]);
        r.e(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        this.f42162h = (List[]) array2;
        e02 = z.e0(builder.g());
        this.f42163i = e02;
        O = yj.n.O(strArr);
        t10 = yj.s.t(O, 10);
        ArrayList arrayList = new ArrayList(t10);
        for (e0 e0Var : O) {
            arrayList.add(u.a(e0Var.b(), Integer.valueOf(e0Var.a())));
        }
        r10 = m0.r(arrayList);
        this.f42164j = r10;
        this.f42165k = o1.b(typeParameters);
        a10 = xj.l.a(new a());
        this.f42166l = a10;
    }

    private final int l() {
        return ((Number) this.f42166l.getValue()).intValue();
    }

    @Override // gl.n
    public Set<String> a() {
        return this.f42159e;
    }

    @Override // el.f
    public boolean b() {
        return f.a.c(this);
    }

    @Override // el.f
    public int c(String name) {
        r.g(name, "name");
        Integer num = this.f42164j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // el.f
    public j d() {
        return this.f42156b;
    }

    @Override // el.f
    public int e() {
        return this.f42157c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            f fVar = (f) obj;
            if (r.b(i(), fVar.i()) && Arrays.equals(this.f42165k, ((g) obj).f42165k) && e() == fVar.e()) {
                int e10 = e();
                for (int i10 = 0; i10 < e10; i10++) {
                    if (r.b(h(i10).i(), fVar.h(i10).i()) && r.b(h(i10).d(), fVar.h(i10).d())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // el.f
    public String f(int i10) {
        return this.f42160f[i10];
    }

    @Override // el.f
    public List<Annotation> g(int i10) {
        return this.f42162h[i10];
    }

    @Override // el.f
    public List<Annotation> getAnnotations() {
        return this.f42158d;
    }

    @Override // el.f
    public f h(int i10) {
        return this.f42161g[i10];
    }

    public int hashCode() {
        return l();
    }

    @Override // el.f
    public String i() {
        return this.f42155a;
    }

    @Override // el.f
    public boolean isInline() {
        return f.a.b(this);
    }

    @Override // el.f
    public boolean j(int i10) {
        return this.f42163i[i10];
    }

    public String toString() {
        ok.d l10;
        String S;
        l10 = ok.g.l(0, e());
        S = z.S(l10, ", ", i() + '(', ")", 0, null, new b(), 24, null);
        return S;
    }
}
