package g0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f42691a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f42692b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f42693c;

    public /* synthetic */ m(o oVar, Runnable runnable, Runnable runnable2) {
        this.f42691a = oVar;
        this.f42692b = runnable;
        this.f42693c = runnable2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42691a.r(this.f42692b, this.f42693c);
    }
}
