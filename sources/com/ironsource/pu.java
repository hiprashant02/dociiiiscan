package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.ironsource.zt;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public final class pu implements zt.c, zt.d, zt.b {

    /* renamed from: a */
    private final WeakReference<TestSuiteActivity> f26736a;

    /* renamed from: b */
    private final Handler f26737b;

    /* renamed from: c */
    private RelativeLayout f26738c;

    /* renamed from: d */
    private IronSourceBannerLayout f26739d;

    public pu(TestSuiteActivity activity, Handler handler) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(handler, "handler");
        this.f26736a = new WeakReference<>(activity);
        this.f26737b = handler;
    }

    private final RelativeLayout a(TestSuiteActivity testSuiteActivity) {
        RelativeLayout relativeLayout = new RelativeLayout(testSuiteActivity);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        return relativeLayout;
    }

    private final TestSuiteActivity f() {
        return this.f26736a.get();
    }

    @Override // com.ironsource.zt.d
    public void d() {
        mu.f26240a.b((Activity) this.f26736a.get());
    }

    @Override // com.ironsource.zt.c
    public boolean e() {
        return mu.f26240a.e();
    }

    @Override // com.ironsource.zt.b
    public void a(double d10) {
        TestSuiteActivity f10;
        if (this.f26738c != null || (f10 = f()) == null) {
            return;
        }
        IronSourceBannerLayout ironSourceBannerLayout = this.f26739d;
        if (ironSourceBannerLayout != null) {
            ironSourceBannerLayout.setLayoutParams(ru.f26952a.a((Context) f10));
        }
        this.f26738c = a(f10);
        this.f26737b.post(new o00(this, f10));
    }

    @Override // com.ironsource.zt.b
    public void b() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f26739d;
        if (ironSourceBannerLayout != null) {
            mu.f26240a.a(ironSourceBannerLayout);
        }
        this.f26737b.post(new n00(this));
        this.f26739d = null;
    }

    @Override // com.ironsource.zt.c
    public void c() {
        mu.f26240a.a((Activity) this.f26736a.get());
    }

    @Override // com.ironsource.zt.c
    public void a(fu loadAdConfig) {
        kotlin.jvm.internal.r.g(loadAdConfig, "loadAdConfig");
        mu muVar = mu.f26240a;
        muVar.a(IronSource.AD_UNIT.INTERSTITIAL, loadAdConfig);
        muVar.g();
    }

    @Override // com.ironsource.zt.d
    public void b(fu loadAdConfig) {
        kotlin.jvm.internal.r.g(loadAdConfig, "loadAdConfig");
        mu muVar = mu.f26240a;
        muVar.a(IronSource.AD_UNIT.REWARDED_VIDEO, loadAdConfig);
        muVar.h();
    }

    @Override // com.ironsource.zt.b
    public void a(fu loadAdConfig, String description, int i10, int i11) {
        kotlin.jvm.internal.r.g(loadAdConfig, "loadAdConfig");
        kotlin.jvm.internal.r.g(description, "description");
        b();
        mu muVar = mu.f26240a;
        muVar.a(IronSource.AD_UNIT.BANNER, loadAdConfig);
        TestSuiteActivity f10 = f();
        if (f10 != null) {
            IronSourceBannerLayout a10 = muVar.a(f10, muVar.a(description, i10, i11));
            this.f26739d = a10;
            muVar.b(a10);
        }
    }

    public static final void a(pu this$0) {
        RelativeLayout container;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        RelativeLayout relativeLayout = this$0.f26738c;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        TestSuiteActivity f10 = this$0.f();
        if (f10 != null && (container = f10.getContainer()) != null) {
            container.removeView(this$0.f26738c);
        }
        this$0.f26738c = null;
    }

    public static final void a(pu this$0, TestSuiteActivity testSuiteActivity) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        RelativeLayout relativeLayout = this$0.f26738c;
        if (relativeLayout != null) {
            relativeLayout.addView(this$0.f26739d);
        }
        testSuiteActivity.getContainer().addView(this$0.f26738c);
    }

    @Override // com.ironsource.zt.d
    public boolean a() {
        return mu.f26240a.f();
    }
}
