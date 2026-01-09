package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;
/* compiled from: ThumbnailRequestCoordinator.java */
/* loaded from: classes.dex */
public class j implements RequestCoordinator, e {

    /* renamed from: a  reason: collision with root package name */
    private final RequestCoordinator f10007a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f10008b;

    /* renamed from: c  reason: collision with root package name */
    private volatile e f10009c;

    /* renamed from: d  reason: collision with root package name */
    private volatile e f10010d;

    /* renamed from: e  reason: collision with root package name */
    private RequestCoordinator.RequestState f10011e;

    /* renamed from: f  reason: collision with root package name */
    private RequestCoordinator.RequestState f10012f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10013g;

    public j(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f10011e = requestState;
        this.f10012f = requestState;
        this.f10008b = obj;
        this.f10007a = requestCoordinator;
    }

    private boolean k() {
        RequestCoordinator requestCoordinator = this.f10007a;
        if (requestCoordinator != null && !requestCoordinator.j(this)) {
            return false;
        }
        return true;
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f10007a;
        if (requestCoordinator != null && !requestCoordinator.c(this)) {
            return false;
        }
        return true;
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f10007a;
        if (requestCoordinator != null && !requestCoordinator.d(this)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.e
    public boolean a() {
        boolean z10;
        synchronized (this.f10008b) {
            if (!this.f10010d.a() && !this.f10009c.a()) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean b() {
        boolean z10;
        synchronized (this.f10008b) {
            if (this.f10011e == RequestCoordinator.RequestState.SUCCESS) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean c(e eVar) {
        boolean z10;
        synchronized (this.f10008b) {
            if (l() && eVar.equals(this.f10009c) && !a()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        synchronized (this.f10008b) {
            this.f10013g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f10011e = requestState;
            this.f10012f = requestState;
            this.f10010d.clear();
            this.f10009c.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(e eVar) {
        boolean z10;
        synchronized (this.f10008b) {
            if (m() && (eVar.equals(this.f10009c) || this.f10011e != RequestCoordinator.RequestState.SUCCESS)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void e(e eVar) {
        synchronized (this.f10008b) {
            if (!eVar.equals(this.f10009c)) {
                this.f10012f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.f10011e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.f10007a;
            if (requestCoordinator != null) {
                requestCoordinator.e(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean f() {
        boolean z10;
        synchronized (this.f10008b) {
            if (this.f10011e == RequestCoordinator.RequestState.CLEARED) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void g(e eVar) {
        synchronized (this.f10008b) {
            if (eVar.equals(this.f10010d)) {
                this.f10012f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.f10011e = RequestCoordinator.RequestState.SUCCESS;
            RequestCoordinator requestCoordinator = this.f10007a;
            if (requestCoordinator != null) {
                requestCoordinator.g(this);
            }
            if (!this.f10012f.isComplete()) {
                this.f10010d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator requestCoordinator;
        synchronized (this.f10008b) {
            RequestCoordinator requestCoordinator2 = this.f10007a;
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
        if (!(eVar instanceof j)) {
            return false;
        }
        j jVar = (j) eVar;
        if (this.f10009c == null) {
            if (jVar.f10009c != null) {
                return false;
            }
        } else if (!this.f10009c.h(jVar.f10009c)) {
            return false;
        }
        if (this.f10010d == null) {
            if (jVar.f10010d != null) {
                return false;
            }
        } else if (!this.f10010d.h(jVar.f10010d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.e
    public void i() {
        synchronized (this.f10008b) {
            this.f10013g = true;
            if (this.f10011e != RequestCoordinator.RequestState.SUCCESS) {
                RequestCoordinator.RequestState requestState = this.f10012f;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f10012f = requestState2;
                    this.f10010d.i();
                }
            }
            if (this.f10013g) {
                RequestCoordinator.RequestState requestState3 = this.f10011e;
                RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                if (requestState3 != requestState4) {
                    this.f10011e = requestState4;
                    this.f10009c.i();
                }
            }
            this.f10013g = false;
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f10008b) {
            if (this.f10011e == RequestCoordinator.RequestState.RUNNING) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean j(e eVar) {
        boolean z10;
        synchronized (this.f10008b) {
            if (k() && eVar.equals(this.f10009c) && this.f10011e != RequestCoordinator.RequestState.PAUSED) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    public void n(e eVar, e eVar2) {
        this.f10009c = eVar;
        this.f10010d = eVar2;
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        synchronized (this.f10008b) {
            if (!this.f10012f.isComplete()) {
                this.f10012f = RequestCoordinator.RequestState.PAUSED;
                this.f10010d.pause();
            }
            if (!this.f10011e.isComplete()) {
                this.f10011e = RequestCoordinator.RequestState.PAUSED;
                this.f10009c.pause();
            }
        }
    }
}
