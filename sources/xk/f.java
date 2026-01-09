package xk;
/* compiled from: Scopes.kt */
/* loaded from: classes5.dex */
public final class f implements sk.g0 {

    /* renamed from: a  reason: collision with root package name */
    private final bk.i f54892a;

    public f(bk.i iVar) {
        this.f54892a = iVar;
    }

    @Override // sk.g0
    public bk.i q() {
        return this.f54892a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + q() + ')';
    }
}
