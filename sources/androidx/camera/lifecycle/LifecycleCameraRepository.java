package androidx.camera.lifecycle;

import androidx.camera.core.UseCase;
import androidx.camera.core.impl.z1;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.o;
import androidx.camera.core.u2;
import androidx.core.util.i;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k;
import androidx.lifecycle.l;
import androidx.lifecycle.v;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class LifecycleCameraRepository {

    /* renamed from: a  reason: collision with root package name */
    private final Object f3452a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Map<a, LifecycleCamera> f3453b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<LifecycleCameraRepositoryObserver, Set<a>> f3454c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final ArrayDeque<l> f3455d = new ArrayDeque<>();

    /* renamed from: e  reason: collision with root package name */
    w.a f3456e;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LifecycleCameraRepositoryObserver implements k {

        /* renamed from: a  reason: collision with root package name */
        private final LifecycleCameraRepository f3457a;

        /* renamed from: b  reason: collision with root package name */
        private final l f3458b;

        LifecycleCameraRepositoryObserver(l lVar, LifecycleCameraRepository lifecycleCameraRepository) {
            this.f3458b = lVar;
            this.f3457a = lifecycleCameraRepository;
        }

        l b() {
            return this.f3458b;
        }

        @v(Lifecycle.Event.ON_DESTROY)
        public void onDestroy(l lVar) {
            this.f3457a.l(lVar);
        }

        @v(Lifecycle.Event.ON_START)
        public void onStart(l lVar) {
            this.f3457a.h(lVar);
        }

        @v(Lifecycle.Event.ON_STOP)
        public void onStop(l lVar) {
            this.f3457a.i(lVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class a {
        static a a(l lVar, CameraUseCaseAdapter.a aVar) {
            return new androidx.camera.lifecycle.a(lVar, aVar);
        }

        public abstract CameraUseCaseAdapter.a b();

        public abstract l c();
    }

    private LifecycleCameraRepositoryObserver d(l lVar) {
        synchronized (this.f3452a) {
            for (LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver : this.f3454c.keySet()) {
                if (lVar.equals(lifecycleCameraRepositoryObserver.b())) {
                    return lifecycleCameraRepositoryObserver;
                }
            }
            return null;
        }
    }

    private boolean f(l lVar) {
        synchronized (this.f3452a) {
            LifecycleCameraRepositoryObserver d10 = d(lVar);
            if (d10 == null) {
                return false;
            }
            for (a aVar : this.f3454c.get(d10)) {
                if (!((LifecycleCamera) i.g(this.f3453b.get(aVar))).t().isEmpty()) {
                    return true;
                }
            }
            return false;
        }
    }

    private void g(LifecycleCamera lifecycleCamera) {
        Set<a> hashSet;
        synchronized (this.f3452a) {
            l r10 = lifecycleCamera.r();
            a a10 = a.a(r10, CameraUseCaseAdapter.B((z1) lifecycleCamera.c(), (z1) lifecycleCamera.s()));
            LifecycleCameraRepositoryObserver d10 = d(r10);
            if (d10 != null) {
                hashSet = this.f3454c.get(d10);
            } else {
                hashSet = new HashSet<>();
            }
            hashSet.add(a10);
            this.f3453b.put(a10, lifecycleCamera);
            if (d10 == null) {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver = new LifecycleCameraRepositoryObserver(r10, this);
                this.f3454c.put(lifecycleCameraRepositoryObserver, hashSet);
                r10.getLifecycle().a(lifecycleCameraRepositoryObserver);
            }
        }
    }

    private void j(l lVar) {
        synchronized (this.f3452a) {
            LifecycleCameraRepositoryObserver d10 = d(lVar);
            if (d10 == null) {
                return;
            }
            for (a aVar : this.f3454c.get(d10)) {
                ((LifecycleCamera) i.g(this.f3453b.get(aVar))).v();
            }
        }
    }

    private void m(l lVar) {
        synchronized (this.f3452a) {
            for (a aVar : this.f3454c.get(d(lVar))) {
                LifecycleCamera lifecycleCamera = this.f3453b.get(aVar);
                if (!((LifecycleCamera) i.g(lifecycleCamera)).t().isEmpty()) {
                    lifecycleCamera.x();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(LifecycleCamera lifecycleCamera, u2 u2Var, List<o> list, Collection<UseCase> collection, w.a aVar) {
        boolean z10;
        synchronized (this.f3452a) {
            if (!collection.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.a(z10);
            this.f3456e = aVar;
            l r10 = lifecycleCamera.r();
            LifecycleCameraRepositoryObserver d10 = d(r10);
            if (d10 == null) {
                return;
            }
            Set<a> set = this.f3454c.get(d10);
            w.a aVar2 = this.f3456e;
            if (aVar2 == null || aVar2.c() != 2) {
                for (a aVar3 : set) {
                    LifecycleCamera lifecycleCamera2 = (LifecycleCamera) i.g(this.f3453b.get(aVar3));
                    if (!lifecycleCamera2.equals(lifecycleCamera) && !lifecycleCamera2.t().isEmpty()) {
                        throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                    }
                }
            }
            try {
                lifecycleCamera.q().d0(u2Var);
                lifecycleCamera.q().b0(list);
                lifecycleCamera.l(collection);
                if (r10.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
                    h(r10);
                }
            } catch (CameraUseCaseAdapter.CameraException e10) {
                throw new IllegalArgumentException(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LifecycleCamera b(l lVar, CameraUseCaseAdapter cameraUseCaseAdapter) {
        boolean z10;
        synchronized (this.f3452a) {
            if (this.f3453b.get(a.a(lVar, cameraUseCaseAdapter.D())) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.b(z10, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
            LifecycleCamera lifecycleCamera = new LifecycleCamera(lVar, cameraUseCaseAdapter);
            if (cameraUseCaseAdapter.J().isEmpty()) {
                lifecycleCamera.v();
            }
            if (lVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
                return lifecycleCamera;
            }
            g(lifecycleCamera);
            return lifecycleCamera;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LifecycleCamera c(l lVar, CameraUseCaseAdapter.a aVar) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f3452a) {
            lifecycleCamera = this.f3453b.get(a.a(lVar, aVar));
        }
        return lifecycleCamera;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Collection<LifecycleCamera> e() {
        Collection<LifecycleCamera> unmodifiableCollection;
        synchronized (this.f3452a) {
            unmodifiableCollection = Collections.unmodifiableCollection(this.f3453b.values());
        }
        return unmodifiableCollection;
    }

    void h(l lVar) {
        synchronized (this.f3452a) {
            if (!f(lVar)) {
                return;
            }
            if (this.f3455d.isEmpty()) {
                this.f3455d.push(lVar);
            } else {
                w.a aVar = this.f3456e;
                if (aVar == null || aVar.c() != 2) {
                    l peek = this.f3455d.peek();
                    if (!lVar.equals(peek)) {
                        j(peek);
                        this.f3455d.remove(lVar);
                        this.f3455d.push(lVar);
                    }
                }
            }
            m(lVar);
        }
    }

    void i(l lVar) {
        synchronized (this.f3452a) {
            this.f3455d.remove(lVar);
            j(lVar);
            if (!this.f3455d.isEmpty()) {
                m(this.f3455d.peek());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        synchronized (this.f3452a) {
            for (a aVar : this.f3453b.keySet()) {
                LifecycleCamera lifecycleCamera = this.f3453b.get(aVar);
                lifecycleCamera.w();
                i(lifecycleCamera.r());
            }
        }
    }

    void l(l lVar) {
        synchronized (this.f3452a) {
            LifecycleCameraRepositoryObserver d10 = d(lVar);
            if (d10 == null) {
                return;
            }
            i(lVar);
            for (a aVar : this.f3454c.get(d10)) {
                this.f3453b.remove(aVar);
            }
            this.f3454c.remove(d10);
            d10.b().getLifecycle().d(d10);
        }
    }
}
