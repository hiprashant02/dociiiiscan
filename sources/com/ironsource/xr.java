package com.ironsource;
/* loaded from: classes4.dex */
public final class xr {

    /* renamed from: a  reason: collision with root package name */
    private final nr f28400a;

    /* renamed from: b  reason: collision with root package name */
    private final tr f28401b;

    public xr(nr error) {
        kotlin.jvm.internal.r.g(error, "error");
        this.f28400a = error;
        this.f28401b = null;
    }

    public final nr a() {
        return this.f28400a;
    }

    public final tr b() {
        return this.f28401b;
    }

    public final boolean c() {
        tr trVar;
        if (this.f28400a != null || (trVar = this.f28401b) == null) {
            return false;
        }
        return trVar.c().p();
    }

    public xr(tr sdkInitResponse) {
        kotlin.jvm.internal.r.g(sdkInitResponse, "sdkInitResponse");
        this.f28401b = sdkInitResponse;
        this.f28400a = null;
    }
}
