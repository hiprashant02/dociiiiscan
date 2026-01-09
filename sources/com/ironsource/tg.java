package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
/* loaded from: classes4.dex */
public class tg extends t7 {

    /* renamed from: d  reason: collision with root package name */
    private static final tg f27774d = new tg();

    /* renamed from: b  reason: collision with root package name */
    private LevelPlayInterstitialListener f27775b = null;

    /* renamed from: c  reason: collision with root package name */
    private LevelPlayInterstitialListener f27776c = null;

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27777a;

        a(AdInfo adInfo) {
            this.f27777a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27775b != null) {
                tg.this.f27775b.onAdShowSucceeded(tg.this.a(this.f27777a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdShowSucceeded() adInfo = " + tg.this.a(this.f27777a));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceError f27779a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f27780b;

        b(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f27779a = ironSourceError;
            this.f27780b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27776c != null) {
                tg.this.f27776c.onAdShowFailed(this.f27779a, tg.this.a(this.f27780b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdShowFailed() adInfo = " + tg.this.a(this.f27780b) + ", error = " + this.f27779a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceError f27782a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f27783b;

        c(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f27782a = ironSourceError;
            this.f27783b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27775b != null) {
                tg.this.f27775b.onAdShowFailed(this.f27782a, tg.this.a(this.f27783b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdShowFailed() adInfo = " + tg.this.a(this.f27783b) + ", error = " + this.f27782a.getErrorMessage());
            }
        }
    }

    /* loaded from: classes4.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27785a;

        d(AdInfo adInfo) {
            this.f27785a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27776c != null) {
                tg.this.f27776c.onAdClicked(tg.this.a(this.f27785a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClicked() adInfo = " + tg.this.a(this.f27785a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27787a;

        e(AdInfo adInfo) {
            this.f27787a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27775b != null) {
                tg.this.f27775b.onAdClicked(tg.this.a(this.f27787a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClicked() adInfo = " + tg.this.a(this.f27787a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27789a;

        f(AdInfo adInfo) {
            this.f27789a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27776c != null) {
                tg.this.f27776c.onAdReady(tg.this.a(this.f27789a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdReady() adInfo = " + tg.this.a(this.f27789a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27791a;

        g(AdInfo adInfo) {
            this.f27791a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27775b != null) {
                tg.this.f27775b.onAdReady(tg.this.a(this.f27791a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdReady() adInfo = " + tg.this.a(this.f27791a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceError f27793a;

        h(IronSourceError ironSourceError) {
            this.f27793a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27776c != null) {
                tg.this.f27776c.onAdLoadFailed(this.f27793a);
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLoadFailed() error = " + this.f27793a.getErrorMessage());
            }
        }
    }

    /* loaded from: classes4.dex */
    class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceError f27795a;

        i(IronSourceError ironSourceError) {
            this.f27795a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27775b != null) {
                tg.this.f27775b.onAdLoadFailed(this.f27795a);
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLoadFailed() error = " + this.f27795a.getErrorMessage());
            }
        }
    }

    /* loaded from: classes4.dex */
    class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27797a;

        j(AdInfo adInfo) {
            this.f27797a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27776c != null) {
                tg.this.f27776c.onAdOpened(tg.this.a(this.f27797a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdOpened() adInfo = " + tg.this.a(this.f27797a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class k implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27799a;

        k(AdInfo adInfo) {
            this.f27799a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27775b != null) {
                tg.this.f27775b.onAdOpened(tg.this.a(this.f27799a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdOpened() adInfo = " + tg.this.a(this.f27799a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class l implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27801a;

        l(AdInfo adInfo) {
            this.f27801a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27776c != null) {
                tg.this.f27776c.onAdClosed(tg.this.a(this.f27801a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClosed() adInfo = " + tg.this.a(this.f27801a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class m implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27803a;

        m(AdInfo adInfo) {
            this.f27803a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27775b != null) {
                tg.this.f27775b.onAdClosed(tg.this.a(this.f27803a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClosed() adInfo = " + tg.this.a(this.f27803a));
            }
        }
    }

    /* loaded from: classes4.dex */
    class n implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInfo f27805a;

        n(AdInfo adInfo) {
            this.f27805a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tg.this.f27776c != null) {
                tg.this.f27776c.onAdShowSucceeded(tg.this.a(this.f27805a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdShowSucceeded() adInfo = " + tg.this.a(this.f27805a));
            }
        }
    }

    private tg() {
    }

    public void c(AdInfo adInfo) {
        if (this.f27776c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f27775b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    public void d(AdInfo adInfo) {
        if (this.f27776c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
        } else if (this.f27775b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
        }
    }

    public void e(AdInfo adInfo) {
        if (this.f27776c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(adInfo));
        } else if (this.f27775b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(adInfo));
        }
    }

    public void f(AdInfo adInfo) {
        if (this.f27776c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(adInfo));
        } else if (this.f27775b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
        }
    }

    public static synchronized tg a() {
        tg tgVar;
        synchronized (tg.class) {
            tgVar = f27774d;
        }
        return tgVar;
    }

    public void b(AdInfo adInfo) {
        if (this.f27776c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
        } else if (this.f27775b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(adInfo));
        }
    }

    public void a(IronSourceError ironSourceError) {
        if (this.f27776c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(ironSourceError));
        } else if (this.f27775b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(ironSourceError));
        }
    }

    public synchronized void b(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        this.f27776c = levelPlayInterstitialListener;
    }

    public void a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f27776c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(ironSourceError, adInfo));
        } else if (this.f27775b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(ironSourceError, adInfo));
        }
    }

    public synchronized void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        this.f27775b = levelPlayInterstitialListener;
    }

    private void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }
}
