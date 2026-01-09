package bg;
/* compiled from: SimpleWaiter.java */
/* loaded from: classes4.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final Object f7679a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private boolean f7680b;

    public void a() {
        synchronized (this.f7679a) {
            this.f7680b = true;
            this.f7679a.notifyAll();
        }
    }

    public void b() {
        synchronized (this.f7679a) {
            if (this.f7680b) {
                return;
            }
            try {
                this.f7679a.wait();
            } catch (InterruptedException e10) {
                throw new RuntimeException(e10);
            }
        }
    }
}
