package sk;
/* compiled from: CompletionState.kt */
/* loaded from: classes5.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    public final Object f52607a;

    /* renamed from: b  reason: collision with root package name */
    public final jk.l<Throwable, xj.e0> f52608b;

    /* JADX WARN: Multi-variable type inference failed */
    public y(Object obj, jk.l<? super Throwable, xj.e0> lVar) {
        this.f52607a = obj;
        this.f52608b = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (kotlin.jvm.internal.r.b(this.f52607a, yVar.f52607a) && kotlin.jvm.internal.r.b(this.f52608b, yVar.f52608b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Object obj = this.f52607a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return (hashCode * 31) + this.f52608b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f52607a + ", onCancellation=" + this.f52608b + ')';
    }
}
