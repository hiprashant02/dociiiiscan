package com.vungle.ads.internal.network;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.UserAgentError;
import com.vungle.ads.b0;
import com.vungle.ads.c0;
import com.vungle.ads.d0;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.model.e;
import com.vungle.ads.internal.model.f;
import com.vungle.ads.internal.privacy.COPPA;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk$MetricBatch;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKErrorBatch;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.util.n;
import com.vungle.ads.internal.util.o;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kotlin.text.u;
import kotlinx.serialization.json.o;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.m;
import okio.q;
import xj.e0;
/* compiled from: VungleApiClient.kt */
/* loaded from: classes5.dex */
public final class j {
    private static final String TAG = "VungleApiClient";
    private com.vungle.ads.internal.model.b advertisingInfo;
    private VungleApi api;
    private com.vungle.ads.internal.model.c appBody;
    private final Context applicationContext;
    private com.vungle.ads.internal.model.f baseDeviceInfo;
    private final com.vungle.ads.internal.persistence.b filePreferences;
    private VungleApi gzipApi;
    private Boolean isGooglePlayServicesAvailable;
    private final com.vungle.ads.internal.platform.d platform;
    private Interceptor responseInterceptor;
    private Map<String, Long> retryAfterDataMap;
    private final xj.j signalManager$delegate;
    private String uaString;
    public static final b Companion = new b(null);
    private static final String BASE_URL = "https://config.ads.vungle.com/";
    private static final Set<Interceptor> networkInterceptors = new HashSet();
    private static final Set<Interceptor> logInterceptors = new HashSet();
    private static final kotlinx.serialization.json.a json = o.b(null, a.INSTANCE, 1, null);

    /* compiled from: VungleApiClient.kt */
    /* loaded from: classes5.dex */
    static final class a extends s implements jk.l<kotlinx.serialization.json.d, e0> {
        public static final a INSTANCE = new a();

        a() {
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

    /* compiled from: VungleApiClient.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final String getBASE_URL$vungle_ads_release() {
            return j.BASE_URL;
        }

        public final void reset$vungle_ads_release() {
            l.INSTANCE.reset();
        }
    }

    /* compiled from: VungleApiClient.kt */
    /* loaded from: classes5.dex */
    public static final class c implements Interceptor {
        private static final String CONTENT_ENCODING = "Content-Encoding";
        public static final a Companion = new a(null);
        private static final String GZIP = "gzip";

        /* compiled from: VungleApiClient.kt */
        /* loaded from: classes5.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                this();
            }
        }

        /* compiled from: VungleApiClient.kt */
        /* loaded from: classes5.dex */
        public static final class b extends RequestBody {
            final /* synthetic */ okio.e $output;
            final /* synthetic */ RequestBody $requestBody;

            b(RequestBody requestBody, okio.e eVar) {
                this.$requestBody = requestBody;
                this.$output = eVar;
            }

            @Override // okhttp3.RequestBody
            public long contentLength() {
                return this.$output.C0();
            }

            @Override // okhttp3.RequestBody
            public MediaType contentType() {
                return this.$requestBody.contentType();
            }

            @Override // okhttp3.RequestBody
            public void writeTo(okio.f sink) {
                r.g(sink, "sink");
                sink.c1(this.$output.G0());
            }
        }

        private final RequestBody gzip(RequestBody requestBody) {
            okio.e eVar = new okio.e();
            okio.f c10 = q.c(new m(eVar));
            requestBody.writeTo(c10);
            c10.close();
            return new b(requestBody, eVar);
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) {
            r.g(chain, "chain");
            Request request = chain.request();
            RequestBody body = request.body();
            if (body != null && request.header(CONTENT_ENCODING) == null) {
                return chain.proceed(request.newBuilder().header(CONTENT_ENCODING, GZIP).method(request.method(), gzip(body)).build());
            }
            return chain.proceed(request);
        }
    }

    /* compiled from: VungleApiClient.kt */
    /* loaded from: classes5.dex */
    public static final class d extends ProxySelector {
        d() {
        }

        @Override // java.net.ProxySelector
        public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
            try {
                ProxySelector.getDefault().connectFailed(uri, socketAddress, iOException);
            } catch (Exception unused) {
            }
        }

        @Override // java.net.ProxySelector
        public List<Proxy> select(URI uri) {
            List<Proxy> d10;
            try {
                List<Proxy> select = ProxySelector.getDefault().select(uri);
                r.f(select, "{\n                      …ri)\n                    }");
                return select;
            } catch (Exception unused) {
                d10 = yj.q.d(Proxy.NO_PROXY);
                return d10;
            }
        }
    }

    /* compiled from: VungleApiClient.kt */
    /* loaded from: classes5.dex */
    public static final class e implements androidx.core.util.a<String> {
        final /* synthetic */ b0 $uaMetric;
        final /* synthetic */ j this$0;

        e(b0 b0Var, j jVar) {
            this.$uaMetric = b0Var;
            this.this$0 = jVar;
        }

        @Override // androidx.core.util.a
        public void accept(String str) {
            if (str == null) {
                com.vungle.ads.internal.util.o.Companion.e(j.TAG, "Cannot Get UserAgent. Setting Default Device UserAgent");
                new UserAgentError().logErrorNoReturnValue$vungle_ads_release();
                return;
            }
            this.$uaMetric.markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.$uaMetric, (n) null, (String) null, 6, (Object) null);
            this.this$0.uaString = str;
        }
    }

    /* compiled from: VungleApiClient.kt */
    /* loaded from: classes5.dex */
    public static final class f implements com.vungle.ads.internal.network.b<Void> {
        final /* synthetic */ AnalyticsClient.a $requestListener;

        f(AnalyticsClient.a aVar) {
            this.$requestListener = aVar;
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(com.vungle.ads.internal.network.a<Void> aVar, Throwable th2) {
            this.$requestListener.onFailure();
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(com.vungle.ads.internal.network.a<Void> aVar, com.vungle.ads.internal.network.e<Void> eVar) {
            this.$requestListener.onSuccess();
        }
    }

    /* compiled from: VungleApiClient.kt */
    /* loaded from: classes5.dex */
    public static final class g implements com.vungle.ads.internal.network.b<Void> {
        final /* synthetic */ AnalyticsClient.a $requestListener;

        g(AnalyticsClient.a aVar) {
            this.$requestListener = aVar;
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(com.vungle.ads.internal.network.a<Void> aVar, Throwable th2) {
            this.$requestListener.onFailure();
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(com.vungle.ads.internal.network.a<Void> aVar, com.vungle.ads.internal.network.e<Void> eVar) {
            this.$requestListener.onSuccess();
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class i extends s implements jk.a<com.vungle.ads.internal.signals.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.signals.b] */
        @Override // jk.a
        public final com.vungle.ads.internal.signals.b invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.signals.b.class);
        }
    }

    public j(Context applicationContext, com.vungle.ads.internal.platform.d platform, com.vungle.ads.internal.persistence.b filePreferences) {
        xj.j b10;
        r.g(applicationContext, "applicationContext");
        r.g(platform, "platform");
        r.g(filePreferences, "filePreferences");
        this.applicationContext = applicationContext;
        this.platform = platform;
        this.filePreferences = filePreferences;
        this.uaString = System.getProperty("http.agent");
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new i(applicationContext));
        this.signalManager$delegate = b10;
        this.retryAfterDataMap = new ConcurrentHashMap();
        this.responseInterceptor = new com.vungle.ads.internal.network.i(this);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder proxySelector = builder.readTimeout(60L, timeUnit).connectTimeout(60L, timeUnit).addInterceptor(this.responseInterceptor).proxySelector(new d());
        OkHttpClient build = proxySelector.build();
        OkHttpClient build2 = proxySelector.addInterceptor(new c()).build();
        this.api = new k(build);
        this.gzipApi = new k(build2);
    }

    private final String bodyToString(RequestBody requestBody) {
        try {
            okio.e eVar = new okio.e();
            if (requestBody == null) {
                return "";
            }
            requestBody.writeTo(eVar);
            return eVar.Y0();
        } catch (Exception unused) {
            return "";
        }
    }

    private final Response defaultErrorResponse(Request request) {
        return new Response.Builder().request(request).code(500).protocol(Protocol.HTTP_1_1).message("Server is busy").body(ResponseBody.Companion.create("{\"Error\":\"Server is busy\"}", MediaType.Companion.parse("application/json"))).build();
    }

    private final com.vungle.ads.internal.model.f getBasicDeviceBody(Context context) {
        String str;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        r.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        String MANUFACTURER = Build.MANUFACTURER;
        r.f(MANUFACTURER, "MANUFACTURER");
        String MODEL = Build.MODEL;
        r.f(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        r.f(RELEASE, "RELEASE");
        String carrierName$vungle_ads_release = com.vungle.ads.internal.platform.c.Companion.getCarrierName$vungle_ads_release(context);
        if (r.b("Amazon", MANUFACTURER)) {
            str = "amazon";
        } else {
            str = "android";
        }
        com.vungle.ads.internal.model.f fVar = new com.vungle.ads.internal.model.f(MANUFACTURER, MODEL, RELEASE, carrierName$vungle_ads_release, str, displayMetrics.widthPixels, displayMetrics.heightPixels, this.uaString, (String) null, (Integer) null, (f.c) null, 1792, (kotlin.jvm.internal.j) null);
        try {
            String userAgent = this.platform.getUserAgent();
            this.uaString = userAgent;
            fVar.setUa(userAgent);
            initUserAgentLazy();
            com.vungle.ads.internal.model.b bVar = this.advertisingInfo;
            if (bVar == null) {
                bVar = this.platform.getAdvertisingInfo();
            }
            this.advertisingInfo = bVar;
        } catch (Exception e10) {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.e(TAG, "Cannot Get UserAgent. Setting Default Device UserAgent." + e10.getLocalizedMessage());
        }
        return fVar;
    }

    private final String getConnectionType() {
        if (androidx.core.content.b.checkSelfPermission(this.applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            Object systemService = this.applicationContext.getSystemService("connectivity");
            r.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type != 1 && type != 6) {
                        if (type != 7) {
                            if (type != 9) {
                                return "UNKNOWN";
                            }
                            return "ETHERNET";
                        }
                        return "BLUETOOTH";
                    }
                    return "WIFI";
                }
                return "MOBILE";
            }
            return "NONE";
        }
        return null;
    }

    private final com.vungle.ads.internal.model.f getDeviceBody() {
        return getDeviceBody$vungle_ads_release(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.vungle.ads.internal.model.e.h getExtBody(boolean r8) {
        /*
            r7 = this;
            com.vungle.ads.internal.d r0 = com.vungle.ads.internal.d.INSTANCE
            java.lang.String r0 = r0.getConfigExtension()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L17
            int r3 = r0.length()
            if (r3 != 0) goto L12
            r3 = r1
            goto L13
        L12:
            r3 = r2
        L13:
            if (r3 != r1) goto L17
            r3 = r1
            goto L18
        L17:
            r3 = r2
        L18:
            if (r3 == 0) goto L22
            com.vungle.ads.internal.persistence.b r0 = r7.filePreferences
            java.lang.String r3 = "config_extension"
            java.lang.String r0 = r0.getString(r3)
        L22:
            r3 = 0
            if (r8 != 0) goto L27
        L25:
            r8 = r3
            goto L4e
        L27:
            com.vungle.ads.internal.signals.b r8 = r7.getSignalManager()     // Catch: java.lang.Exception -> L30
            java.lang.String r8 = r8.generateSignals()     // Catch: java.lang.Exception -> L30
            goto L4e
        L30:
            r8 = move-exception
            com.vungle.ads.internal.util.o$a r4 = com.vungle.ads.internal.util.o.Companion
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Couldn't convert signals for sending. Error: "
            r5.append(r6)
            java.lang.String r8 = r8.getMessage()
            r5.append(r8)
            java.lang.String r8 = r5.toString()
            java.lang.String r5 = "VungleApiClient"
            r4.e(r5, r8)
            goto L25
        L4e:
            if (r0 == 0) goto L59
            int r4 = r0.length()
            if (r4 != 0) goto L57
            goto L59
        L57:
            r4 = r2
            goto L5a
        L59:
            r4 = r1
        L5a:
            if (r4 == 0) goto L69
            if (r8 == 0) goto L66
            int r4 = r8.length()
            if (r4 != 0) goto L65
            goto L66
        L65:
            r1 = r2
        L66:
            if (r1 == 0) goto L69
            return r3
        L69:
            com.vungle.ads.internal.model.e$h r1 = new com.vungle.ads.internal.model.e$h
            com.vungle.ads.internal.d r2 = com.vungle.ads.internal.d.INSTANCE
            long r2 = r2.configLastValidatedTimestamp()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.<init>(r0, r8, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.network.j.getExtBody(boolean):com.vungle.ads.internal.model.e$h");
    }

    static /* synthetic */ e.h getExtBody$default(j jVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return jVar.getExtBody(z10);
    }

    private final String getPlacementID(RequestBody requestBody) {
        List<String> placements;
        try {
            kotlinx.serialization.json.a aVar = json;
            String bodyToString = bodyToString(requestBody);
            cl.c<Object> b10 = cl.k.b(aVar.a(), g0.j(com.vungle.ads.internal.model.e.class));
            r.e(b10, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            e.i request = ((com.vungle.ads.internal.model.e) aVar.b(b10, bodyToString)).getRequest();
            if (request == null || (placements = request.getPlacements()) == null) {
                return "";
            }
            String str = placements.get(0);
            if (str == null) {
                return "";
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    private final com.vungle.ads.internal.signals.b getSignalManager() {
        return (com.vungle.ads.internal.signals.b) this.signalManager$delegate.getValue();
    }

    private final e.j getUserBody(boolean z10) {
        e.j jVar = new e.j((e.f) null, (e.c) null, (e.d) null, (ki.b) null, (e.g) null, 31, (kotlin.jvm.internal.j) null);
        PrivacyManager privacyManager = PrivacyManager.INSTANCE;
        jVar.setGdpr(new e.f(privacyManager.getConsentStatus(), privacyManager.getConsentSource(), privacyManager.getConsentTimestamp(), privacyManager.getConsentMessageVersion()));
        jVar.setCcpa(new e.c(privacyManager.getCcpaStatus()));
        if (privacyManager.getCoppaStatus() != COPPA.COPPA_NOTSET) {
            jVar.setCoppa(new e.d(privacyManager.getCoppaStatus().getValue()));
        }
        if (privacyManager.shouldSendTCFString()) {
            jVar.setIab(new e.g(privacyManager.getIABTCFString()));
        }
        if (z10) {
            jVar.setFpd(d0.firstPartyData);
        }
        return jVar;
    }

    static /* synthetic */ e.j getUserBody$default(j jVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return jVar.getUserBody(z10);
    }

    private final void initUserAgentLazy() {
        b0 b0Var = new b0(Sdk$SDKMetric.SDKMetricType.USER_AGENT_LOAD_DURATION_MS);
        b0Var.markStart();
        this.platform.getUserAgentLazy(new e(b0Var, this));
    }

    public static /* synthetic */ com.vungle.ads.internal.model.g pingTPAT$default(j jVar, String str, Map map, String str2, HttpMethod httpMethod, n nVar, int i10, Object obj) {
        Map map2;
        String str3;
        n nVar2;
        if ((i10 & 2) != 0) {
            map2 = null;
        } else {
            map2 = map;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        } else {
            str3 = str2;
        }
        if ((i10 & 8) != 0) {
            httpMethod = HttpMethod.GET;
        }
        HttpMethod httpMethod2 = httpMethod;
        if ((i10 & 16) != 0) {
            nVar2 = null;
        } else {
            nVar2 = nVar;
        }
        return jVar.pingTPAT(str, map2, str3, httpMethod2, nVar2);
    }

    public static /* synthetic */ com.vungle.ads.internal.model.e requestBody$default(j jVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        return jVar.requestBody(z10, z11);
    }

    /* renamed from: responseInterceptor$lambda-0 */
    public static final Response m61responseInterceptor$lambda0(j this$0, Interceptor.Chain chain) {
        boolean z10;
        boolean w10;
        r.g(this$0, "this$0");
        r.g(chain, "chain");
        Request request = chain.request();
        try {
            try {
                Response proceed = chain.proceed(request);
                String str = proceed.headers().get("Retry-After");
                boolean z11 = true;
                if (str != null && str.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    try {
                        long parseLong = Long.parseLong(str);
                        if (parseLong > 0) {
                            String encodedPath = request.url().encodedPath();
                            long currentTimeMillis = (parseLong * 1000) + System.currentTimeMillis();
                            w10 = u.w(encodedPath, "ads", false, 2, null);
                            if (w10) {
                                String placementID = this$0.getPlacementID(request.body());
                                if (placementID.length() <= 0) {
                                    z11 = false;
                                }
                                if (z11) {
                                    this$0.retryAfterDataMap.put(placementID, Long.valueOf(currentTimeMillis));
                                    return proceed;
                                }
                                return proceed;
                            }
                            return proceed;
                        }
                        return proceed;
                    } catch (Exception unused) {
                        com.vungle.ads.internal.util.o.Companion.d(TAG, "Retry-After value is not an valid value");
                        return proceed;
                    }
                }
                return proceed;
            } catch (Exception e10) {
                com.vungle.ads.internal.util.o.Companion.e(TAG, "Exception: " + e10.getMessage() + " for " + request.url());
                return this$0.defaultErrorResponse(request);
            }
        } catch (OutOfMemoryError unused2) {
            com.vungle.ads.internal.util.o.Companion.e(TAG, "OOM for " + request.url());
            return this$0.defaultErrorResponse(request);
        }
    }

    public final void addPlaySvcAvailabilityInCookie(boolean z10) {
        this.filePreferences.put("isPlaySvcAvailable", z10).apply();
    }

    public final boolean checkIsRetryAfterActive(String placementID) {
        long j10;
        r.g(placementID, "placementID");
        Long l10 = this.retryAfterDataMap.get(placementID);
        if (l10 != null) {
            j10 = l10.longValue();
        } else {
            j10 = 0;
        }
        if (j10 > System.currentTimeMillis()) {
            return true;
        }
        this.retryAfterDataMap.remove(placementID);
        return false;
    }

    public final com.vungle.ads.internal.network.a<ConfigPayload> config() {
        boolean w10;
        com.vungle.ads.internal.model.c cVar = this.appBody;
        if (cVar == null) {
            return null;
        }
        com.vungle.ads.internal.model.e eVar = new com.vungle.ads.internal.model.e(getDeviceBody$vungle_ads_release(true), cVar, getUserBody$default(this, false, 1, null), (e.h) null, (e.i) null, 24, (kotlin.jvm.internal.j) null);
        e.h extBody$default = getExtBody$default(this, false, 1, null);
        if (extBody$default != null) {
            eVar.setExt(extBody$default);
        }
        com.vungle.ads.internal.util.g gVar = com.vungle.ads.internal.util.g.INSTANCE;
        String str = BASE_URL;
        if (!gVar.isValidUrl(str)) {
            str = "https://config.ads.vungle.com/";
        }
        w10 = u.w(str, "/", false, 2, null);
        if (!w10) {
            str = str + '/';
        }
        return this.api.config(l.INSTANCE.getHeaderUa(), str + "config", eVar);
    }

    public final com.vungle.ads.internal.model.c getAppBody$vungle_ads_release() {
        return this.appBody;
    }

    public final String getConnectionTypeDetail(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 20) {
                    switch (i10) {
                        case 4:
                            return "wcdma";
                        case 5:
                            return "cdma_evdo_0";
                        case 6:
                            return "cdma_evdo_a";
                        case 7:
                            return "cdma_1xrtt";
                        case 8:
                            return "hsdpa";
                        case 9:
                            return "hsupa";
                        default:
                            switch (i10) {
                                case 12:
                                    return "cdma_evdo_b";
                                case 13:
                                    return "lte";
                                case 14:
                                    return "hrpd";
                                default:
                                    return "unknown";
                            }
                    }
                }
                return "5g";
            }
            return "edge";
        }
        return "gprs";
    }

    public final String getConnectionTypeDetail$vungle_ads_release() {
        if (androidx.core.content.b.checkSelfPermission(this.applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            Object systemService = this.applicationContext.getSystemService("connectivity");
            r.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return getConnectionTypeDetail(activeNetworkInfo.getSubtype());
            }
            return "unknown";
        }
        return null;
    }

    public final synchronized com.vungle.ads.internal.model.f getDeviceBody$vungle_ads_release(boolean z10) {
        com.vungle.ads.internal.model.f copy;
        String str;
        Boolean bool;
        f.c cVar;
        int i10;
        String str2;
        int i11;
        boolean z11;
        com.vungle.ads.internal.model.f fVar = this.baseDeviceInfo;
        if (fVar == null) {
            fVar = getBasicDeviceBody(this.applicationContext);
            this.baseDeviceInfo = fVar;
        }
        copy = r2.copy((r24 & 1) != 0 ? r2.make : null, (r24 & 2) != 0 ? r2.model : null, (r24 & 4) != 0 ? r2.osv : null, (r24 & 8) != 0 ? r2.carrier : null, (r24 & 16) != 0 ? r2.os : null, (r24 & 32) != 0 ? r2.f41047w : 0, (r24 & 64) != 0 ? r2.f41045h : 0, (r24 & 128) != 0 ? r2.f41046ua : null, (r24 & 256) != 0 ? r2.ifa : null, (r24 & 512) != 0 ? r2.lmt : null, (r24 & 1024) != 0 ? fVar.ext : null);
        f.c cVar2 = new f.c(false, (String) null, (Integer) null, 0.0f, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, false, 0, false, (String) null, (String) null, (Long) null, (Long) null, (Long) null, 2097151, (kotlin.jvm.internal.j) null);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = this.applicationContext.getSystemService("window");
        r.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        copy.setH(displayMetrics.heightPixels);
        copy.setW(displayMetrics.widthPixels);
        com.vungle.ads.internal.model.b bVar = this.advertisingInfo;
        if (bVar == null) {
            bVar = this.platform.getAdvertisingInfo();
        }
        this.advertisingInfo = bVar;
        if (bVar != null) {
            str = bVar.getAdvertisingId();
        } else {
            str = null;
        }
        com.vungle.ads.internal.model.b bVar2 = this.advertisingInfo;
        if (bVar2 != null) {
            bool = Boolean.valueOf(bVar2.getLimitAdTracking());
        } else {
            bool = null;
        }
        PrivacyManager privacyManager = PrivacyManager.INSTANCE;
        if (privacyManager.shouldSendAdIds()) {
            if (str != null) {
                if (r.b("Amazon", Build.MANUFACTURER)) {
                    cVar = cVar2;
                    cVar.setAmazonAdvertisingId(str);
                } else {
                    cVar = cVar2;
                    cVar.setGaid(str);
                }
                copy.setIfa(str);
            } else {
                cVar = cVar2;
                copy.setIfa("");
            }
        } else {
            cVar = cVar2;
        }
        if (z10 || !privacyManager.shouldSendAdIds()) {
            copy.setIfa(null);
            cVar.setGaid(null);
            cVar.setAmazonAdvertisingId(null);
        }
        Boolean bool2 = Boolean.TRUE;
        int i12 = 0;
        if (r.b(bool, bool2)) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        copy.setLmt(i10);
        cVar.setGooglePlayServicesAvailable(r.b(bool2, isGooglePlayServicesAvailable()));
        if (privacyManager.allowDeviceIDFromTCF() != PrivacyManager.DeviceIdAllowed.DISABLE_ID) {
            String appSetId = this.platform.getAppSetId();
            if (appSetId != null) {
                cVar.setAppSetId(appSetId);
            }
            Integer appSetIdScope = this.platform.getAppSetIdScope();
            if (appSetIdScope != null) {
                cVar.setAppSetIdScope(Integer.valueOf(appSetIdScope.intValue()));
            }
        }
        Intent registerReceiver = this.applicationContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver != null) {
            int intExtra = registerReceiver.getIntExtra("level", -1);
            int intExtra2 = registerReceiver.getIntExtra("scale", -1);
            if (intExtra > 0 && intExtra2 > 0) {
                cVar.setBatteryLevel(intExtra / intExtra2);
            }
            int intExtra3 = registerReceiver.getIntExtra("status", -1);
            if (intExtra3 != -1) {
                if (intExtra3 != 2 && intExtra3 != 5) {
                    str2 = "NOT_CHARGING";
                } else {
                    int intExtra4 = registerReceiver.getIntExtra("plugged", -1);
                    if (intExtra4 != 1) {
                        if (intExtra4 != 2) {
                            if (intExtra4 != 4) {
                                str2 = "BATTERY_PLUGGED_OTHERS";
                            } else {
                                str2 = "BATTERY_PLUGGED_WIRELESS";
                            }
                        } else {
                            str2 = "BATTERY_PLUGGED_USB";
                        }
                    } else {
                        str2 = "BATTERY_PLUGGED_AC";
                    }
                }
            } else {
                str2 = "UNKNOWN";
            }
        } else {
            str2 = "UNKNOWN";
        }
        cVar.setBatteryState(str2);
        Object systemService2 = this.applicationContext.getSystemService("power");
        r.e(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
        cVar.setBatterySaverEnabled(((PowerManager) systemService2).isPowerSaveMode() ? 1 : 0);
        String connectionType = getConnectionType();
        if (connectionType != null) {
            cVar.setConnectionType(connectionType);
        }
        String connectionTypeDetail$vungle_ads_release = getConnectionTypeDetail$vungle_ads_release();
        if (connectionTypeDetail$vungle_ads_release != null) {
            cVar.setConnectionTypeDetail(connectionTypeDetail$vungle_ads_release);
        }
        cVar.setLocale(Locale.getDefault().toString());
        cVar.setLanguage(Locale.getDefault().getLanguage());
        cVar.setTimeZone(TimeZone.getDefault().getID());
        cVar.setVolumeLevel(this.platform.getVolumeLevel());
        if (this.platform.isSoundEnabled()) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        cVar.setSoundEnabled(i11);
        if (r.b("Amazon", Build.MANUFACTURER)) {
            z11 = this.applicationContext.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
        } else {
            Object systemService3 = this.applicationContext.getSystemService("uimode");
            r.e(systemService3, "null cannot be cast to non-null type android.app.UiModeManager");
            if (((UiModeManager) systemService3).getCurrentModeType() == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        cVar.setTv(z11);
        cVar.setSideloadEnabled(this.platform.isSideLoaded());
        if (this.platform.isSdCardPresent()) {
            i12 = 1;
        }
        cVar.setSdCardAvailable(i12);
        if (com.vungle.ads.internal.d.INSTANCE.otEnabled()) {
            cVar.setOit(Long.valueOf(this.platform.getOSInstallationTime()));
            cVar.setOrt(Long.valueOf(this.platform.getLastBootTime()));
            cVar.setObt(Long.valueOf(this.platform.getBuildTime()));
        }
        copy.setUa(this.uaString);
        copy.setExt(cVar);
        return copy;
    }

    public final VungleApi getGzipApi$vungle_ads_release() {
        return this.gzipApi;
    }

    public final Boolean getPlayServicesAvailabilityFromAPI() {
        boolean z10;
        Boolean bool = null;
        try {
            GoogleApiAvailabilityLight googleApiAvailabilityLight = GoogleApiAvailabilityLight.getInstance();
            r.f(googleApiAvailabilityLight, "getInstance()");
            if (googleApiAvailabilityLight.isGooglePlayServicesAvailable(this.applicationContext) == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            bool = Boolean.valueOf(z10);
            addPlaySvcAvailabilityInCookie(bool.booleanValue());
            return bool;
        } catch (Exception unused) {
            com.vungle.ads.internal.util.o.Companion.w(TAG, "Unexpected exception from Play services lib.");
            return bool;
        } catch (NoClassDefFoundError unused2) {
            com.vungle.ads.internal.util.o.Companion.w(TAG, "Play services Not available");
            Boolean bool2 = Boolean.FALSE;
            try {
                addPlaySvcAvailabilityInCookie(false);
                return bool2;
            } catch (Exception unused3) {
                com.vungle.ads.internal.util.o.Companion.w(TAG, "Failure to write GPS availability to DB");
                return bool2;
            }
        }
    }

    public final Boolean getPlayServicesAvailabilityFromCookie() {
        return this.filePreferences.getBoolean("isPlaySvcAvailable");
    }

    public final Interceptor getResponseInterceptor$vungle_ads_release() {
        return this.responseInterceptor;
    }

    public final Map<String, Long> getRetryAfterDataMap$vungle_ads_release() {
        return this.retryAfterDataMap;
    }

    public final long getRetryAfterHeaderValue(String placementID) {
        r.g(placementID, "placementID");
        Long l10 = this.retryAfterDataMap.get(placementID);
        if (l10 != null) {
            return l10.longValue();
        }
        return 0L;
    }

    public final synchronized void initialize(String appId) {
        PackageInfo packageInfo;
        PackageManager.PackageInfoFlags of2;
        r.g(appId, "appId");
        l.INSTANCE.setAppId(appId);
        String str = "1.0";
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                PackageManager packageManager = this.applicationContext.getPackageManager();
                String packageName = this.applicationContext.getPackageName();
                of2 = PackageManager.PackageInfoFlags.of(0L);
                packageInfo = packageManager.getPackageInfo(packageName, of2);
                r.f(packageInfo, "{\n                    ap…      )\n                }");
            } else {
                packageInfo = this.applicationContext.getPackageManager().getPackageInfo(this.applicationContext.getPackageName(), 0);
                r.f(packageInfo, "{\n                    ap…      )\n                }");
            }
            String str2 = packageInfo.versionName;
            r.f(str2, "packageInfo.versionName");
            str = str2;
        } catch (Exception unused) {
        }
        l.INSTANCE.setAppVersion(str);
        this.baseDeviceInfo = getBasicDeviceBody(this.applicationContext);
        String packageName2 = this.applicationContext.getPackageName();
        r.f(packageName2, "applicationContext.packageName");
        this.appBody = new com.vungle.ads.internal.model.c(packageName2, str, appId);
        this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromAPI();
    }

    public final Boolean isGooglePlayServicesAvailable() {
        if (this.isGooglePlayServicesAvailable == null) {
            this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromCookie();
        }
        if (this.isGooglePlayServicesAvailable == null) {
            this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromAPI();
        }
        return this.isGooglePlayServicesAvailable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x008b, code lost:
        r3 = java.lang.Integer.valueOf(r3.code());
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0085, code lost:
        r3 = r2.raw();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0089, code lost:
        if (r3 == null) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.vungle.ads.internal.model.g pingTPAT(java.lang.String r18, java.util.Map<java.lang.String, java.lang.String> r19, java.lang.String r20, com.vungle.ads.internal.network.HttpMethod r21, com.vungle.ads.internal.util.n r22) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.network.j.pingTPAT(java.lang.String, java.util.Map, java.lang.String, com.vungle.ads.internal.network.HttpMethod, com.vungle.ads.internal.util.n):com.vungle.ads.internal.model.g");
    }

    public final void reportErrors(BlockingQueue<Sdk$SDKError.a> errors, AnalyticsClient.a requestListener) {
        boolean z10;
        long j10;
        r.g(errors, "errors");
        r.g(requestListener, "requestListener");
        String errorLoggingEndpoint = com.vungle.ads.internal.d.INSTANCE.getErrorLoggingEndpoint();
        if (errorLoggingEndpoint.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            requestListener.onFailure();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        for (Sdk$SDKError.a aVar : errors) {
            aVar.setSessionId(getSignalManager().getUuid());
            com.vungle.ads.internal.model.i placement = com.vungle.ads.internal.d.INSTANCE.getPlacement(aVar.getPlacementReferenceId());
            if (placement != null) {
                if (placement.getHeaderBidding()) {
                    j10 = 1;
                } else {
                    j10 = 0;
                }
                aVar.setIsHbPlacement(j10);
                String type = placement.getType();
                if (type == null) {
                    type = "";
                }
                aVar.setPlacementType(type);
            }
            String connectionType = getConnectionType();
            if (connectionType != null) {
                aVar.setConnectionType(connectionType);
            }
            String connectionTypeDetail$vungle_ads_release = getConnectionTypeDetail$vungle_ads_release();
            if (connectionTypeDetail$vungle_ads_release != null) {
                aVar.setConnectionTypeDetail(connectionTypeDetail$vungle_ads_release);
            }
            Sdk$SDKError build = aVar.build();
            com.vungle.ads.internal.util.o.Companion.e(TAG, "Sending Error: " + build.getReason());
            linkedBlockingQueue.add(build);
        }
        Sdk$SDKErrorBatch build2 = Sdk$SDKErrorBatch.newBuilder().addAllErrors(linkedBlockingQueue).build();
        RequestBody.Companion companion = RequestBody.Companion;
        byte[] byteArray = build2.toByteArray();
        r.f(byteArray, "batch.toByteArray()");
        this.api.sendErrors(l.INSTANCE.getHeaderUa(), errorLoggingEndpoint, companion.create(byteArray, MediaType.Companion.parse("application/x-protobuf"), 0, build2.toByteArray().length)).enqueue(new f(requestListener));
    }

    public final void reportMetrics(BlockingQueue<Sdk$SDKMetric.a> metrics, AnalyticsClient.a requestListener) {
        boolean z10;
        long j10;
        r.g(metrics, "metrics");
        r.g(requestListener, "requestListener");
        String metricsEndpoint = com.vungle.ads.internal.d.INSTANCE.getMetricsEndpoint();
        if (metricsEndpoint.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            requestListener.onFailure();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        for (Sdk$SDKMetric.a aVar : metrics) {
            aVar.setSessionId(getSignalManager().getUuid());
            com.vungle.ads.internal.model.i placement = com.vungle.ads.internal.d.INSTANCE.getPlacement(aVar.getPlacementReferenceId());
            if (placement != null) {
                if (placement.getHeaderBidding()) {
                    j10 = 1;
                } else {
                    j10 = 0;
                }
                aVar.setIsHbPlacement(j10);
                String type = placement.getType();
                if (type == null) {
                    type = "";
                }
                aVar.setPlacementType(type);
            }
            String connectionType = getConnectionType();
            if (connectionType != null) {
                aVar.setConnectionType(connectionType);
            }
            String connectionTypeDetail$vungle_ads_release = getConnectionTypeDetail$vungle_ads_release();
            if (connectionTypeDetail$vungle_ads_release != null) {
                aVar.setConnectionTypeDetail(connectionTypeDetail$vungle_ads_release);
            }
            Sdk$SDKMetric build = aVar.build();
            o.a aVar2 = com.vungle.ads.internal.util.o.Companion;
            aVar2.e(TAG, "Sending Metric: " + build.getType());
            linkedBlockingQueue.add(build);
        }
        RequestBody.Companion companion = RequestBody.Companion;
        MediaType parse = MediaType.Companion.parse("application/x-protobuf");
        byte[] byteArray = Sdk$MetricBatch.newBuilder().addAllMetrics(linkedBlockingQueue).build().toByteArray();
        r.f(byteArray, "batch.toByteArray()");
        this.api.sendMetrics(l.INSTANCE.getHeaderUa(), metricsEndpoint, RequestBody.Companion.create$default(companion, parse, byteArray, 0, 0, 12, (Object) null)).enqueue(new g(requestListener));
    }

    public final com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.a> requestAd(String placement, c0 c0Var) {
        List d10;
        r.g(placement, "placement");
        com.vungle.ads.internal.d dVar = com.vungle.ads.internal.d.INSTANCE;
        String adsEndpoint = dVar.getAdsEndpoint();
        com.vungle.ads.internal.model.e requestBody = requestBody(!dVar.signalsDisabled(), dVar.fpdEnabled());
        d10 = yj.q.d(placement);
        e.i iVar = new e.i(d10, (e.b) null, (Long) null, (String) null, (String) null, (String) null, 62, (kotlin.jvm.internal.j) null);
        if (c0Var != null) {
            iVar.setAdSize(new e.b(c0Var.getWidth(), c0Var.getHeight()));
        }
        requestBody.setRequest(iVar);
        return this.gzipApi.ads(l.INSTANCE.getHeaderUa(), adsEndpoint, requestBody);
    }

    public final com.vungle.ads.internal.model.e requestBody(boolean z10, boolean z11) {
        com.vungle.ads.internal.model.e eVar = new com.vungle.ads.internal.model.e(getDeviceBody(), this.appBody, getUserBody(z11), (e.h) null, (e.i) null, 24, (kotlin.jvm.internal.j) null);
        e.h extBody = getExtBody(z10);
        if (extBody != null) {
            eVar.setExt(extBody);
        }
        return eVar;
    }

    public final com.vungle.ads.internal.network.a<Void> ri(e.i request) {
        boolean z10;
        com.vungle.ads.internal.model.c cVar;
        r.g(request, "request");
        String riEndpoint = com.vungle.ads.internal.d.INSTANCE.getRiEndpoint();
        if (riEndpoint != null && riEndpoint.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || (cVar = this.appBody) == null) {
            return null;
        }
        com.vungle.ads.internal.model.e eVar = new com.vungle.ads.internal.model.e(getDeviceBody(), cVar, getUserBody$default(this, false, 1, null), (e.h) null, (e.i) null, 24, (kotlin.jvm.internal.j) null);
        eVar.setRequest(request);
        e.h extBody$default = getExtBody$default(this, false, 1, null);
        if (extBody$default != null) {
            eVar.setExt(extBody$default);
        }
        return this.api.ri(l.INSTANCE.getHeaderUa(), riEndpoint, eVar);
    }

    public final void sendAdMarkup(String adMarkup, String endpoint) {
        r.g(adMarkup, "adMarkup");
        r.g(endpoint, "endpoint");
        this.api.sendAdMarkup(endpoint, RequestBody.Companion.create(adMarkup, MediaType.Companion.parse("application/json"))).enqueue(new h());
    }

    public final void setAppBody$vungle_ads_release(com.vungle.ads.internal.model.c cVar) {
        this.appBody = cVar;
    }

    public final void setGzipApi$vungle_ads_release(VungleApi vungleApi) {
        r.g(vungleApi, "<set-?>");
        this.gzipApi = vungleApi;
    }

    public final void setResponseInterceptor$vungle_ads_release(Interceptor interceptor) {
        r.g(interceptor, "<set-?>");
        this.responseInterceptor = interceptor;
    }

    public final void setRetryAfterDataMap$vungle_ads_release(Map<String, Long> map) {
        r.g(map, "<set-?>");
        this.retryAfterDataMap = map;
    }

    public static /* synthetic */ void getAppBody$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getGzipApi$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getResponseInterceptor$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getRetryAfterDataMap$vungle_ads_release$annotations() {
    }

    /* compiled from: VungleApiClient.kt */
    /* loaded from: classes5.dex */
    public static final class h implements com.vungle.ads.internal.network.b<Void> {
        h() {
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(com.vungle.ads.internal.network.a<Void> aVar, Throwable th2) {
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(com.vungle.ads.internal.network.a<Void> aVar, com.vungle.ads.internal.network.e<Void> eVar) {
        }
    }
}
