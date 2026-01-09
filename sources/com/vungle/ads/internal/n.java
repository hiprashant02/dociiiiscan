package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.InvalidAppId;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.SdkNotInitialized;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleError;
import com.vungle.ads.VungleWrapperFramework;
import com.vungle.ads.a0;
import com.vungle.ads.b0;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.task.a;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.w;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kotlin.text.x;
import xj.e0;
/* compiled from: VungleInitializer.kt */
/* loaded from: classes5.dex */
public final class n {
    public static final a Companion = new a(null);
    private static final String TAG = "VungleInitializer";
    private AtomicBoolean isInitialized = new AtomicBoolean(false);
    private AtomicBoolean isInitializing = new AtomicBoolean(false);
    private final CopyOnWriteArrayList<com.vungle.ads.o> initializationCallbackArray = new CopyOnWriteArrayList<>();
    private final b0 initDurationMetric = new b0(Sdk$SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);

    /* compiled from: VungleInitializer.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class b extends s implements jk.a<com.vungle.ads.internal.persistence.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.persistence.b, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.persistence.b invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.persistence.b.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class c extends s implements jk.a<com.vungle.ads.internal.task.f> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.task.f, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.task.f invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.task.f.class);
        }
    }

    /* compiled from: VungleInitializer.kt */
    /* loaded from: classes5.dex */
    public static final class d extends s implements jk.l<Boolean, e0> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context) {
            super(1);
            n.this = r1;
            this.$context = context;
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return e0.f54843a;
        }

        public final void invoke(boolean z10) {
            if (z10) {
                n.this.downloadMraidJs(this.$context);
            }
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class e extends s implements jk.a<com.vungle.ads.internal.util.p> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.util.p, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.util.p invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.util.p.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class f extends s implements jk.a<Downloader> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.downloader.Downloader, java.lang.Object] */
        @Override // jk.a
        public final Downloader invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(Downloader.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class g extends s implements jk.a<com.vungle.ads.internal.executor.a> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.executor.a] */
        @Override // jk.a
        public final com.vungle.ads.internal.executor.a invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.executor.a.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class h extends s implements jk.a<com.vungle.ads.internal.executor.a> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.executor.a] */
        @Override // jk.a
        public final com.vungle.ads.internal.executor.a invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.executor.a.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class i extends s implements jk.a<com.vungle.ads.internal.network.j> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.j, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.j invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.j.class);
        }
    }

    /* compiled from: VungleInitializer.kt */
    /* loaded from: classes5.dex */
    public static final class j extends s implements jk.a<e0> {
        final /* synthetic */ VungleError $exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(VungleError vungleError) {
            super(0);
            n.this = r1;
            this.$exception = vungleError;
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ e0 invoke() {
            invoke2();
            return e0.f54843a;
        }

        /* renamed from: invoke */
        public final void invoke2() {
            com.vungle.ads.internal.util.o.Companion.e(n.TAG, "onError");
            CopyOnWriteArrayList<com.vungle.ads.o> copyOnWriteArrayList = n.this.initializationCallbackArray;
            VungleError vungleError = this.$exception;
            for (com.vungle.ads.o oVar : copyOnWriteArrayList) {
                oVar.onError(vungleError);
            }
            n.this.initializationCallbackArray.clear();
        }
    }

    /* compiled from: VungleInitializer.kt */
    /* loaded from: classes5.dex */
    public static final class k extends s implements jk.a<e0> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k() {
            super(0);
            n.this = r1;
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ e0 invoke() {
            invoke2();
            return e0.f54843a;
        }

        /* renamed from: invoke */
        public final void invoke2() {
            for (com.vungle.ads.o oVar : n.this.initializationCallbackArray) {
                oVar.onSuccess();
            }
            n.this.initializationCallbackArray.clear();
        }
    }

    private final void configure(Context context, String str) {
        xj.j b10;
        boolean z10;
        xj.j b11;
        try {
            ServiceLocator.Companion companion = ServiceLocator.Companion;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            b10 = xj.l.b(lazyThreadSafetyMode, new b(context));
            com.vungle.ads.internal.d dVar = com.vungle.ads.internal.d.INSTANCE;
            ConfigPayload cachedConfig = dVar.getCachedConfig(m51configure$lambda4(b10), str);
            if (cachedConfig != null) {
                com.vungle.ads.internal.d.initWithConfig$vungle_ads_release$default(dVar, context, cachedConfig, true, null, 8, null);
                z10 = true;
            } else {
                z10 = false;
            }
            this.isInitialized.set(true);
            onInitSuccess();
            com.vungle.ads.internal.util.o.Companion.d(TAG, "Running cleanup and resend tpat jobs. " + Thread.currentThread().getId());
            b11 = xj.l.b(lazyThreadSafetyMode, new c(context));
            m52configure$lambda5(b11).execute(a.C0491a.makeJobInfo$default(com.vungle.ads.internal.task.a.Companion, null, 1, null));
            if (!z10) {
                dVar.fetchConfigAsync$vungle_ads_release(context, new d(context));
            } else {
                downloadMraidJs(context);
            }
        } catch (Throwable th2) {
            com.vungle.ads.internal.util.o.Companion.e(TAG, "Cannot get config", th2);
        }
    }

    /* renamed from: configure$lambda-4 */
    private static final com.vungle.ads.internal.persistence.b m51configure$lambda4(xj.j<com.vungle.ads.internal.persistence.b> jVar) {
        return jVar.getValue();
    }

    /* renamed from: configure$lambda-5 */
    private static final com.vungle.ads.internal.task.f m52configure$lambda5(xj.j<? extends com.vungle.ads.internal.task.f> jVar) {
        return jVar.getValue();
    }

    public final void downloadMraidJs(Context context) {
        xj.j b10;
        xj.j b11;
        xj.j b12;
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        b10 = xj.l.b(lazyThreadSafetyMode, new e(context));
        b11 = xj.l.b(lazyThreadSafetyMode, new f(context));
        b12 = xj.l.b(lazyThreadSafetyMode, new g(context));
        com.vungle.ads.internal.load.k.downloadJs$default(com.vungle.ads.internal.load.k.INSTANCE, m53downloadMraidJs$lambda6(b10), m54downloadMraidJs$lambda7(b11), m55downloadMraidJs$lambda8(b12).getBackgroundExecutor(), null, null, 24, null);
    }

    /* renamed from: downloadMraidJs$lambda-6 */
    private static final com.vungle.ads.internal.util.p m53downloadMraidJs$lambda6(xj.j<com.vungle.ads.internal.util.p> jVar) {
        return jVar.getValue();
    }

    /* renamed from: downloadMraidJs$lambda-7 */
    private static final Downloader m54downloadMraidJs$lambda7(xj.j<? extends Downloader> jVar) {
        return jVar.getValue();
    }

    /* renamed from: downloadMraidJs$lambda-8 */
    private static final com.vungle.ads.internal.executor.a m55downloadMraidJs$lambda8(xj.j<? extends com.vungle.ads.internal.executor.a> jVar) {
        return jVar.getValue();
    }

    private final boolean hasInvalidChar(String str) {
        boolean z10;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (!Character.isLetterOrDigit(charAt) && charAt != '.') {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: init$lambda-0 */
    private static final com.vungle.ads.internal.executor.a m56init$lambda0(xj.j<? extends com.vungle.ads.internal.executor.a> jVar) {
        return jVar.getValue();
    }

    /* renamed from: init$lambda-1 */
    private static final com.vungle.ads.internal.network.j m57init$lambda1(xj.j<com.vungle.ads.internal.network.j> jVar) {
        return jVar.getValue();
    }

    /* renamed from: init$lambda-2 */
    public static final void m58init$lambda2(Context context, String appId, n this$0, xj.j vungleApiClient$delegate) {
        r.g(context, "$context");
        r.g(appId, "$appId");
        r.g(this$0, "this$0");
        r.g(vungleApiClient$delegate, "$vungleApiClient$delegate");
        PrivacyManager.INSTANCE.init(context);
        m57init$lambda1(vungleApiClient$delegate).initialize(appId);
        this$0.configure(context, appId);
    }

    /* renamed from: init$lambda-3 */
    public static final void m59init$lambda3(n this$0) {
        r.g(this$0, "this$0");
        this$0.onInitError(new OutOfMemory("Config: Out of Memory").logError$vungle_ads_release());
    }

    private final boolean isAppIdInvalid(String str) {
        boolean c02;
        c02 = x.c0(str);
        if (!c02 && !hasInvalidChar(str)) {
            return false;
        }
        return true;
    }

    private final void onInitError(VungleError vungleError) {
        this.isInitializing.set(false);
        String localizedMessage = vungleError.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = "Exception code is " + vungleError.getCode();
        }
        this.initDurationMetric.setMetricType(Sdk$SDKMetric.SDKMetricType.INIT_TO_FAIL_CALLBACK_DURATION_MS);
        this.initDurationMetric.markEnd();
        AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(this.initDurationMetric, (com.vungle.ads.internal.util.n) null, localizedMessage);
        w.INSTANCE.runOnUiThread(new j(vungleError));
        com.vungle.ads.internal.util.o.Companion.e(TAG, localizedMessage);
    }

    private final void onInitSuccess() {
        this.isInitializing.set(false);
        this.initDurationMetric.setMetricType(Sdk$SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);
        this.initDurationMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.initDurationMetric, (com.vungle.ads.internal.util.n) null, (String) null, 6, (Object) null);
        o.a aVar = com.vungle.ads.internal.util.o.Companion;
        aVar.d(TAG, "onSuccess " + Thread.currentThread().getId());
        w.INSTANCE.runOnUiThread(new k());
    }

    public final void deInit$vungle_ads_release() {
        ServiceLocator.Companion.deInit();
        com.vungle.ads.internal.network.j.Companion.reset$vungle_ads_release();
        this.isInitialized.set(false);
        this.isInitializing.set(false);
        this.initializationCallbackArray.clear();
    }

    public final void init(String appId, Context context, com.vungle.ads.o initializationCallback) {
        xj.j b10;
        xj.j b11;
        r.g(appId, "appId");
        r.g(context, "context");
        r.g(initializationCallback, "initializationCallback");
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, new a0(Sdk$SDKMetric.SDKMetricType.SDK_INIT_API), (com.vungle.ads.internal.util.n) null, (String) null, 6, (Object) null);
        this.initDurationMetric.markStart();
        this.initializationCallbackArray.add(initializationCallback);
        if (isAppIdInvalid(appId)) {
            onInitError(new InvalidAppId("App id invalid: " + appId + ", package name: " + context.getPackageName()).logError$vungle_ads_release());
        } else if (com.vungle.ads.internal.util.x.INSTANCE.isOSVersionInvalid()) {
            com.vungle.ads.internal.util.o.Companion.e(TAG, "Init: SDK is supported only for API versions 25 and above.");
            onInitError(new SdkVersionTooLow("Init: SDK is supported only for API versions 25 and above.").logError$vungle_ads_release());
        } else {
            com.vungle.ads.internal.d.INSTANCE.setAppId$vungle_ads_release(appId);
            if (this.isInitialized.get()) {
                com.vungle.ads.internal.util.o.Companion.d(TAG, "init already complete");
                onInitSuccess();
            } else if (this.isInitializing.getAndSet(true)) {
                com.vungle.ads.internal.util.o.Companion.d(TAG, "init already in progress");
            } else if (androidx.core.content.b.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0 && androidx.core.content.b.checkSelfPermission(context, "android.permission.INTERNET") == 0) {
                ServiceLocator.Companion companion = ServiceLocator.Companion;
                LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
                b10 = xj.l.b(lazyThreadSafetyMode, new h(context));
                b11 = xj.l.b(lazyThreadSafetyMode, new i(context));
                m56init$lambda0(b10).getBackgroundExecutor().execute(new l(context, appId, this, b11), new m(this));
            } else {
                com.vungle.ads.internal.util.o.Companion.e(TAG, "Network permissions not granted");
                onInitError(new SdkNotInitialized("Network permissions not granted").logError$vungle_ads_release());
            }
        }
    }

    public final boolean isInitialized() {
        return this.isInitialized.get();
    }

    public final AtomicBoolean isInitialized$vungle_ads_release() {
        return this.isInitialized;
    }

    public final AtomicBoolean isInitializing$vungle_ads_release() {
        return this.isInitializing;
    }

    public final void setInitialized$vungle_ads_release(AtomicBoolean atomicBoolean) {
        r.g(atomicBoolean, "<set-?>");
        this.isInitialized = atomicBoolean;
    }

    public final void setInitializing$vungle_ads_release(AtomicBoolean atomicBoolean) {
        r.g(atomicBoolean, "<set-?>");
        this.isInitializing = atomicBoolean;
    }

    public final void setIntegrationName(VungleWrapperFramework wrapperFramework, String wrapperFrameworkVersion) {
        boolean z10;
        String str;
        boolean Q;
        r.g(wrapperFramework, "wrapperFramework");
        r.g(wrapperFrameworkVersion, "wrapperFrameworkVersion");
        if (wrapperFramework == VungleWrapperFramework.none) {
            com.vungle.ads.internal.util.o.Companion.e(TAG, "Wrapper is null or is none");
            return;
        }
        com.vungle.ads.internal.network.l lVar = com.vungle.ads.internal.network.l.INSTANCE;
        String headerUa = lVar.getHeaderUa();
        if (wrapperFrameworkVersion.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str = '/' + wrapperFrameworkVersion;
        } else {
            str = "";
        }
        String str2 = wrapperFramework.name() + str;
        Q = x.Q(headerUa, str2, false, 2, null);
        if (Q) {
            com.vungle.ads.internal.util.o.Companion.w(TAG, "Wrapper info already set");
            return;
        }
        lVar.setHeaderUa(headerUa + ';' + str2);
        if (isInitialized()) {
            com.vungle.ads.internal.util.o.Companion.w(TAG, "VUNGLE WARNING: SDK already initialized, you should've set wrapper info before");
        }
    }

    public static /* synthetic */ void isInitialized$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void isInitializing$vungle_ads_release$annotations() {
    }
}
