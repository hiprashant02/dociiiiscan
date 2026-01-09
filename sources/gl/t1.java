package gl;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public abstract class t1<Array> {
    public static /* synthetic */ void c(t1 t1Var, int i10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                i10 = t1Var.d() + 1;
            }
            t1Var.b(i10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ensureCapacity");
    }

    public abstract Array a();

    public abstract void b(int i10);

    public abstract int d();
}
