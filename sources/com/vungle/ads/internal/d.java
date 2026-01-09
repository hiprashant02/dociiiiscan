package com.vungle.ads.internal;

import android.content.Context;
import android.net.Uri;
import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.InvalidEndpointError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.a0;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.util.o;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* compiled from: ConfigManager.kt */
/* loaded from: classes5.dex */
public final class d {
    private static final int CONFIG_ALL_DATA = 2;
    private static final int CONFIG_LAST_VALIDATED_TIMESTAMP_ONLY = 1;
    public static final long CONFIG_LAST_VALIDATE_TS_DEFAULT = -1;
    private static final int CONFIG_NOT_AVAILABLE = 0;
    private static final int DEFAULT_SESSION_TIMEOUT_SECONDS = 900;
    private static final int DEFAULT_SIGNALS_SESSION_TIMEOUT_SECONDS = 1800;
    public static final String TAG = "ConfigManager";
    private static String applicationId;
    private static ConfigPayload config;
    private static String configExt;
    private static ConfigPayload.f endpoints;
    private static List<com.vungle.ads.internal.model.i> placements;
    public static final d INSTANCE = new d();
    private static final kotlinx.serialization.json.a json = kotlinx.serialization.json.o.b(null, f.INSTANCE, 1, null);

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class a extends s implements jk.a<com.vungle.ads.internal.network.j> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.j, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.j invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.j.class);
        }
    }

    /* compiled from: ConfigManager.kt */
    /* loaded from: classes5.dex */
    public static final class b implements com.vungle.ads.internal.network.b<ConfigPayload> {
        final /* synthetic */ Context $context;
        final /* synthetic */ jk.l<Boolean, e0> $onComplete;

        /* JADX WARN: Multi-variable type inference failed */
        b(jk.l<? super Boolean, e0> lVar, Context context) {
            this.$onComplete = lVar;
            this.$context = context;
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(com.vungle.ads.internal.network.a<ConfigPayload> aVar, Throwable th2) {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Error while fetching config: ");
            if (th2 != null) {
                str = th2.getMessage();
            } else {
                str = null;
            }
            sb2.append(str);
            new NetworkUnreachable(sb2.toString()).logErrorNoReturnValue$vungle_ads_release();
            this.$onComplete.invoke(Boolean.FALSE);
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(com.vungle.ads.internal.network.a<ConfigPayload> aVar, com.vungle.ads.internal.network.e<ConfigPayload> eVar) {
            Integer num;
            if (eVar != null && eVar.isSuccessful() && eVar.body() != null) {
                a0 a0Var = new a0(Sdk$SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_INIT);
                d.INSTANCE.initWithConfig$vungle_ads_release(this.$context, eVar.body(), false, a0Var);
                this.$onComplete.invoke(Boolean.TRUE);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("config API: ");
            if (eVar != null) {
                num = Integer.valueOf(eVar.code());
            } else {
                num = null;
            }
            sb2.append(num);
            new APIFailedStatusCodeError(sb2.toString()).logErrorNoReturnValue$vungle_ads_release();
            this.$onComplete.invoke(Boolean.FALSE);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class c extends s implements jk.a<com.vungle.ads.internal.persistence.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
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
    /* renamed from: com.vungle.ads.internal.d$d */
    /* loaded from: classes5.dex */
    public static final class C0461d extends s implements jk.a<com.vungle.ads.internal.network.j> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0461d(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.j, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.j invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.j.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class e extends s implements jk.a<com.vungle.ads.internal.executor.a> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.executor.a] */
        @Override // jk.a
        public final com.vungle.ads.internal.executor.a invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.executor.a.class);
        }
    }

    /* compiled from: ConfigManager.kt */
    /* loaded from: classes5.dex */
    static final class f extends s implements jk.l<kotlinx.serialization.json.d, e0> {
        public static final f INSTANCE = new f();

        f() {
            super(1);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(kotlinx.serialization.json.d dVar) {
            invoke2(dVar);
            return e0.f54843a;
        }

        /* renamed from: invoke */
        public final void invoke2(kotlinx.serialization.json.d Json) {
            r.g(Json, "$this$Json");
            Json.f(true);
            Json.d(true);
            Json.e(false);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class g extends s implements jk.a<com.vungle.ads.internal.persistence.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.persistence.b, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.persistence.b invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.persistence.b.class);
        }
    }

    private d() {
    }

    /* renamed from: fetchConfigAsync$lambda-0 */
    private static final com.vungle.ads.internal.network.j m27fetchConfigAsync$lambda0(xj.j<com.vungle.ads.internal.network.j> jVar) {
        return jVar.getValue();
    }

    /* renamed from: initWithConfig$lambda-2 */
    private static final com.vungle.ads.internal.persistence.b m28initWithConfig$lambda2(xj.j<com.vungle.ads.internal.persistence.b> jVar) {
        return jVar.getValue();
    }

    /* renamed from: initWithConfig$lambda-4 */
    private static final com.vungle.ads.internal.network.j m29initWithConfig$lambda4(xj.j<com.vungle.ads.internal.network.j> jVar) {
        return jVar.getValue();
    }

    /* renamed from: initWithConfig$lambda-5 */
    private static final com.vungle.ads.internal.executor.a m30initWithConfig$lambda5(xj.j<? extends com.vungle.ads.internal.executor.a> jVar) {
        return jVar.getValue();
    }

    public static /* synthetic */ void initWithConfig$vungle_ads_release$default(d dVar, Context context, ConfigPayload configPayload, boolean z10, a0 a0Var, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            a0Var = null;
        }
        dVar.initWithConfig$vungle_ads_release(context, configPayload, z10, a0Var);
    }

    /* renamed from: updateConfigExtension$lambda-1 */
    private static final com.vungle.ads.internal.persistence.b m31updateConfigExtension$lambda1(xj.j<com.vungle.ads.internal.persistence.b> jVar) {
        return jVar.getValue();
    }

    public static /* synthetic */ boolean validateEndpoints$vungle_ads_release$default(d dVar, ConfigPayload.f fVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fVar = endpoints;
        }
        return dVar.validateEndpoints$vungle_ads_release(fVar);
    }

    public final long afterClickDuration() {
        ConfigPayload.b autoRedirect;
        Long afterClickDuration;
        ConfigPayload configPayload = config;
        if (configPayload != null && (autoRedirect = configPayload.getAutoRedirect()) != null && (afterClickDuration = autoRedirect.getAfterClickDuration()) != null) {
            return afterClickDuration.longValue();
        }
        return Long.MAX_VALUE;
    }

    public final boolean allowAutoRedirects() {
        ConfigPayload.b autoRedirect;
        Boolean allowAutoRedirect;
        ConfigPayload configPayload = config;
        if (configPayload != null && (autoRedirect = configPayload.getAutoRedirect()) != null && (allowAutoRedirect = autoRedirect.getAllowAutoRedirect()) != null) {
            return allowAutoRedirect.booleanValue();
        }
        return false;
    }

    public final int checkConfigPayload$vungle_ads_release(ConfigPayload configPayload) {
        if (configPayload == null || configPayload.getConfigLastValidatedTimestamp() == null) {
            return 0;
        }
        Long configLastValidatedTimestamp = configPayload.getConfigLastValidatedTimestamp();
        if (configLastValidatedTimestamp != null && configLastValidatedTimestamp.longValue() == -1) {
            return 0;
        }
        if (configPayload.getEndpoints() == null) {
            return 1;
        }
        return 2;
    }

    public final void clearConfig$vungle_ads_release() {
        endpoints = null;
        placements = null;
        config = null;
    }

    public final long configLastValidatedTimestamp() {
        Long configLastValidatedTimestamp;
        ConfigPayload configPayload = config;
        if (configPayload != null && (configLastValidatedTimestamp = configPayload.getConfigLastValidatedTimestamp()) != null) {
            return configLastValidatedTimestamp.longValue();
        }
        return -1L;
    }

    public final void fetchConfigAsync$vungle_ads_release(Context context, jk.l<? super Boolean, e0> onComplete) {
        xj.j b10;
        boolean z10;
        r.g(context, "context");
        r.g(onComplete, "onComplete");
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new a(context));
        try {
            com.vungle.ads.internal.network.a<ConfigPayload> config2 = m27fetchConfigAsync$lambda0(b10).config();
            if (config2 != null) {
                config2.enqueue(new b(onComplete, context));
            }
        } catch (Throwable th2) {
            if (th2 instanceof UnknownHostException) {
                z10 = true;
            } else {
                z10 = th2 instanceof SecurityException;
            }
            if (z10) {
                new NetworkUnreachable("Config unknown: " + th2.getMessage()).logErrorNoReturnValue$vungle_ads_release();
            } else {
                new NetworkUnreachable("Config: " + th2.getMessage()).logErrorNoReturnValue$vungle_ads_release();
            }
            onComplete.invoke(Boolean.FALSE);
        }
    }

    public final boolean fpdEnabled() {
        Boolean fpdEnabled;
        ConfigPayload configPayload = config;
        if (configPayload != null && (fpdEnabled = configPayload.getFpdEnabled()) != null) {
            return fpdEnabled.booleanValue();
        }
        return true;
    }

    public final String getAdsEndpoint() {
        String str;
        boolean z10;
        ConfigPayload.f fVar = endpoints;
        String str2 = null;
        if (fVar != null) {
            str = fVar.getAdsEndpoint();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            str2 = str;
        }
        if (str2 == null) {
            return com.vungle.ads.internal.e.DEFAULT_ADS_ENDPOINT;
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0022 A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:38:0x000d, B:40:0x0016, B:46:0x0022, B:49:0x0029, B:51:0x0031, B:53:0x005a, B:55:0x0060, B:57:0x0067, B:59:0x0070, B:61:0x0078, B:64:0x0081), top: B:69:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.vungle.ads.internal.model.ConfigPayload getCachedConfig(com.vungle.ads.internal.persistence.b r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "ConfigManager"
            java.lang.String r1 = "filePreferences"
            kotlin.jvm.internal.r.g(r7, r1)
            java.lang.String r1 = "appId"
            kotlin.jvm.internal.r.g(r8, r1)
            r1 = 0
            java.lang.String r2 = "config_app_id"
            java.lang.String r2 = r7.getString(r2)     // Catch: java.lang.Exception -> L89
            r3 = 1
            if (r2 == 0) goto L1f
            int r4 = r2.length()     // Catch: java.lang.Exception -> L89
            if (r4 != 0) goto L1d
            goto L1f
        L1d:
            r4 = 0
            goto L20
        L1f:
            r4 = r3
        L20:
            if (r4 != 0) goto L81
            boolean r8 = kotlin.text.j.x(r2, r8, r3)     // Catch: java.lang.Exception -> L89
            if (r8 != 0) goto L29
            goto L81
        L29:
            java.lang.String r8 = "config_response"
            java.lang.String r8 = r7.getString(r8)     // Catch: java.lang.Exception -> L89
            if (r8 == 0) goto L80
            java.lang.String r2 = "config_update_time"
            r3 = 0
            long r2 = r7.getLong(r2, r3)     // Catch: java.lang.Exception -> L89
            kotlinx.serialization.json.a r7 = com.vungle.ads.internal.d.json     // Catch: java.lang.Exception -> L89
            il.c r4 = r7.a()     // Catch: java.lang.Exception -> L89
            java.lang.Class<com.vungle.ads.internal.model.ConfigPayload> r5 = com.vungle.ads.internal.model.ConfigPayload.class
            pk.k r5 = kotlin.jvm.internal.g0.j(r5)     // Catch: java.lang.Exception -> L89
            cl.c r4 = cl.k.b(r4, r5)     // Catch: java.lang.Exception -> L89
            java.lang.String r5 = "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>"
            kotlin.jvm.internal.r.e(r4, r5)     // Catch: java.lang.Exception -> L89
            java.lang.Object r7 = r7.b(r4, r8)     // Catch: java.lang.Exception -> L89
            com.vungle.ads.internal.model.ConfigPayload r7 = (com.vungle.ads.internal.model.ConfigPayload) r7     // Catch: java.lang.Exception -> L89
            com.vungle.ads.internal.model.ConfigPayload$e r8 = r7.getConfigSettings()     // Catch: java.lang.Exception -> L89
            if (r8 == 0) goto L65
            java.lang.Long r8 = r8.getRefreshTime()     // Catch: java.lang.Exception -> L89
            if (r8 == 0) goto L65
            long r4 = r8.longValue()     // Catch: java.lang.Exception -> L89
            goto L67
        L65:
            r4 = -1
        L67:
            long r4 = r4 + r2
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L89
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 >= 0) goto L78
            com.vungle.ads.internal.util.o$a r7 = com.vungle.ads.internal.util.o.Companion     // Catch: java.lang.Exception -> L89
            java.lang.String r8 = "cache config expired. re-config"
            r7.w(r0, r8)     // Catch: java.lang.Exception -> L89
            return r1
        L78:
            com.vungle.ads.internal.util.o$a r8 = com.vungle.ads.internal.util.o.Companion     // Catch: java.lang.Exception -> L89
            java.lang.String r2 = "use cache config."
            r8.w(r0, r2)     // Catch: java.lang.Exception -> L89
            return r7
        L80:
            return r1
        L81:
            com.vungle.ads.internal.util.o$a r7 = com.vungle.ads.internal.util.o.Companion     // Catch: java.lang.Exception -> L89
            java.lang.String r8 = "app id mismatch, re-config"
            r7.w(r0, r8)     // Catch: java.lang.Exception -> L89
            return r1
        L89:
            r7 = move-exception
            com.vungle.ads.internal.util.o$a r8 = com.vungle.ads.internal.util.o.Companion
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Error while parsing cached config: "
            r2.append(r3)
            java.lang.String r7 = r7.getMessage()
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r8.e(r0, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.d.getCachedConfig(com.vungle.ads.internal.persistence.b, java.lang.String):com.vungle.ads.internal.model.ConfigPayload");
    }

    public final int getCleverCacheDiskPercentage() {
        ConfigPayload.c cleverCache;
        Integer diskPercentage;
        ConfigPayload configPayload = config;
        if (configPayload != null && (cleverCache = configPayload.getCleverCache()) != null && (diskPercentage = cleverCache.getDiskPercentage()) != null) {
            return diskPercentage.intValue();
        }
        return 3;
    }

    public final long getCleverCacheDiskSize() {
        ConfigPayload.c cleverCache;
        Long diskSize;
        ConfigPayload configPayload = config;
        if (configPayload != null && (cleverCache = configPayload.getCleverCache()) != null && (diskSize = cleverCache.getDiskSize()) != null) {
            long j10 = 1024;
            return diskSize.longValue() * j10 * j10;
        }
        return 1048576000L;
    }

    public final String getConfigExtension() {
        String str = configExt;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getErrorLoggingEndpoint() {
        String str;
        boolean z10;
        ConfigPayload.f fVar = endpoints;
        String str2 = null;
        if (fVar != null) {
            str = fVar.getErrorLogsEndpoint();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            str2 = str;
        }
        if (str2 == null) {
            return com.vungle.ads.internal.e.DEFAULT_ERROR_LOGS_ENDPOINT;
        }
        return str2;
    }

    public final String getGDPRButtonAccept() {
        ConfigPayload.i userPrivacy;
        ConfigPayload.g gdpr;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (gdpr = userPrivacy.getGdpr()) != null) {
            return gdpr.getButtonAccept();
        }
        return null;
    }

    public final String getGDPRButtonDeny() {
        ConfigPayload.i userPrivacy;
        ConfigPayload.g gdpr;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (gdpr = userPrivacy.getGdpr()) != null) {
            return gdpr.getButtonDeny();
        }
        return null;
    }

    public final String getGDPRConsentMessage() {
        ConfigPayload.i userPrivacy;
        ConfigPayload.g gdpr;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (gdpr = userPrivacy.getGdpr()) != null) {
            return gdpr.getConsentMessage();
        }
        return null;
    }

    public final String getGDPRConsentMessageVersion() {
        ConfigPayload.i userPrivacy;
        ConfigPayload.g gdpr;
        String consentMessageVersion;
        ConfigPayload configPayload = config;
        if (configPayload == null || (userPrivacy = configPayload.getUserPrivacy()) == null || (gdpr = userPrivacy.getGdpr()) == null || (consentMessageVersion = gdpr.getConsentMessageVersion()) == null) {
            return "";
        }
        return consentMessageVersion;
    }

    public final String getGDPRConsentTitle() {
        ConfigPayload.i userPrivacy;
        ConfigPayload.g gdpr;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (gdpr = userPrivacy.getGdpr()) != null) {
            return gdpr.getConsentTitle();
        }
        return null;
    }

    public final boolean getGDPRIsCountryDataProtected() {
        ConfigPayload.i userPrivacy;
        ConfigPayload.g gdpr;
        Boolean isCountryDataProtected;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (gdpr = userPrivacy.getGdpr()) != null && (isCountryDataProtected = gdpr.isCountryDataProtected()) != null) {
            return isCountryDataProtected.booleanValue();
        }
        return false;
    }

    public final int getLogLevel() {
        ConfigPayload.h logMetricsSettings;
        Integer errorLogLevel;
        ConfigPayload configPayload = config;
        if (configPayload != null && (logMetricsSettings = configPayload.getLogMetricsSettings()) != null && (errorLogLevel = logMetricsSettings.getErrorLogLevel()) != null) {
            return errorLogLevel.intValue();
        }
        return AnalyticsClient.LogLevel.ERROR_LOG_LEVEL_ERROR.getLevel();
    }

    public final boolean getMetricsEnabled() {
        ConfigPayload.h logMetricsSettings;
        Boolean metricsEnabled;
        ConfigPayload configPayload = config;
        if (configPayload != null && (logMetricsSettings = configPayload.getLogMetricsSettings()) != null && (metricsEnabled = logMetricsSettings.getMetricsEnabled()) != null) {
            return metricsEnabled.booleanValue();
        }
        return false;
    }

    public final String getMetricsEndpoint() {
        String str;
        boolean z10;
        ConfigPayload.f fVar = endpoints;
        String str2 = null;
        if (fVar != null) {
            str = fVar.getMetricsEndpoint();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            str2 = str;
        }
        if (str2 == null) {
            return com.vungle.ads.internal.e.DEFAULT_METRICS_ENDPOINT;
        }
        return str2;
    }

    public final String getMraidEndpoint() {
        ConfigPayload.f fVar = endpoints;
        if (fVar != null) {
            return fVar.getMraidEndpoint();
        }
        return null;
    }

    public final String getMraidJsVersion() {
        String mraidEndpoint;
        if (getMraidEndpoint() != null) {
            String str = "mraid_" + Uri.parse(mraidEndpoint).getLastPathSegment();
            if (str != null) {
                return str;
            }
        }
        return "mraid_1";
    }

    public final com.vungle.ads.internal.model.i getPlacement(String str) {
        List<com.vungle.ads.internal.model.i> list = placements;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (r.b(((com.vungle.ads.internal.model.i) next).getReferenceId(), str)) {
                obj = next;
                break;
            }
        }
        return (com.vungle.ads.internal.model.i) obj;
    }

    public final String getRiEndpoint() {
        ConfigPayload.f fVar = endpoints;
        if (fVar != null) {
            return fVar.getRiEndpoint();
        }
        return null;
    }

    public final long getSessionTimeout() {
        int i10;
        Integer sessionTimeout;
        ConfigPayload configPayload = config;
        if (configPayload != null && (sessionTimeout = configPayload.getSessionTimeout()) != null) {
            i10 = sessionTimeout.intValue();
        } else {
            i10 = DEFAULT_SESSION_TIMEOUT_SECONDS;
        }
        return i10 * 1000;
    }

    public final long getSignalsSessionTimeout() {
        int i10;
        Integer signalSessionTimeout;
        ConfigPayload configPayload = config;
        if (configPayload != null && (signalSessionTimeout = configPayload.getSignalSessionTimeout()) != null) {
            i10 = signalSessionTimeout.intValue();
        } else {
            i10 = DEFAULT_SIGNALS_SESSION_TIMEOUT_SECONDS;
        }
        return i10 * 1000;
    }

    public final ConfigPayload.IABSettings.TcfStatus getTcfStatus() {
        Integer num;
        ConfigPayload.i userPrivacy;
        ConfigPayload.IABSettings iab;
        ConfigPayload.IABSettings.TcfStatus.a aVar = ConfigPayload.IABSettings.TcfStatus.Companion;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (iab = userPrivacy.getIab()) != null) {
            num = iab.getTcfStatus();
        } else {
            num = null;
        }
        return aVar.fromRawValue(num);
    }

    public final synchronized void initWithConfig$vungle_ads_release(Context context, ConfigPayload configPayload, boolean z10, a0 a0Var) {
        xj.j b10;
        long j10;
        ConfigPayload.f fVar;
        xj.j b11;
        xj.j b12;
        r.g(context, "context");
        try {
            ServiceLocator.Companion companion = ServiceLocator.Companion;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            b10 = xj.l.b(lazyThreadSafetyMode, new c(context));
            int checkConfigPayload$vungle_ads_release = checkConfigPayload$vungle_ads_release(configPayload);
            if (checkConfigPayload$vungle_ads_release != 0) {
                if (checkConfigPayload$vungle_ads_release != 1) {
                    config = configPayload;
                    List<com.vungle.ads.internal.model.i> list = null;
                    if (configPayload != null) {
                        fVar = configPayload.getEndpoints();
                    } else {
                        fVar = null;
                    }
                    endpoints = fVar;
                    if (configPayload != null) {
                        list = configPayload.getPlacements();
                    }
                    placements = list;
                    int logLevel = getLogLevel();
                    boolean metricsEnabled = getMetricsEnabled();
                    b11 = xj.l.b(lazyThreadSafetyMode, new C0461d(context));
                    b12 = xj.l.b(lazyThreadSafetyMode, new e(context));
                    AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                    analyticsClient.initOrUpdate$vungle_ads_release(m29initWithConfig$lambda4(b11), m30initWithConfig$lambda5(b12).getLoggerExecutor(), logLevel, metricsEnabled);
                    if (!z10 && configPayload != null) {
                        updateCachedConfig(configPayload, m28initWithConfig$lambda2(b10));
                        String configExtension = configPayload.getConfigExtension();
                        if (configExtension != null) {
                            INSTANCE.updateConfigExtension$vungle_ads_release(context, configExtension);
                        }
                    }
                    if (a0Var != null) {
                        AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, a0Var, (com.vungle.ads.internal.util.n) null, (String) null, 6, (Object) null);
                    }
                    PrivacyManager.INSTANCE.updateDisableAdId(shouldDisableAdId());
                    return;
                }
                if (!z10 && configPayload != null) {
                    Long configLastValidatedTimestamp = configPayload.getConfigLastValidatedTimestamp();
                    if (configLastValidatedTimestamp != null) {
                        j10 = configLastValidatedTimestamp.longValue();
                    } else {
                        j10 = -1;
                    }
                    ConfigPayload configPayload2 = config;
                    if (configPayload2 != null) {
                        configPayload2.setConfigLastValidatedTimestamp(Long.valueOf(j10));
                    }
                    ConfigPayload configPayload3 = config;
                    if (configPayload3 != null) {
                        INSTANCE.updateCachedConfig(configPayload3, m28initWithConfig$lambda2(b10));
                    }
                }
                return;
            }
            com.vungle.ads.internal.util.o.Companion.e(TAG, "Config is not available.");
        } catch (Exception e10) {
            com.vungle.ads.internal.util.o.Companion.e(TAG, "Error while validating config: " + e10.getMessage());
        }
    }

    public final boolean isCleverCacheEnabled() {
        ConfigPayload.c cleverCache;
        Boolean enabled;
        ConfigPayload configPayload = config;
        if (configPayload != null && (cleverCache = configPayload.getCleverCache()) != null && (enabled = cleverCache.getEnabled()) != null) {
            return enabled.booleanValue();
        }
        return false;
    }

    public final boolean isReportIncentivizedEnabled() {
        Boolean isReportIncentivizedEnabled;
        ConfigPayload configPayload = config;
        if (configPayload != null && (isReportIncentivizedEnabled = configPayload.isReportIncentivizedEnabled()) != null) {
            return isReportIncentivizedEnabled.booleanValue();
        }
        return false;
    }

    public final boolean otEnabled() {
        Boolean enableOT;
        ConfigPayload configPayload = config;
        if (configPayload != null && (enableOT = configPayload.getEnableOT()) != null) {
            return enableOT.booleanValue();
        }
        return true;
    }

    public final List<com.vungle.ads.internal.model.i> placements() {
        return placements;
    }

    public final boolean retryPriorityTPATs() {
        Boolean retryPriorityTPATs;
        ConfigPayload configPayload = config;
        if (configPayload != null && (retryPriorityTPATs = configPayload.getRetryPriorityTPATs()) != null) {
            return retryPriorityTPATs.booleanValue();
        }
        return false;
    }

    public final boolean rtaDebuggingEnabled() {
        Boolean rtaDebugging;
        ConfigPayload configPayload = config;
        if (configPayload != null && (rtaDebugging = configPayload.getRtaDebugging()) != null) {
            return rtaDebugging.booleanValue();
        }
        return false;
    }

    public final void setAppId$vungle_ads_release(String applicationId2) {
        r.g(applicationId2, "applicationId");
        applicationId = applicationId2;
    }

    public final boolean shouldDisableAdId() {
        Boolean disableAdId;
        ConfigPayload configPayload = config;
        if (configPayload != null && (disableAdId = configPayload.getDisableAdId()) != null) {
            return disableAdId.booleanValue();
        }
        return true;
    }

    public final boolean signalsDisabled() {
        Boolean signalsDisabled;
        ConfigPayload configPayload = config;
        if (configPayload != null && (signalsDisabled = configPayload.getSignalsDisabled()) != null) {
            return signalsDisabled.booleanValue();
        }
        return false;
    }

    public final void updateCachedConfig(ConfigPayload config2, com.vungle.ads.internal.persistence.b filePreferences) {
        r.g(config2, "config");
        r.g(filePreferences, "filePreferences");
        try {
            String str = applicationId;
            if (str == null) {
                r.x("applicationId");
                str = null;
            }
            filePreferences.put("config_app_id", str);
            filePreferences.put("config_update_time", System.currentTimeMillis());
            kotlinx.serialization.json.a aVar = json;
            cl.c<Object> b10 = cl.k.b(aVar.a(), g0.j(ConfigPayload.class));
            r.e(b10, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            filePreferences.put("config_response", aVar.c(b10, config2));
            filePreferences.apply();
        } catch (Exception e10) {
            o.a aVar2 = com.vungle.ads.internal.util.o.Companion;
            aVar2.e(TAG, "Exception: " + e10.getMessage() + " for updating cached config");
        }
    }

    public final void updateConfigExtension$vungle_ads_release(Context context, String ext) {
        xj.j b10;
        r.g(context, "context");
        r.g(ext, "ext");
        configExt = ext;
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new g(context));
        m31updateConfigExtension$lambda1(b10).put("config_extension", ext).apply();
    }

    public final boolean validateConfig$vungle_ads_release(ConfigPayload configPayload) {
        ConfigPayload.f fVar;
        if (configPayload != null) {
            fVar = configPayload.getEndpoints();
        } else {
            fVar = null;
        }
        if (fVar != null && validateEndpoints$vungle_ads_release(configPayload.getEndpoints()) && configPayload.getPlacements() != null) {
            return true;
        }
        return false;
    }

    public final boolean validateEndpoints$vungle_ads_release(ConfigPayload.f fVar) {
        String str;
        boolean z10;
        boolean z11;
        String str2;
        boolean z12;
        String str3;
        boolean z13;
        String str4;
        boolean z14;
        String str5 = null;
        if (fVar != null) {
            str = fVar.getAdsEndpoint();
        } else {
            str = null;
        }
        boolean z15 = false;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            new InvalidEndpointError(Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT, "The ads endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
            z11 = false;
        } else {
            z11 = true;
        }
        if (fVar != null) {
            str2 = fVar.getRiEndpoint();
        } else {
            str2 = null;
        }
        if (str2 != null && str2.length() != 0) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            new InvalidEndpointError(Sdk$SDKError.Reason.INVALID_RI_ENDPOINT, "The ri endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
        }
        if (fVar != null) {
            str3 = fVar.getMraidEndpoint();
        } else {
            str3 = null;
        }
        if (str3 != null && str3.length() != 0) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z13) {
            new InvalidEndpointError(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, "The mraid endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
            z11 = false;
        }
        if (fVar != null) {
            str4 = fVar.getMetricsEndpoint();
        } else {
            str4 = null;
        }
        if (str4 != null && str4.length() != 0) {
            z14 = false;
        } else {
            z14 = true;
        }
        if (z14) {
            new InvalidEndpointError(Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT, "The metrics endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
        }
        if (fVar != null) {
            str5 = fVar.getErrorLogsEndpoint();
        }
        if (str5 == null || str5.length() == 0) {
            z15 = true;
        }
        if (z15) {
            com.vungle.ads.internal.util.o.Companion.e(TAG, "The error logging endpoint was not provided in the config.");
        }
        return z11;
    }
}
