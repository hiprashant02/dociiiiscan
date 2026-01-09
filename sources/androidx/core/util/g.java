package androidx.core.util;
/* compiled from: Pools.java */
/* loaded from: classes.dex */
public class g<T> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Object[] f4797a;

    /* renamed from: b  reason: collision with root package name */
    private int f4798b;

    public g(int i10) {
        if (i10 > 0) {
            this.f4797a = new Object[i10];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    private boolean c(T t10) {
        for (int i10 = 0; i10 < this.f4798b; i10++) {
            if (this.f4797a[i10] == t10) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.util.f
    public boolean a(T t10) {
        if (!c(t10)) {
            int i10 = this.f4798b;
            Object[] objArr = this.f4797a;
            if (i10 < objArr.length) {
                objArr[i10] = t10;
                this.f4798b = i10 + 1;
                return true;
            }
            return false;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    @Override // androidx.core.util.f
    public T b() {
        int i10 = this.f4798b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f4797a;
        T t10 = (T) objArr[i11];
        objArr[i11] = null;
        this.f4798b = i10 - 1;
        return t10;
    }
}
