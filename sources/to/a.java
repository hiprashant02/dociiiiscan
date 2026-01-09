package to;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AsyncPoster.java */
/* loaded from: classes5.dex */
public class a implements Runnable, k {

    /* renamed from: a  reason: collision with root package name */
    private final j f53165a = new j();

    /* renamed from: b  reason: collision with root package name */
    private final c f53166b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(c cVar) {
        this.f53166b = cVar;
    }

    @Override // to.k
    public void a(p pVar, Object obj) {
        this.f53165a.a(i.a(pVar, obj));
        this.f53166b.e().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        i b10 = this.f53165a.b();
        if (b10 != null) {
            this.f53166b.h(b10);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
