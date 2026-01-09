package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;
/* compiled from: ErrorRequestCoordinator.java */
/* loaded from: classes.dex */
public final class b implements RequestCoordinator, e {

    /* renamed from: a  reason: collision with root package name */
    private final Object f9990a;

    /* renamed from: b  reason: collision with root package name */
    private final RequestCoordinator f9991b;

    /* renamed from: c  reason: collision with root package name */
    private volatile e f9992c;

    /* renamed from: d  reason: collision with root package name */
    private volatile e f9993d;

    /* renamed from: e  reason: collision with root package name */
    private RequestCoordinator.RequestState f9994e;

    /* renamed from: f  reason: collision with root package name */
    private RequestCoordinator.RequestState f9995f;

    public b(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f9994e = requestState;
        this.f9995f = requestState;
        this.f9990a = obj;
        this.f9991b = requestCoordinator;
    }

    private boolean k(e eVar) {
        RequestCoordinator.RequestState requestState;
        RequestCoordinator.RequestState requestState2 = this.f9994e;
        RequestCoordinator.RequestState requestState3 = RequestCoordinator.RequestState.FAILED;
        if (requestState2 != requestState3) {
            return eVar.equals(this.f9992c);
        }
        if (eVar.equals(this.f9993d) && ((requestState = this.f9995f) == RequestCoordinator.RequestState.SUCCESS || requestState == requestState3)) {
            return true;
        }
        return false;
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f9991b;
        if (requestCoordinator != null && !requestCoordinator.j(this)) {
            return false;
        }
        return true;
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f9991b;
        if (requestCoordinator != null && !requestCoordinator.c(this)) {
            return false;
        }
        return true;
    }

    private boolean n() {
        RequestCoordinator requestCoordinator = this.f9991b;
        if (requestCoordinator != null && !requestCoordinator.d(this)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.e
    public boolean a() {
        boolean z10;
        synchronized (this.f9990a) {
            if (!this.f9992c.a() && !this.f9993d.a()) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean b() {
        boolean z10;
        synchronized (this.f9990a) {
            RequestCoordinator.RequestState requestState = this.f9994e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
            if (requestState != requestState2 && this.f9995f != requestState2) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean c(e eVar) {
        boolean z10;
        synchronized (this.f9990a) {
            if (m() && k(eVar)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        synchronized (this.f9990a) {
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f9994e = requestState;
            this.f9992c.clear();
            if (this.f9995f != requestState) {
                this.f9995f = requestState;
                this.f9993d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(e eVar) {
        boolean n10;
        synchronized (this.f9990a) {
            n10 = n();
        }
        return n10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void e(e eVar) {
        synchronized (this.f9990a) {
            if (!eVar.equals(this.f9993d)) {
                this.f9994e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestState = this.f9995f;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f9995f = requestState2;
                    this.f9993d.i();
                }
                return;
            }
            this.f9995f = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.f9991b;
            if (requestCoordinator != null) {
                requestCoordinator.e(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean f() {
        boolean z10;
        synchronized (this.f9990a) {
            RequestCoordinator.RequestState requestState = this.f9994e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
            if (requestState == requestState2 && this.f9995f == requestState2) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void g(e eVar) {
        synchronized (this.f9990a) {
            if (eVar.equals(this.f9992c)) {
                this.f9994e = RequestCoordinator.RequestState.SUCCESS;
            } else if (eVar.equals(this.f9993d)) {
                this.f9995f = RequestCoordinator.RequestState.SUCCESS;
            }
            RequestCoordinator requestCoordinator = this.f9991b;
            if (requestCoordinator != null) {
                requestCoordinator.g(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator requestCoordinator;
        synchronized (this.f9990a) {
            RequestCoordinator requestCoordinator2 = this.f9991b;
            if (requestCoordinator2 != null) {
                requestCoordinator = requestCoordinator2.getRoot();
            } else {
                requestCoordinator = this;
            }
        }
        return requestCoordinator;
    }

    @Override // com.bumptech.glide.request.e
    public boolean h(e eVar) {
        if (!(eVar instanceof b)) {
            return false;
        }
        b bVar = (b) eVar;
        if (!this.f9992c.h(bVar.f9992c) || !this.f9993d.h(bVar.f9993d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.e
    public void i() {
        synchronized (this.f9990a) {
            RequestCoordinator.RequestState requestState = this.f9994e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f9994e = requestState2;
                this.f9992c.i();
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f9990a) {
            RequestCoordinator.RequestState requestState = this.f9994e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2 && this.f9995f != requestState2) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean j(e eVar) {
        boolean z10;
        synchronized (this.f9990a) {
            if (l() && eVar.equals(this.f9992c)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    public void o(e eVar, e eVar2) {
        this.f9992c = eVar;
        this.f9993d = eVar2;
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        synchronized (this.f9990a) {
            RequestCoordinator.RequestState requestState = this.f9994e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState == requestState2) {
                this.f9994e = RequestCoordinator.RequestState.PAUSED;
                this.f9992c.pause();
            }
            if (this.f9995f == requestState2) {
                this.f9995f = RequestCoordinator.RequestState.PAUSED;
                this.f9993d.pause();
            }
        }
    }
}
