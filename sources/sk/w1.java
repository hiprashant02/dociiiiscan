package sk;
/* compiled from: JobSupport.kt */
/* loaded from: classes5.dex */
public final class w1 {

    /* renamed from: a  reason: collision with root package name */
    private static final xk.g0 f52596a = new xk.g0("COMPLETING_ALREADY");

    /* renamed from: b  reason: collision with root package name */
    public static final xk.g0 f52597b = new xk.g0("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c  reason: collision with root package name */
    private static final xk.g0 f52598c = new xk.g0("COMPLETING_RETRY");

    /* renamed from: d  reason: collision with root package name */
    private static final xk.g0 f52599d = new xk.g0("TOO_LATE_TO_CANCEL");

    /* renamed from: e  reason: collision with root package name */
    private static final xk.g0 f52600e = new xk.g0("SEALED");

    /* renamed from: f  reason: collision with root package name */
    private static final x0 f52601f = new x0(false);

    /* renamed from: g  reason: collision with root package name */
    private static final x0 f52602g = new x0(true);

    public static final Object g(Object obj) {
        if (obj instanceof j1) {
            return new k1((j1) obj);
        }
        return obj;
    }

    public static final Object h(Object obj) {
        k1 k1Var;
        j1 j1Var;
        if (obj instanceof k1) {
            k1Var = (k1) obj;
        } else {
            k1Var = null;
        }
        if (k1Var != null && (j1Var = k1Var.f52547a) != null) {
            return j1Var;
        }
        return obj;
    }
}
