package f0;
/* compiled from: Edge.java */
/* loaded from: classes.dex */
public class u<T> implements androidx.core.util.a<T> {

    /* renamed from: a  reason: collision with root package name */
    private androidx.core.util.a<T> f42443a;

    public void a(androidx.core.util.a<T> aVar) {
        this.f42443a = aVar;
    }

    @Override // androidx.core.util.a
    public void accept(T t10) {
        kotlin.jvm.internal.r.e(this.f42443a, "Listener is not set.");
        this.f42443a.accept(t10);
    }
}
