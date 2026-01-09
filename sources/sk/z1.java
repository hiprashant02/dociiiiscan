package sk;
/* compiled from: MainCoroutineDispatcher.kt */
/* loaded from: classes5.dex */
public abstract class z1 extends d0 {
    public abstract z1 G0();

    /* JADX INFO: Access modifiers changed from: protected */
    public final String I0() {
        z1 z1Var;
        z1 c10 = u0.c();
        if (this == c10) {
            return "Dispatchers.Main";
        }
        try {
            z1Var = c10.G0();
        } catch (UnsupportedOperationException unused) {
            z1Var = null;
        }
        if (this != z1Var) {
            return null;
        }
        return "Dispatchers.Main.immediate";
    }

    @Override // sk.d0
    public String toString() {
        String I0 = I0();
        if (I0 == null) {
            return j0.a(this) + '@' + j0.b(this);
        }
        return I0;
    }
}
