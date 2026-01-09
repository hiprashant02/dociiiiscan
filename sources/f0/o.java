package f0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f42396a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f42397b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f42398c;

    public /* synthetic */ o(t tVar, Runnable runnable, Runnable runnable2) {
        this.f42396a = tVar;
        this.f42397b = runnable;
        this.f42398c = runnable2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42396a.x(this.f42397b, this.f42398c);
    }
}
