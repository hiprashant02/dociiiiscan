package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
/* loaded from: classes4.dex */
public class eq extends t7 {

    /* renamed from: d  reason: collision with root package name */
    private static final eq f24225d = new eq();

    /* renamed from: b  reason: collision with root package name */
    private LevelPlayRewardedVideoBaseListener f24226b = null;

    /* renamed from: c  reason: collision with root package name */
    private LevelPlayRewardedVideoBaseListener f24227c = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f24228a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f24229b;

        a(boolean z10, AdInfo adInfo) {
            this.f24228a = z10;
            this.f24229b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog ironLog;
            String str;
            if (eq.this.f24226b != null) {
                if (this.f24228a) {
                    ((LevelPlayRewardedVideoListener) eq.this.f24226b).onAdAvailable(eq.this.a(this.f24229b));
                    ironLog = IronLog.CALLBACK;
                    str = "onAdAvailable() adInfo = " + eq.this.a(this.f24229b);
                } else {
                    ((LevelPlayRewardedVideoListener) eq.this.f24226b).onAdUnavailable();
                    ironLog = IronLog.CALLBACK;
                    str = "onAdUnavailable()";
                }
                ironLog.info(str);
            }
        }
    }

    /* loaded from: classes4.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Placement f24231a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f24232b;

        b(Placement placement, AdInfo adInfo) {
            this.f24231a = placement;
            this.f24232b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24227c != null) {
                eq.this.f24227c.onAdRewarded(this.f24231a, eq.this.a(this.f24232b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdRewarded() placement = " + this.f24231a + ", adInfo = " + eq.this.a(this.f24232b));
            }
        }
    }

    /* loaded from: classes4.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Placement f24234a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f24235b;

        c(Placement placement, AdInfo adInfo) {
            this.f24234a = placement;
            this.f24235b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24226b != null) {
                eq.this.f24226b.onAdRewarded(this.f24234a, eq.this.a(this.f24235b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdRewarded() placement = " + this.f24234a + ", adInfo = " + eq.this.a(this.f24235b));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceError f24237a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f24238b;

        d(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f24237a = ironSourceError;
            this.f24238b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24227c != null) {
                eq.this.f24227c.onAdShowFailed(this.f24237a, eq.this.a(this.f24238b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdShowFailed() adInfo = " + eq.this.a(this.f24238b) + ", error = " + this.f24237a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceError f24240a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f24241b;

        e(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f24240a = ironSourceError;
            this.f24241b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24226b != null) {
                eq.this.f24226b.onAdShowFailed(this.f24240a, eq.this.a(this.f24241b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdShowFailed() adInfo = " + eq.this.a(this.f24241b) + ", error = " + this.f24240a.getErrorMessage());
            }
        }
    }

    /* loaded from: classes4.dex */
    class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Placement f24243a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f24244b;

        f(Placement placement, AdInfo adInfo) {
            this.f24243a = placement;
            this.f24244b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24227c != null) {
                eq.this.f24227c.onAdClicked(this.f24243a, eq.this.a(this.f24244b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClicked() placement = " + this.f24243a + ", adInfo = " + eq.this.a(this.f24244b));
            }
        }
    }

    /* loaded from: classes4.dex */
    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Placement f24246a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f24247b;

        g(Placement placement, AdInfo adInfo) {
            this.f24246a = placement;
            this.f24247b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24226b != null) {
                eq.this.f24226b.onAdClicked(this.f24246a, eq.this.a(this.f24247b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClicked() placement = " + this.f24246a + ", adInfo = " + eq.this.a(this.f24247b));
            }
        }
    }

    /* loaded from: classes4.dex */
    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f24249a;

        h(AdInfo adInfo) {
            this.f24249a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24227c != null) {
                ((LevelPlayRewardedVideoManualListener) eq.this.f24227c).onAdReady(eq.this.a(this.f24249a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdReady() adInfo = " + eq.this.a(this.f24249a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f24251a;

        i(AdInfo adInfo) {
            this.f24251a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24226b != null) {
                ((LevelPlayRewardedVideoManualListener) eq.this.f24226b).onAdReady(eq.this.a(this.f24251a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdReady() adInfo = " + eq.this.a(this.f24251a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceError f24253a;

        j(IronSourceError ironSourceError) {
            this.f24253a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24227c != null) {
                ((LevelPlayRewardedVideoManualListener) eq.this.f24227c).onAdLoadFailed(this.f24253a);
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLoadFailed() error = " + this.f24253a.getErrorMessage());
            }
        }
    }

    /* loaded from: classes4.dex */
    class k implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceError f24255a;

        k(IronSourceError ironSourceError) {
            this.f24255a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24226b != null) {
                ((LevelPlayRewardedVideoManualListener) eq.this.f24226b).onAdLoadFailed(this.f24255a);
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLoadFailed() error = " + this.f24255a.getErrorMessage());
            }
        }
    }

    /* loaded from: classes4.dex */
    class l implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f24257a;

        l(AdInfo adInfo) {
            this.f24257a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24227c != null) {
                eq.this.f24227c.onAdOpened(eq.this.a(this.f24257a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdOpened() adInfo = " + eq.this.a(this.f24257a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class m implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f24259a;

        m(AdInfo adInfo) {
            this.f24259a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24226b != null) {
                eq.this.f24226b.onAdOpened(eq.this.a(this.f24259a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdOpened() adInfo = " + eq.this.a(this.f24259a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class n implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f24261a;

        n(AdInfo adInfo) {
            this.f24261a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24227c != null) {
                eq.this.f24227c.onAdClosed(eq.this.a(this.f24261a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClosed() adInfo = " + eq.this.a(this.f24261a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class o implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f24263a;

        o(AdInfo adInfo) {
            this.f24263a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (eq.this.f24226b != null) {
                eq.this.f24226b.onAdClosed(eq.this.a(this.f24263a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClosed() adInfo = " + eq.this.a(this.f24263a));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class p implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f24265a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f24266b;

        p(boolean z10, AdInfo adInfo) {
            this.f24265a = z10;
            this.f24266b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog ironLog;
            String str;
            if (eq.this.f24227c != null) {
                if (this.f24265a) {
                    ((LevelPlayRewardedVideoListener) eq.this.f24227c).onAdAvailable(eq.this.a(this.f24266b));
                    ironLog = IronLog.CALLBACK;
                    str = "onAdAvailable() adInfo = " + eq.this.a(this.f24266b);
                } else {
                    ((LevelPlayRewardedVideoListener) eq.this.f24227c).onAdUnavailable();
                    ironLog = IronLog.CALLBACK;
                    str = "onAdUnavailable()";
                }
                ironLog.info(str);
            }
        }
    }

    private eq() {
    }

    public static eq a() {
        return f24225d;
    }

    public void c() {
    }

    public void d(AdInfo adInfo) {
        if (this.f24227c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(adInfo));
            return;
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f24226b;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoManualListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
    }

    public void b() {
    }

    public void c(AdInfo adInfo) {
        if (this.f24227c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f24226b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    public void a(IronSourceError ironSourceError) {
        if (this.f24227c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(ironSourceError));
            return;
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f24226b;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoManualListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(ironSourceError));
    }

    public void b(AdInfo adInfo) {
        if (this.f24227c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(adInfo));
        } else if (this.f24226b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(adInfo));
        }
    }

    public void a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f24227c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(ironSourceError, adInfo));
        } else if (this.f24226b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(ironSourceError, adInfo));
        }
    }

    public void b(Placement placement, AdInfo adInfo) {
        if (this.f24227c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(placement, adInfo));
        } else if (this.f24226b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(placement, adInfo));
        }
    }

    public void a(Placement placement, AdInfo adInfo) {
        if (this.f24227c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(placement, adInfo));
        } else if (this.f24226b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(placement, adInfo));
        }
    }

    public void b(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        this.f24227c = levelPlayRewardedVideoBaseListener;
    }

    public void a(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        this.f24226b = levelPlayRewardedVideoBaseListener;
    }

    private void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }

    public void a(boolean z10, AdInfo adInfo) {
        if (this.f24227c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(z10, adInfo));
            return;
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f24226b;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(z10, adInfo));
    }
}
