package gl;
/* compiled from: Tagged.kt */
/* loaded from: classes5.dex */
public abstract class f1 extends g2<String> {
    protected abstract String Z(String str, String str2);

    protected String a0(el.f desc, int i10) {
        kotlin.jvm.internal.r.g(desc, "desc");
        return desc.f(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.g2
    /* renamed from: b0 */
    public final String V(el.f fVar, int i10) {
        kotlin.jvm.internal.r.g(fVar, "<this>");
        return c0(a0(fVar, i10));
    }

    protected final String c0(String nestedName) {
        kotlin.jvm.internal.r.g(nestedName, "nestedName");
        String U = U();
        if (U == null) {
            U = "";
        }
        return Z(U, nestedName);
    }
}
