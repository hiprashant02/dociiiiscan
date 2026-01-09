package com.ironsource;

import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public final class lo implements ko {

    /* renamed from: a  reason: collision with root package name */
    private a6 f25208a;

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<c6> f25209b = new WeakReference<>(null);

    public final void a(a6 loadListener) {
        kotlin.jvm.internal.r.g(loadListener, "loadListener");
        this.f25208a = loadListener;
    }

    @Override // com.ironsource.ko
    public void onBannerClick() {
        c6 c6Var = this.f25209b.get();
        if (c6Var != null) {
            c6Var.onBannerClick();
        }
    }

    @Override // com.ironsource.ko
    public void onBannerLoadFail(String description) {
        kotlin.jvm.internal.r.g(description, "description");
        a6 a6Var = this.f25208a;
        if (a6Var != null) {
            a6Var.onBannerLoadFail(description);
        }
    }

    @Override // com.ironsource.ko
    public void onBannerLoadSuccess(sj adInstance, wg adContainer) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(adContainer, "adContainer");
        a6 a6Var = this.f25208a;
        if (a6Var != null) {
            a6Var.onBannerLoadSuccess(adInstance, adContainer);
        }
    }

    @Override // com.ironsource.ko
    public void onBannerShowSuccess() {
        c6 c6Var = this.f25209b.get();
        if (c6Var != null) {
            c6Var.onBannerShowSuccess();
        }
    }

    public final void a(c6 showListener) {
        kotlin.jvm.internal.r.g(showListener, "showListener");
        this.f25209b = new WeakReference<>(showListener);
    }

    @Override // com.ironsource.ko
    public void onBannerInitSuccess() {
    }

    @Override // com.ironsource.ko
    public void onBannerInitFailed(String str) {
    }
}
