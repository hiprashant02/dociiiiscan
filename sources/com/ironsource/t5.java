package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
/* loaded from: classes4.dex */
public class t5 extends t7 {

    /* renamed from: d  reason: collision with root package name */
    private static final t5 f27715d = new t5();

    /* renamed from: b  reason: collision with root package name */
    private LevelPlayBannerListener f27716b = null;

    /* renamed from: c  reason: collision with root package name */
    private LevelPlayBannerListener f27717c = null;

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27718a;

        a(AdInfo adInfo) {
            this.f27718a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27716b != null) {
                t5.this.f27716b.onAdLeftApplication(t5.this.a(this.f27718a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLeftApplication() adInfo = " + t5.this.a(this.f27718a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27720a;

        b(AdInfo adInfo) {
            this.f27720a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27717c != null) {
                t5.this.f27717c.onAdClicked(t5.this.a(this.f27720a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClicked() adInfo = " + t5.this.a(this.f27720a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27722a;

        c(AdInfo adInfo) {
            this.f27722a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27716b != null) {
                t5.this.f27716b.onAdClicked(t5.this.a(this.f27722a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClicked() adInfo = " + t5.this.a(this.f27722a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27724a;

        d(AdInfo adInfo) {
            this.f27724a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27717c != null) {
                t5.this.f27717c.onAdLoaded(t5.this.a(this.f27724a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLoaded() adInfo = " + t5.this.a(this.f27724a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27726a;

        e(AdInfo adInfo) {
            this.f27726a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27716b != null) {
                t5.this.f27716b.onAdLoaded(t5.this.a(this.f27726a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLoaded() adInfo = " + t5.this.a(this.f27726a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceError f27728a;

        f(IronSourceError ironSourceError) {
            this.f27728a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27717c != null) {
                t5.this.f27717c.onAdLoadFailed(this.f27728a);
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLoadFailed() error = " + this.f27728a.getErrorMessage());
            }
        }
    }

    /* loaded from: classes4.dex */
    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceError f27730a;

        g(IronSourceError ironSourceError) {
            this.f27730a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27716b != null) {
                t5.this.f27716b.onAdLoadFailed(this.f27730a);
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLoadFailed() error = " + this.f27730a.getErrorMessage());
            }
        }
    }

    /* loaded from: classes4.dex */
    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27732a;

        h(AdInfo adInfo) {
            this.f27732a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27717c != null) {
                t5.this.f27717c.onAdScreenPresented(t5.this.a(this.f27732a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdScreenPresented() adInfo = " + t5.this.a(this.f27732a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27734a;

        i(AdInfo adInfo) {
            this.f27734a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27716b != null) {
                t5.this.f27716b.onAdScreenPresented(t5.this.a(this.f27734a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdScreenPresented() adInfo = " + t5.this.a(this.f27734a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27736a;

        j(AdInfo adInfo) {
            this.f27736a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27717c != null) {
                t5.this.f27717c.onAdScreenDismissed(t5.this.a(this.f27736a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdScreenDismissed() adInfo = " + t5.this.a(this.f27736a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class k implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27738a;

        k(AdInfo adInfo) {
            this.f27738a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27716b != null) {
                t5.this.f27716b.onAdScreenDismissed(t5.this.a(this.f27738a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdScreenDismissed() adInfo = " + t5.this.a(this.f27738a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class l implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27740a;

        l(AdInfo adInfo) {
            this.f27740a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f27717c != null) {
                t5.this.f27717c.onAdLeftApplication(t5.this.a(this.f27740a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLeftApplication() adInfo = " + t5.this.a(this.f27740a));
            }
        }
    }

    private t5() {
    }

    public LevelPlayBannerListener b() {
        return this.f27716b;
    }

    public void c(AdInfo adInfo) {
        if (this.f27717c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f27716b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
        }
    }

    public void d(AdInfo adInfo) {
        if (this.f27717c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
        } else if (this.f27716b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(adInfo));
        }
    }

    public void e(AdInfo adInfo) {
        if (this.f27717c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
        } else if (this.f27716b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
        }
    }

    public void f(AdInfo adInfo) {
        if (this.f27717c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(adInfo));
        } else if (this.f27716b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
        }
    }

    public static t5 a() {
        return f27715d;
    }

    public void a(IronSourceError ironSourceError) {
        if (this.f27717c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(ironSourceError));
        } else if (this.f27716b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(ironSourceError));
        }
    }

    public void b(AdInfo adInfo) {
        if (this.f27717c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(adInfo));
        } else if (this.f27716b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }

    public void a(LevelPlayBannerListener levelPlayBannerListener) {
        this.f27716b = levelPlayBannerListener;
    }

    public void b(LevelPlayBannerListener levelPlayBannerListener) {
        this.f27717c = levelPlayBannerListener;
    }
}
