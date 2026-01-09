package androidx.camera.view;

import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.k1;
import androidx.camera.core.n1;
import androidx.camera.view.PreviewView;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PreviewStreamStateObserver.java */
/* loaded from: classes.dex */
public final class e implements k1.a<CameraInternal.State> {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.w f3514a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.lifecycle.t<PreviewView.StreamState> f3515b;

    /* renamed from: c  reason: collision with root package name */
    private PreviewView.StreamState f3516c;

    /* renamed from: d  reason: collision with root package name */
    private final m f3517d;

    /* renamed from: e  reason: collision with root package name */
    com.google.common.util.concurrent.f<Void> f3518e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f3519f = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewStreamStateObserver.java */
    /* loaded from: classes.dex */
    public class a implements z.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f3520a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ androidx.camera.core.s f3521b;

        a(List list, androidx.camera.core.s sVar) {
            this.f3520a = list;
            this.f3521b = sVar;
        }

        @Override // z.c
        public void a(Throwable th2) {
            e.this.f3518e = null;
            if (!this.f3520a.isEmpty()) {
                for (androidx.camera.core.impl.m mVar : this.f3520a) {
                    ((androidx.camera.core.impl.w) this.f3521b).h(mVar);
                }
                this.f3520a.clear();
            }
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r22) {
            e.this.f3518e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewStreamStateObserver.java */
    /* loaded from: classes.dex */
    public class b extends androidx.camera.core.impl.m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f3523a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ androidx.camera.core.s f3524b;

        b(c.a aVar, androidx.camera.core.s sVar) {
            this.f3523a = aVar;
            this.f3524b = sVar;
        }

        @Override // androidx.camera.core.impl.m
        public void b(int i10, androidx.camera.core.impl.o oVar) {
            this.f3523a.c(null);
            ((androidx.camera.core.impl.w) this.f3524b).h(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(androidx.camera.core.impl.w wVar, androidx.lifecycle.t<PreviewView.StreamState> tVar, m mVar) {
        this.f3514a = wVar;
        this.f3515b = tVar;
        this.f3517d = mVar;
        synchronized (this) {
            this.f3516c = tVar.f();
        }
    }

    private void e() {
        com.google.common.util.concurrent.f<Void> fVar = this.f3518e;
        if (fVar != null) {
            fVar.cancel(false);
            this.f3518e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.common.util.concurrent.f g(Void r12) {
        return this.f3517d.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void h(Void r12) {
        l(PreviewView.StreamState.STREAMING);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object i(androidx.camera.core.s sVar, List list, c.a aVar) {
        b bVar = new b(aVar, sVar);
        list.add(bVar);
        ((androidx.camera.core.impl.w) sVar).c(androidx.camera.core.impl.utils.executor.a.a(), bVar);
        return "waitForCaptureResult";
    }

    private void k(androidx.camera.core.s sVar) {
        l(PreviewView.StreamState.IDLE);
        ArrayList arrayList = new ArrayList();
        z.d d10 = z.d.a(m(sVar, arrayList)).e(new z.a() { // from class: androidx.camera.view.b
            @Override // z.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                com.google.common.util.concurrent.f g10;
                g10 = e.this.g((Void) obj);
                return g10;
            }
        }, androidx.camera.core.impl.utils.executor.a.a()).d(new m.a() { // from class: androidx.camera.view.c
            @Override // m.a
            public final Object apply(Object obj) {
                Void h10;
                h10 = e.this.h((Void) obj);
                return h10;
            }
        }, androidx.camera.core.impl.utils.executor.a.a());
        this.f3518e = d10;
        z.n.j(d10, new a(arrayList, sVar), androidx.camera.core.impl.utils.executor.a.a());
    }

    private com.google.common.util.concurrent.f<Void> m(final androidx.camera.core.s sVar, final List<androidx.camera.core.impl.m> list) {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.view.d
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object i10;
                i10 = e.this.i(sVar, list, aVar);
                return i10;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        e();
    }

    @Override // androidx.camera.core.impl.k1.a
    /* renamed from: j */
    public void a(CameraInternal.State state) {
        if (state != CameraInternal.State.CLOSING && state != CameraInternal.State.CLOSED && state != CameraInternal.State.RELEASING && state != CameraInternal.State.RELEASED) {
            if ((state == CameraInternal.State.OPENING || state == CameraInternal.State.OPEN || state == CameraInternal.State.PENDING_OPEN) && !this.f3519f) {
                k(this.f3514a);
                this.f3519f = true;
                return;
            }
            return;
        }
        l(PreviewView.StreamState.IDLE);
        if (this.f3519f) {
            this.f3519f = false;
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(PreviewView.StreamState streamState) {
        synchronized (this) {
            if (this.f3516c.equals(streamState)) {
                return;
            }
            this.f3516c = streamState;
            n1.a("StreamStateObserver", "Update Preview stream state to " + streamState);
            this.f3515b.m(streamState);
        }
    }

    @Override // androidx.camera.core.impl.k1.a
    public void onError(Throwable th2) {
        f();
        l(PreviewView.StreamState.IDLE);
    }
}
