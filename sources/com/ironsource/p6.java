package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.bi;
import com.ironsource.j3;
import com.ironsource.m3;
import com.ironsource.mediationsdk.IronSource;
import com.unity3d.ironsourceads.banner.BannerAdInfo;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public final class p6 implements c6 {

    /* renamed from: a */
    private final sj f26604a;

    /* renamed from: b */
    private final wg f26605b;

    /* renamed from: c */
    private final w4 f26606c;

    /* renamed from: d */
    private final q3 f26607d;

    /* renamed from: e */
    private final nn f26608e;

    /* renamed from: f */
    private final vu f26609f;

    /* renamed from: g */
    private final bi f26610g;

    /* renamed from: h */
    private final bi.a f26611h;

    /* renamed from: i */
    private BannerAdInfo f26612i;

    /* renamed from: j */
    private WeakReference<q6> f26613j;

    /* renamed from: k */
    private WeakReference<FrameLayout> f26614k;

    /* loaded from: classes4.dex */
    public static final class a implements View.OnAttachStateChangeListener {
        a() {
            p6.this = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v10) {
            kotlin.jvm.internal.r.g(v10, "v");
            ug size = p6.this.d().getSize();
            ((FrameLayout) v10).addView(p6.this.d(), 0, new FrameLayout.LayoutParams(size.c(), size.a(), 17));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v10) {
            kotlin.jvm.internal.r.g(v10, "v");
            ((FrameLayout) v10).removeAllViews();
        }
    }

    public p6(sj adInstance, wg container, w4 auctionDataReporter, q3 analytics, nn networkDestroyAPI, vu threadManager, bi sessionDepthService, bi.a sessionDepthServiceEditor) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(container, "container");
        kotlin.jvm.internal.r.g(auctionDataReporter, "auctionDataReporter");
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(networkDestroyAPI, "networkDestroyAPI");
        kotlin.jvm.internal.r.g(threadManager, "threadManager");
        kotlin.jvm.internal.r.g(sessionDepthService, "sessionDepthService");
        kotlin.jvm.internal.r.g(sessionDepthServiceEditor, "sessionDepthServiceEditor");
        this.f26604a = adInstance;
        this.f26605b = container;
        this.f26606c = auctionDataReporter;
        this.f26607d = analytics;
        this.f26608e = networkDestroyAPI;
        this.f26609f = threadManager;
        this.f26610g = sessionDepthService;
        this.f26611h = sessionDepthServiceEditor;
        String f10 = adInstance.f();
        kotlin.jvm.internal.r.f(f10, "adInstance.instanceId");
        String e10 = adInstance.e();
        kotlin.jvm.internal.r.f(e10, "adInstance.id");
        this.f26612i = new BannerAdInfo(f10, e10);
        this.f26613j = new WeakReference<>(null);
        this.f26614k = new WeakReference<>(null);
        lo loVar = new lo();
        adInstance.a(loVar);
        loVar.a(this);
    }

    private final a a() {
        return new a();
    }

    public final void b() {
        vu.a(this.f26609f, new zz(this), 0L, 2, null);
    }

    public final BannerAdInfo c() {
        return this.f26612i;
    }

    protected final void finalize() {
        b();
    }

    @Override // com.ironsource.c6
    public void onBannerClick() {
        j3.a.f24880a.a().a(this.f26607d);
        this.f26609f.a(new b00(this));
    }

    @Override // com.ironsource.c6
    public void onBannerShowSuccess() {
        bi biVar = this.f26610g;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        j3.a.f24880a.f(new m3.w(biVar.a(ad_unit))).a(this.f26607d);
        this.f26611h.b(ad_unit);
        this.f26606c.c("onBannerShowSuccess");
        this.f26609f.a(new a00(this));
    }

    public /* synthetic */ p6(sj sjVar, wg wgVar, w4 w4Var, q3 q3Var, nn nnVar, vu vuVar, bi biVar, bi.a aVar, int i10, kotlin.jvm.internal.j jVar) {
        this(sjVar, wgVar, w4Var, q3Var, (i10 & 16) != 0 ? new on() : nnVar, (i10 & 32) != 0 ? ig.f24794a : vuVar, (i10 & 64) != 0 ? nm.f26352r.d().k() : biVar, (i10 & 128) != 0 ? nm.f26352r.a().e() : aVar);
    }

    public static final void a(p6 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        j3.d.f24903a.b().a(this$0.f26607d);
        this$0.f26608e.a(this$0.f26604a);
    }

    public static final void b(p6 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        q6 q6Var = this$0.f26613j.get();
        if (q6Var != null) {
            q6Var.onBannerAdClicked();
        }
    }

    public static final void c(p6 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        q6 q6Var = this$0.f26613j.get();
        if (q6Var != null) {
            q6Var.onBannerAdShown();
        }
    }

    public final wg d() {
        return this.f26605b;
    }

    public final WeakReference<q6> e() {
        return this.f26613j;
    }

    public final WeakReference<FrameLayout> f() {
        return this.f26614k;
    }

    public final void a(BannerAdInfo bannerAdInfo) {
        kotlin.jvm.internal.r.g(bannerAdInfo, "<set-?>");
        this.f26612i = bannerAdInfo;
    }

    public final void b(WeakReference<FrameLayout> value) {
        kotlin.jvm.internal.r.g(value, "value");
        this.f26614k = value;
        FrameLayout frameLayout = value.get();
        if (frameLayout != null) {
            frameLayout.addOnAttachStateChangeListener(a());
        }
    }

    public final void a(WeakReference<q6> weakReference) {
        kotlin.jvm.internal.r.g(weakReference, "<set-?>");
        this.f26613j = weakReference;
    }
}
