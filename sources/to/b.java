package to;

import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BackgroundPoster.java */
/* loaded from: classes5.dex */
public final class b implements Runnable, k {

    /* renamed from: a  reason: collision with root package name */
    private final j f53167a = new j();

    /* renamed from: b  reason: collision with root package name */
    private final c f53168b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f53169c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(c cVar) {
        this.f53168b = cVar;
    }

    @Override // to.k
    public void a(p pVar, Object obj) {
        i a10 = i.a(pVar, obj);
        synchronized (this) {
            this.f53167a.a(a10);
            if (!this.f53169c) {
                this.f53169c = true;
                this.f53168b.e().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                i c10 = this.f53167a.c(1000);
                if (c10 == null) {
                    synchronized (this) {
                        c10 = this.f53167a.b();
                        if (c10 == null) {
                            return;
                        }
                    }
                }
                this.f53168b.h(c10);
            } catch (InterruptedException e10) {
                f f10 = this.f53168b.f();
                Level level = Level.WARNING;
                f10.a(level, Thread.currentThread().getName() + " was interruppted", e10);
                return;
            } finally {
                this.f53169c = false;
            }
        }
    }
}
