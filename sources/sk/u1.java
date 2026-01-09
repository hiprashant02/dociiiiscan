package sk;
/* compiled from: JobSupport.kt */
/* loaded from: classes5.dex */
public abstract class u1 extends z implements v0, j1 {

    /* renamed from: d  reason: collision with root package name */
    public v1 f52577d;

    public final void A(v1 v1Var) {
        this.f52577d = v1Var;
    }

    @Override // sk.j1
    public boolean d() {
        return true;
    }

    @Override // sk.j1
    public a2 e() {
        return null;
    }

    @Override // sk.v0
    public void g() {
        z().A0(this);
    }

    @Override // xk.r
    public String toString() {
        return j0.a(this) + '@' + j0.b(this) + "[job@" + j0.b(z()) + ']';
    }

    public final v1 z() {
        v1 v1Var = this.f52577d;
        if (v1Var != null) {
            return v1Var;
        }
        kotlin.jvm.internal.r.x("job");
        return null;
    }
}
