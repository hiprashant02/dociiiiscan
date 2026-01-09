package androidx.camera.lifecycle;

import androidx.camera.core.CameraControl;
import androidx.camera.core.UseCase;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.n;
import androidx.camera.core.s;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k;
import androidx.lifecycle.l;
import androidx.lifecycle.v;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class LifecycleCamera implements k, n {

    /* renamed from: b  reason: collision with root package name */
    private final l f3447b;

    /* renamed from: c  reason: collision with root package name */
    private final CameraUseCaseAdapter f3448c;

    /* renamed from: a  reason: collision with root package name */
    private final Object f3446a = new Object();

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f3449d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f3450e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f3451f = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LifecycleCamera(l lVar, CameraUseCaseAdapter cameraUseCaseAdapter) {
        this.f3447b = lVar;
        this.f3448c = cameraUseCaseAdapter;
        if (lVar.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
            cameraUseCaseAdapter.q();
        } else {
            cameraUseCaseAdapter.A();
        }
        lVar.getLifecycle().a(this);
    }

    @Override // androidx.camera.core.n
    public CameraControl b() {
        return this.f3448c.b();
    }

    @Override // androidx.camera.core.n
    public s c() {
        return this.f3448c.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(Collection<UseCase> collection) {
        synchronized (this.f3446a) {
            this.f3448c.l(collection);
        }
    }

    @v(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(l lVar) {
        synchronized (this.f3446a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f3448c;
            cameraUseCaseAdapter.Z(cameraUseCaseAdapter.J());
        }
    }

    @v(Lifecycle.Event.ON_PAUSE)
    public void onPause(l lVar) {
        this.f3448c.g(false);
    }

    @v(Lifecycle.Event.ON_RESUME)
    public void onResume(l lVar) {
        this.f3448c.g(true);
    }

    @v(Lifecycle.Event.ON_START)
    public void onStart(l lVar) {
        synchronized (this.f3446a) {
            if (!this.f3450e && !this.f3451f) {
                this.f3448c.q();
                this.f3449d = true;
            }
        }
    }

    @v(Lifecycle.Event.ON_STOP)
    public void onStop(l lVar) {
        synchronized (this.f3446a) {
            if (!this.f3450e && !this.f3451f) {
                this.f3448c.A();
                this.f3449d = false;
            }
        }
    }

    public CameraUseCaseAdapter q() {
        return this.f3448c;
    }

    public l r() {
        l lVar;
        synchronized (this.f3446a) {
            lVar = this.f3447b;
        }
        return lVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s s() {
        return this.f3448c.G();
    }

    public List<UseCase> t() {
        List<UseCase> unmodifiableList;
        synchronized (this.f3446a) {
            unmodifiableList = Collections.unmodifiableList(this.f3448c.J());
        }
        return unmodifiableList;
    }

    public boolean u(UseCase useCase) {
        boolean contains;
        synchronized (this.f3446a) {
            contains = this.f3448c.J().contains(useCase);
        }
        return contains;
    }

    public void v() {
        synchronized (this.f3446a) {
            if (this.f3450e) {
                return;
            }
            onStop(this.f3447b);
            this.f3450e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        synchronized (this.f3446a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f3448c;
            cameraUseCaseAdapter.Z(cameraUseCaseAdapter.J());
        }
    }

    public void x() {
        synchronized (this.f3446a) {
            if (!this.f3450e) {
                return;
            }
            this.f3450e = false;
            if (this.f3447b.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
                onStart(this.f3447b);
            }
        }
    }
}
