package zk;

import sk.j0;
/* compiled from: Tasks.kt */
/* loaded from: classes5.dex */
public final class j extends g {

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f56818c;

    public j(Runnable runnable, long j10, h hVar) {
        super(j10, hVar);
        this.f56818c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f56818c.run();
        } finally {
            this.f56816b.a();
        }
    }

    public String toString() {
        return "Task[" + j0.a(this.f56818c) + '@' + j0.b(this.f56818c) + ", " + this.f56815a + ", " + this.f56816b + ']';
    }
}
