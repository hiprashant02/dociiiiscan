package x7;
/* compiled from: SimpleWaiter.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Object f54654a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private boolean f54655b;

    public void a() {
        synchronized (this.f54654a) {
            this.f54655b = true;
            this.f54654a.notifyAll();
        }
    }

    public void b() {
        synchronized (this.f54654a) {
            if (this.f54655b) {
                return;
            }
            try {
                this.f54654a.wait();
            } catch (InterruptedException e10) {
                throw new RuntimeException(e10);
            }
        }
    }
}
