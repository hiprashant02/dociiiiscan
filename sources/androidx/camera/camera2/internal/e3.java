package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.e3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CaptureSessionRepository.java */
/* loaded from: classes.dex */
public class e3 {

    /* renamed from: a  reason: collision with root package name */
    final Executor f2242a;

    /* renamed from: b  reason: collision with root package name */
    final Object f2243b = new Object();

    /* renamed from: c  reason: collision with root package name */
    final Set<q4> f2244c = new LinkedHashSet();

    /* renamed from: d  reason: collision with root package name */
    final Set<q4> f2245d = new LinkedHashSet();

    /* renamed from: e  reason: collision with root package name */
    final Set<q4> f2246e = new LinkedHashSet();

    /* renamed from: f  reason: collision with root package name */
    private final CameraDevice.StateCallback f2247f = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public e3(Executor executor) {
        this.f2242a = executor;
    }

    private void a(q4 q4Var) {
        q4 next;
        Iterator<q4> it2 = f().iterator();
        while (it2.hasNext() && (next = it2.next()) != q4Var) {
            next.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Set<q4> set) {
        for (q4 q4Var : set) {
            q4Var.d().q(q4Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CameraDevice.StateCallback c() {
        return this.f2247f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<q4> d() {
        ArrayList arrayList;
        synchronized (this.f2243b) {
            arrayList = new ArrayList(this.f2244c);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<q4> e() {
        ArrayList arrayList;
        synchronized (this.f2243b) {
            arrayList = new ArrayList(this.f2246e);
        }
        return arrayList;
    }

    List<q4> f() {
        ArrayList arrayList;
        synchronized (this.f2243b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(e());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(q4 q4Var) {
        synchronized (this.f2243b) {
            this.f2244c.remove(q4Var);
            this.f2245d.remove(q4Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(q4 q4Var) {
        synchronized (this.f2243b) {
            this.f2245d.add(q4Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(q4 q4Var) {
        a(q4Var);
        synchronized (this.f2243b) {
            this.f2246e.remove(q4Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(q4 q4Var) {
        synchronized (this.f2243b) {
            this.f2244c.add(q4Var);
            this.f2246e.remove(q4Var);
        }
        a(q4Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(q4 q4Var) {
        synchronized (this.f2243b) {
            this.f2246e.add(q4Var);
        }
    }

    /* compiled from: CaptureSessionRepository.java */
    /* loaded from: classes.dex */
    class a extends CameraDevice.StateCallback {
        a() {
        }

        private void c() {
            List<q4> f10;
            synchronized (e3.this.f2243b) {
                f10 = e3.this.f();
                e3.this.f2246e.clear();
                e3.this.f2244c.clear();
                e3.this.f2245d.clear();
            }
            for (q4 q4Var : f10) {
                q4Var.e();
            }
        }

        private void d(final int i10) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (e3.this.f2243b) {
                linkedHashSet.addAll(e3.this.f2246e);
                linkedHashSet.addAll(e3.this.f2244c);
            }
            e3.this.f2242a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.c3
                @Override // java.lang.Runnable
                public final void run() {
                    e3.a.f(linkedHashSet, i10);
                }
            });
        }

        private void e() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (e3.this.f2243b) {
                linkedHashSet.addAll(e3.this.f2246e);
                linkedHashSet.addAll(e3.this.f2244c);
            }
            e3.this.f2242a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.d3
                @Override // java.lang.Runnable
                public final void run() {
                    e3.b(linkedHashSet);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void f(LinkedHashSet linkedHashSet, int i10) {
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                ((q4) it2.next()).f(i10);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            e();
            d(i10);
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }
}
