package m2;
/* compiled from: TaskCompletionSource.java */
/* loaded from: classes.dex */
public class f<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final e<TResult> f48686a = new e<>();

    public e<TResult> a() {
        return this.f48686a;
    }

    public void b() {
        if (e()) {
            return;
        }
        throw new IllegalStateException("Cannot cancel a completed task.");
    }

    public void c(Exception exc) {
        if (f(exc)) {
            return;
        }
        throw new IllegalStateException("Cannot set the error on a completed task.");
    }

    public void d(TResult tresult) {
        if (g(tresult)) {
            return;
        }
        throw new IllegalStateException("Cannot set the result of a completed task.");
    }

    public boolean e() {
        return this.f48686a.o();
    }

    public boolean f(Exception exc) {
        return this.f48686a.p(exc);
    }

    public boolean g(TResult tresult) {
        return this.f48686a.q(tresult);
    }
}
