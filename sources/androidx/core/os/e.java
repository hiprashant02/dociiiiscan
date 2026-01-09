package androidx.core.os;

import android.os.CancellationSignal;
/* compiled from: CancellationSignal.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private boolean f4680a;

    /* renamed from: b  reason: collision with root package name */
    private b f4681b;

    /* renamed from: c  reason: collision with root package name */
    private Object f4682c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f4683d;

    /* compiled from: CancellationSignal.java */
    /* loaded from: classes.dex */
    static class a {
        static void a(Object obj) {
            ((CancellationSignal) obj).cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    /* compiled from: CancellationSignal.java */
    /* loaded from: classes.dex */
    public interface b {
        void onCancel();
    }

    private void d() {
        while (this.f4683d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            if (this.f4680a) {
                return;
            }
            this.f4680a = true;
            this.f4683d = true;
            b bVar = this.f4681b;
            Object obj = this.f4682c;
            if (bVar != null) {
                try {
                    bVar.onCancel();
                } catch (Throwable th2) {
                    synchronized (this) {
                        this.f4683d = false;
                        notifyAll();
                        throw th2;
                    }
                }
            }
            if (obj != null) {
                a.a(obj);
            }
            synchronized (this) {
                this.f4683d = false;
                notifyAll();
            }
        }
    }

    public Object b() {
        Object obj;
        synchronized (this) {
            if (this.f4682c == null) {
                CancellationSignal b10 = a.b();
                this.f4682c = b10;
                if (this.f4680a) {
                    a.a(b10);
                }
            }
            obj = this.f4682c;
        }
        return obj;
    }

    public void c(b bVar) {
        synchronized (this) {
            d();
            if (this.f4681b == bVar) {
                return;
            }
            this.f4681b = bVar;
            if (this.f4680a && bVar != null) {
                bVar.onCancel();
            }
        }
    }
}
