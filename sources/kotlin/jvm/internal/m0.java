package kotlin.jvm.internal;

import com.microsoft.identity.client.internal.MsalUtils;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.KVariance;
/* compiled from: TypeReference.kt */
/* loaded from: classes5.dex */
public final class m0 implements pk.k {

    /* renamed from: e */
    public static final a f48064e = new a(null);

    /* renamed from: a */
    private final pk.d f48065a;

    /* renamed from: b */
    private final List<pk.l> f48066b;

    /* renamed from: c */
    private final pk.k f48067c;

    /* renamed from: d */
    private final int f48068d;

    /* compiled from: TypeReference.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    /* compiled from: TypeReference.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f48069a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f48069a = iArr;
        }
    }

    public m0(pk.d classifier, List<pk.l> arguments, pk.k kVar, int i10) {
        r.g(classifier, "classifier");
        r.g(arguments, "arguments");
        this.f48065a = classifier;
        this.f48066b = arguments;
        this.f48067c = kVar;
        this.f48068d = i10;
    }

    private final String f(pk.l lVar) {
        m0 m0Var;
        String valueOf;
        int i10;
        if (lVar.b() == null) {
            return "*";
        }
        pk.k a10 = lVar.a();
        if (a10 instanceof m0) {
            m0Var = (m0) a10;
        } else {
            m0Var = null;
        }
        if (m0Var == null || (valueOf = m0Var.h(true)) == null) {
            valueOf = String.valueOf(lVar.a());
        }
        KVariance b10 = lVar.b();
        if (b10 == null) {
            i10 = -1;
        } else {
            i10 = b.f48069a[b10.ordinal()];
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return "out " + valueOf;
                }
                throw new NoWhenBranchMatchedException();
            }
            return "in " + valueOf;
        }
        return valueOf;
    }

    private final String h(boolean z10) {
        pk.c cVar;
        String name;
        String S;
        pk.d d10 = d();
        Class<?> cls = null;
        if (d10 instanceof pk.c) {
            cVar = (pk.c) d10;
        } else {
            cVar = null;
        }
        if (cVar != null) {
            cls = ik.a.a(cVar);
        }
        if (cls == null) {
            name = d().toString();
        } else if ((this.f48068d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (cls.isArray()) {
            name = j(cls);
        } else if (z10 && cls.isPrimitive()) {
            pk.d d11 = d();
            r.e(d11, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = ik.a.b((pk.c) d11).getName();
        } else {
            name = cls.getName();
        }
        String str = "";
        if (!g().isEmpty()) {
            S = yj.z.S(g(), ", ", "<", ">", 0, null, new l0(this), 24, null);
        } else {
            S = "";
        }
        if (b()) {
            str = MsalUtils.QUERY_STRING_SYMBOL;
        }
        String str2 = name + S + str;
        pk.k kVar = this.f48067c;
        if (kVar instanceof m0) {
            String h10 = ((m0) kVar).h(true);
            if (!r.b(h10, str2)) {
                if (r.b(h10, str2 + '?')) {
                    return str2 + '!';
                }
                return '(' + str2 + ".." + h10 + ')';
            }
            return str2;
        }
        return str2;
    }

    public static final CharSequence i(m0 m0Var, pk.l it2) {
        r.g(it2, "it");
        return m0Var.f(it2);
    }

    private final String j(Class<?> cls) {
        if (r.b(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (r.b(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (r.b(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (r.b(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (r.b(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (r.b(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (r.b(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        if (r.b(cls, double[].class)) {
            return "kotlin.DoubleArray";
        }
        return "kotlin.Array";
    }

    @Override // pk.k
    public boolean b() {
        if ((this.f48068d & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // pk.k
    public pk.d d() {
        return this.f48065a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof m0) {
            m0 m0Var = (m0) obj;
            if (r.b(d(), m0Var.d()) && r.b(g(), m0Var.g()) && r.b(this.f48067c, m0Var.f48067c) && this.f48068d == m0Var.f48068d) {
                return true;
            }
        }
        return false;
    }

    @Override // pk.k
    public List<pk.l> g() {
        return this.f48066b;
    }

    public int hashCode() {
        return (((d().hashCode() * 31) + g().hashCode()) * 31) + Integer.hashCode(this.f48068d);
    }

    public final int k() {
        return this.f48068d;
    }

    public final pk.k l() {
        return this.f48067c;
    }

    public String toString() {
        return h(false) + " (Kotlin reflection is not available)";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m0(pk.d classifier, List<pk.l> arguments, boolean z10) {
        this(classifier, arguments, null, z10 ? 1 : 0);
        r.g(classifier, "classifier");
        r.g(arguments, "arguments");
    }
}
