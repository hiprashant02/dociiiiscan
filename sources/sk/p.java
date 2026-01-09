package sk;
/* compiled from: CancellableContinuation.kt */
/* loaded from: classes5.dex */
public final class p {
    public static final void a(m<?> mVar, v0 v0Var) {
        mVar.l(new w0(v0Var));
    }

    public static final <T> n<T> b(bk.e<? super T> eVar) {
        if (!(eVar instanceof xk.i)) {
            return new n<>(eVar, 1);
        }
        n<T> i10 = ((xk.i) eVar).i();
        if (i10 != null) {
            if (!i10.M()) {
                i10 = null;
            }
            if (i10 != null) {
                return i10;
            }
        }
        return new n<>(eVar, 2);
    }
}
