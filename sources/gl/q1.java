package gl;

import el.f;
import el.k;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
/* compiled from: PluginGeneratedSerialDescriptor.kt */
/* loaded from: classes5.dex */
public class q1 implements el.f, n {

    /* renamed from: a  reason: collision with root package name */
    private final String f43934a;

    /* renamed from: b  reason: collision with root package name */
    private final i0<?> f43935b;

    /* renamed from: c  reason: collision with root package name */
    private final int f43936c;

    /* renamed from: d  reason: collision with root package name */
    private int f43937d;

    /* renamed from: e  reason: collision with root package name */
    private final String[] f43938e;

    /* renamed from: f  reason: collision with root package name */
    private final List<Annotation>[] f43939f;

    /* renamed from: g  reason: collision with root package name */
    private List<Annotation> f43940g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean[] f43941h;

    /* renamed from: i  reason: collision with root package name */
    private Map<String, Integer> f43942i;

    /* renamed from: j  reason: collision with root package name */
    private final xj.j f43943j;

    /* renamed from: k  reason: collision with root package name */
    private final xj.j f43944k;

    /* renamed from: l  reason: collision with root package name */
    private final xj.j f43945l;

    /* compiled from: PluginGeneratedSerialDescriptor.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<Integer> {
        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: b */
        public final Integer invoke() {
            q1 q1Var = q1.this;
            return Integer.valueOf(r1.a(q1Var, q1Var.p()));
        }
    }

    /* compiled from: PluginGeneratedSerialDescriptor.kt */
    /* loaded from: classes5.dex */
    static final class b extends kotlin.jvm.internal.s implements jk.a<cl.c<?>[]> {
        b() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: b */
        public final cl.c<?>[] invoke() {
            cl.c<?>[] childSerializers;
            i0 i0Var = q1.this.f43935b;
            if (i0Var == null || (childSerializers = i0Var.childSerializers()) == null) {
                return s1.f43960a;
            }
            return childSerializers;
        }
    }

    /* compiled from: PluginGeneratedSerialDescriptor.kt */
    /* loaded from: classes5.dex */
    static final class c extends kotlin.jvm.internal.s implements jk.l<Integer, CharSequence> {
        c() {
            super(1);
        }

        public final CharSequence a(int i10) {
            return q1.this.f(i10) + ": " + q1.this.h(i10).i();
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* compiled from: PluginGeneratedSerialDescriptor.kt */
    /* loaded from: classes5.dex */
    static final class d extends kotlin.jvm.internal.s implements jk.a<el.f[]> {
        d() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: b */
        public final el.f[] invoke() {
            ArrayList arrayList;
            cl.c<?>[] typeParametersSerializers;
            i0 i0Var = q1.this.f43935b;
            if (i0Var != null && (typeParametersSerializers = i0Var.typeParametersSerializers()) != null) {
                arrayList = new ArrayList(typeParametersSerializers.length);
                for (cl.c<?> cVar : typeParametersSerializers) {
                    arrayList.add(cVar.getDescriptor());
                }
            } else {
                arrayList = null;
            }
            return o1.b(arrayList);
        }
    }

    public q1(String serialName, i0<?> i0Var, int i10) {
        Map<String, Integer> g10;
        xj.j b10;
        xj.j b11;
        xj.j b12;
        kotlin.jvm.internal.r.g(serialName, "serialName");
        this.f43934a = serialName;
        this.f43935b = i0Var;
        this.f43936c = i10;
        this.f43937d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f43938e = strArr;
        int i12 = this.f43936c;
        this.f43939f = new List[i12];
        this.f43941h = new boolean[i12];
        g10 = yj.m0.g();
        this.f43942i = g10;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        b10 = xj.l.b(lazyThreadSafetyMode, new b());
        this.f43943j = b10;
        b11 = xj.l.b(lazyThreadSafetyMode, new d());
        this.f43944k = b11;
        b12 = xj.l.b(lazyThreadSafetyMode, new a());
        this.f43945l = b12;
    }

    public static /* synthetic */ void m(q1 q1Var, String str, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            q1Var.l(str, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
    }

    private final Map<String, Integer> n() {
        HashMap hashMap = new HashMap();
        int length = this.f43938e.length;
        for (int i10 = 0; i10 < length; i10++) {
            hashMap.put(this.f43938e[i10], Integer.valueOf(i10));
        }
        return hashMap;
    }

    private final cl.c<?>[] o() {
        return (cl.c[]) this.f43943j.getValue();
    }

    private final int q() {
        return ((Number) this.f43945l.getValue()).intValue();
    }

    @Override // gl.n
    public Set<String> a() {
        return this.f43942i.keySet();
    }

    @Override // el.f
    public boolean b() {
        return f.a.c(this);
    }

    @Override // el.f
    public int c(String name) {
        kotlin.jvm.internal.r.g(name, "name");
        Integer num = this.f43942i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // el.f
    public el.j d() {
        return k.a.f42178a;
    }

    @Override // el.f
    public final int e() {
        return this.f43936c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q1) {
            el.f fVar = (el.f) obj;
            if (kotlin.jvm.internal.r.b(i(), fVar.i()) && Arrays.equals(p(), ((q1) obj).p()) && e() == fVar.e()) {
                int e10 = e();
                for (int i10 = 0; i10 < e10; i10++) {
                    if (kotlin.jvm.internal.r.b(h(i10).i(), fVar.h(i10).i()) && kotlin.jvm.internal.r.b(h(i10).d(), fVar.h(i10).d())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // el.f
    public String f(int i10) {
        return this.f43938e[i10];
    }

    @Override // el.f
    public List<Annotation> g(int i10) {
        List<Annotation> j10;
        List<Annotation> list = this.f43939f[i10];
        if (list == null) {
            j10 = yj.r.j();
            return j10;
        }
        return list;
    }

    @Override // el.f
    public List<Annotation> getAnnotations() {
        List<Annotation> j10;
        List<Annotation> list = this.f43940g;
        if (list == null) {
            j10 = yj.r.j();
            return j10;
        }
        return list;
    }

    @Override // el.f
    public el.f h(int i10) {
        return o()[i10].getDescriptor();
    }

    public int hashCode() {
        return q();
    }

    @Override // el.f
    public String i() {
        return this.f43934a;
    }

    @Override // el.f
    public boolean isInline() {
        return f.a.b(this);
    }

    @Override // el.f
    public boolean j(int i10) {
        return this.f43941h[i10];
    }

    public final void l(String name, boolean z10) {
        kotlin.jvm.internal.r.g(name, "name");
        String[] strArr = this.f43938e;
        int i10 = this.f43937d + 1;
        this.f43937d = i10;
        strArr[i10] = name;
        this.f43941h[i10] = z10;
        this.f43939f[i10] = null;
        if (i10 == this.f43936c - 1) {
            this.f43942i = n();
        }
    }

    public final el.f[] p() {
        return (el.f[]) this.f43944k.getValue();
    }

    public String toString() {
        ok.d l10;
        String S;
        l10 = ok.g.l(0, this.f43936c);
        S = yj.z.S(l10, ", ", i() + '(', ")", 0, null, new c(), 24, null);
        return S;
    }

    public /* synthetic */ q1(String str, i0 i0Var, int i10, int i11, kotlin.jvm.internal.j jVar) {
        this(str, (i11 & 2) != 0 ? null : i0Var, i10);
    }
}
