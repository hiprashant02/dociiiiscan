package pk;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.r;
import kotlin.reflect.KVariance;
/* compiled from: KTypeProjection.kt */
/* loaded from: classes5.dex */
public final class l {

    /* renamed from: c  reason: collision with root package name */
    public static final a f50342c = new a(null);

    /* renamed from: d  reason: collision with root package name */
    public static final l f50343d = new l(null, null);

    /* renamed from: a  reason: collision with root package name */
    private final KVariance f50344a;

    /* renamed from: b  reason: collision with root package name */
    private final k f50345b;

    /* compiled from: KTypeProjection.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final l a(k type) {
            r.g(type, "type");
            return new l(KVariance.INVARIANT, type);
        }
    }

    /* compiled from: KTypeProjection.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f50346a;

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
            f50346a = iArr;
        }
    }

    public l(KVariance kVariance, k kVar) {
        boolean z10;
        boolean z11;
        String str;
        this.f50344a = kVariance;
        this.f50345b = kVar;
        if (kVariance == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (kVar == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!(z10 == z11)) {
            if (kVariance == null) {
                str = "Star projection must have no type specified.";
            } else {
                str = "The projection variance " + kVariance + " requires type to be specified.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    public final k a() {
        return this.f50345b;
    }

    public final KVariance b() {
        return this.f50344a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f50344a == lVar.f50344a && r.b(this.f50345b, lVar.f50345b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        KVariance kVariance = this.f50344a;
        int i10 = 0;
        if (kVariance == null) {
            hashCode = 0;
        } else {
            hashCode = kVariance.hashCode();
        }
        int i11 = hashCode * 31;
        k kVar = this.f50345b;
        if (kVar != null) {
            i10 = kVar.hashCode();
        }
        return i11 + i10;
    }

    public String toString() {
        int i10;
        KVariance kVariance = this.f50344a;
        if (kVariance == null) {
            i10 = -1;
        } else {
            i10 = b.f50346a[kVariance.ordinal()];
        }
        if (i10 != -1) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        return "out " + this.f50345b;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "in " + this.f50345b;
            }
            return String.valueOf(this.f50345b);
        }
        return "*";
    }
}
