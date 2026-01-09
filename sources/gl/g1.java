package gl;
/* compiled from: Tagged.kt */
/* loaded from: classes5.dex */
public abstract class g1 extends h2<String> {
    protected abstract String a0(String str, String str2);

    protected String b0(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return descriptor.f(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.h2
    /* renamed from: c0 */
    public final String X(el.f fVar, int i10) {
        kotlin.jvm.internal.r.g(fVar, "<this>");
        return d0(b0(fVar, i10));
    }

    protected final String d0(String nestedName) {
        kotlin.jvm.internal.r.g(nestedName, "nestedName");
        String W = W();
        if (W == null) {
            W = "";
        }
        return a0(W, nestedName);
    }
}
