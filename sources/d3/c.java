package d3;

import d3.m;
import java.util.Queue;
/* compiled from: BaseKeyPool.java */
/* loaded from: classes.dex */
abstract class c<T extends m> {

    /* renamed from: a  reason: collision with root package name */
    private final Queue<T> f41278a = t3.l.g(20);

    abstract T a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public T b() {
        T poll = this.f41278a.poll();
        if (poll == null) {
            return a();
        }
        return poll;
    }

    public void c(T t10) {
        if (this.f41278a.size() < 20) {
            this.f41278a.offer(t10);
        }
    }
}
