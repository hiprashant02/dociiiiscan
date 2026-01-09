package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import com.inmobi.media.AbstractC1043q4;
import com.inmobi.media.AbstractC1091tb;
import com.inmobi.media.C0848d4;
import com.inmobi.media.C0946jc;
import com.inmobi.media.C0961kc;
import com.inmobi.media.C1003n9;
import com.inmobi.media.C1018o9;
import com.inmobi.media.C1105ub;
import com.inmobi.media.C1114v6;
import com.inmobi.media.H4;
import com.inmobi.media.U5;
import com.ironsource.x8;
import java.util.List;
import org.json.JSONObject;
import yj.r;
@Keep
/* loaded from: classes2.dex */
public final class TelemetryConfig extends Config {
    public static final C0961kc Companion = new C0961kc();
    public static final long DEFAULT_DEEPLINK_FALLBACK_INTERVAL = 1000;
    public static final boolean DEFAULT_DISABLE_GENERAL_EVENTS = false;
    public static final long DEFAULT_EVENT_TTL_SEC = 604800;
    public static final long DEFAULT_INGESTION_LATENCY_SEC = 86400;
    public static final boolean DEFAULT_IS_ENABLED = true;
    public static final boolean DEFAULT_LOG_ENABLED = false;
    public static final long DEFAULT_LOG_EXPIRY = 86400;
    private static final String DEFAULT_LOG_LEVEL = "ERROR";
    public static final int DEFAULT_LOG_MAX_RETRIES = 3;
    public static final long DEFAULT_LOG_RETRY_INTERVAL = 5000;
    public static final double DEFAULT_LOG_SAMPLING_FACTOR = 0.0d;
    public static final String DEFAULT_LOG_URL = "https://log-activity.templates.inmobi.com/api/v1/ingest";
    public static final int DEFAULT_MAX_BATCH_SIZE = 20;
    public static final int DEFAULT_MAX_ENTRIES = 20;
    public static final int DEFAULT_MAX_EVENTS_TO_PERSIST = 1000;
    public static final int DEFAULT_MAX_RETRIES = 1;
    public static final int DEFAULT_MAX_TEMPLATE_EVENTS = 50;
    public static final int DEFAULT_MIN_BATCH_SIZE = 5;
    public static final long DEFAULT_PROCESSING_INTERVAL_SEC = 30;
    public static final long DEFAULT_REDIRECTION_INTERVAL = 1000;
    public static final long DEFAULT_RETRY_INTERVAL_SEC = 60;
    public static final double DEFAULT_SAMPLING_FACTOR = 0.0d;
    public static final String DEFAULT_URL = "https://telemetry.sdk.inmobi.com/metrics";
    @H4
    private final String TAG;
    private AssetReportingConfig assetReporting;
    private Base base;
    private boolean disableAllGeneralEvents;
    private long eventTTL;
    private LoggingConfig loggingConfig;
    private LandingPageConfig lpConfig;
    private int maxEventsToPersist;
    private int maxRetryCount;
    private int maxTemplateEvents;
    private C1018o9 networkType;
    private List<String> priorityEvents;
    private long processingInterval;
    private double samplingFactor;
    private boolean sendCrashEvents;
    private String telemetryUrl;
    private long txLatency;

    @Keep
    /* loaded from: classes2.dex */
    public static final class AdTypeLoggingConfig {

        /* renamed from: ab  reason: collision with root package name */
        private PlacementTypeLoggingConfig f21287ab = new PlacementTypeLoggingConfig();
        private PlacementTypeLoggingConfig nonAb = new PlacementTypeLoggingConfig();

        public final PlacementTypeLoggingConfig getAb() {
            return this.f21287ab;
        }

        public final PlacementTypeLoggingConfig getNonAb() {
            return this.nonAb;
        }
    }

    @Keep
    /* loaded from: classes2.dex */
    public static final class AssetReportingConfig {
        private boolean gif;
        private boolean image;
        private boolean video;

        public final boolean getGif() {
            return this.gif;
        }

        public final boolean getImage() {
            return this.image;
        }

        public final boolean getVideo() {
            return this.video;
        }

        public final boolean isGifEnabled() {
            return this.gif;
        }

        public final boolean isImageEnabled() {
            return this.image;
        }

        public final boolean isVideoEnabled() {
            return this.video;
        }

        public final void setGif(boolean z10) {
            this.gif = z10;
        }

        public final void setImage(boolean z10) {
            this.image = z10;
        }

        public final void setVideo(boolean z10) {
            this.video = z10;
        }
    }

    @Keep
    /* loaded from: classes2.dex */
    public static final class Base {
        private boolean enabled = true;

        public final boolean getEnabled() {
            return this.enabled;
        }
    }

    @Keep
    /* loaded from: classes2.dex */
    public static final class LandingPageConfig {
        private int maxFunnelsToTrackPerAd = 10;
        private boolean nativeEnabled;

        public final int getMaxFunnelsToTrackPerAd() {
            return this.maxFunnelsToTrackPerAd;
        }

        public final boolean getNativeEnabled() {
            return this.nativeEnabled;
        }

        public final void setMaxFunnelsToTrackPerAd(int i10) {
            this.maxFunnelsToTrackPerAd = i10;
        }

        public final void setNativeEnabled(boolean z10) {
            this.nativeEnabled = z10;
        }
    }

    @Keep
    /* loaded from: classes2.dex */
    public static final class LoggingConfig {
        private boolean enabled;
        private String loggingUrl = TelemetryConfig.DEFAULT_LOG_URL;
        private int maxNoOfEntries = 20;
        private long expiry = 86400;
        private int maxRetries = 3;
        private long retryInterval = TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL;
        private AdTypeLoggingConfig banner = new AdTypeLoggingConfig();
        private AdTypeLoggingConfig audio = new AdTypeLoggingConfig();
        private AdTypeLoggingConfig int_html = new AdTypeLoggingConfig();
        private AdTypeLoggingConfig int_native = new AdTypeLoggingConfig();

        /* renamed from: native  reason: not valid java name */
        private AdTypeLoggingConfig f1native = new AdTypeLoggingConfig();
        private PlacementTypeLoggingConfig getToken = new PlacementTypeLoggingConfig();

        public final AdTypeLoggingConfig getAudio() {
            return this.audio;
        }

        public final AdTypeLoggingConfig getBanner() {
            return this.banner;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getExpiry() {
            return this.expiry;
        }

        public final PlacementTypeLoggingConfig getGetToken() {
            return this.getToken;
        }

        public final AdTypeLoggingConfig getInt_html() {
            return this.int_html;
        }

        public final AdTypeLoggingConfig getInt_native() {
            return this.int_native;
        }

        public final String getLoggingUrl() {
            return this.loggingUrl;
        }

        public final int getMaxNoOfEntries() {
            return this.maxNoOfEntries;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final AdTypeLoggingConfig getNative() {
            return this.f1native;
        }

        public final long getRetryInterval() {
            return this.retryInterval;
        }
    }

    @Keep
    /* loaded from: classes2.dex */
    public static final class PlacementTypeLoggingConfig {
        private String logLevel;
        private double samplePercent;

        public PlacementTypeLoggingConfig() {
            TelemetryConfig.Companion.getClass();
            this.logLevel = TelemetryConfig.DEFAULT_LOG_LEVEL;
        }

        public final String getLogLevel() {
            return this.logLevel;
        }

        public final double getSamplePercent() {
            return this.samplePercent;
        }
    }

    public TelemetryConfig(String str) {
        super(str);
        List<String> o10;
        this.telemetryUrl = DEFAULT_URL;
        this.TAG = "TelemetryConfig";
        this.processingInterval = 30L;
        this.maxRetryCount = 1;
        this.maxEventsToPersist = 1000;
        this.eventTTL = DEFAULT_EVENT_TTL_SEC;
        this.maxTemplateEvents = 50;
        this.txLatency = 86400L;
        Companion.getClass();
        o10 = r.o("ServerFill", "ServerNoFill", "ServerError", "AdLoadFailed", "AdLoadSuccessful", "BlockAutoRedirection", "AssetDownloaded", "CrashEventOccurred", "InvalidConfig", "ConfigFetched", "SdkInitialized", "AdGetSignalsFailed", "AdGetSignalsSucceeded", "AdShowFailed", "AdLoadCalled", "AdLoadDroppedAtSDK", "AdShowCalled", "AdShowSuccessful", "AdGetSignalsCalled", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "MUTTSuccess", "ParseSuccess", "WebViewLoadCalled", "PageStarted", "WebViewLoadFinished", "FireAdReady", "FireAdFailed", "TemplateEventDropped", "NetworkLoadLimitExceeded", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "browserOpenFailed", "landingsPageStarted", "landingsCompleteSuccess", "landingsCompleteFailed");
        this.priorityEvents = o10;
        this.base = new Base();
        this.networkType = new C1018o9();
        this.loggingConfig = new LoggingConfig();
        this.lpConfig = new LandingPageConfig();
        setDefaultNetworkConfig();
        this.assetReporting = getDefaultAssetReportingConfig();
    }

    private final AssetReportingConfig getDefaultAssetReportingConfig() {
        AssetReportingConfig assetReportingConfig = new AssetReportingConfig();
        assetReportingConfig.setVideo(true);
        assetReportingConfig.setImage(false);
        assetReportingConfig.setGif(false);
        return assetReportingConfig;
    }

    private final void setDefaultNetworkConfig() {
        C1018o9 c1018o9 = this.networkType;
        C1003n9 c1003n9 = new C1003n9();
        c1003n9.a(60L);
        c1003n9.c(5);
        c1003n9.b(20);
        c1018o9.getClass();
        kotlin.jvm.internal.r.g(c1003n9, "<set-?>");
        c1018o9.wifi = c1003n9;
        C1018o9 c1018o92 = this.networkType;
        C1003n9 c1003n92 = new C1003n9();
        c1003n92.a(60L);
        c1003n92.c(5);
        c1003n92.b(20);
        c1018o92.getClass();
        kotlin.jvm.internal.r.g(c1003n92, "<set-?>");
        c1018o92.others = c1003n92;
    }

    public final AssetReportingConfig getAssetConfig() {
        return this.assetReporting;
    }

    public final boolean getEnabled() {
        return this.base.getEnabled();
    }

    public final C0848d4 getEventConfig() {
        return new C0848d4(this.maxRetryCount, this.eventTTL, this.processingInterval, this.txLatency, getWifiConfig().b(), getWifiConfig().a(), getMobileConfig().b(), getMobileConfig().a(), getWifiConfig().c(), getMobileConfig().c());
    }

    public final LoggingConfig getLoggingConfig() {
        return this.loggingConfig;
    }

    public final LandingPageConfig getLpConfig() {
        return this.lpConfig;
    }

    public final int getMaxEventsToPersist() {
        return this.maxEventsToPersist;
    }

    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public final int getMaxTemplateEvents() {
        return this.maxTemplateEvents;
    }

    public final C1003n9 getMobileConfig() {
        C1003n9 c1003n9 = this.networkType.others;
        if (c1003n9 == null) {
            kotlin.jvm.internal.r.x("others");
            return null;
        }
        return c1003n9;
    }

    public final List<String> getPriorityEventsList() {
        return this.priorityEvents;
    }

    public final double getSamplingFactor() {
        return this.samplingFactor;
    }

    public final String getTelemetryUrl() {
        return this.telemetryUrl;
    }

    @Override // com.inmobi.commons.core.configs.Config
    public String getType() {
        return "telemetry";
    }

    public final String getUrl() {
        return this.telemetryUrl;
    }

    public final C1003n9 getWifiConfig() {
        C1003n9 c1003n9 = this.networkType.wifi;
        if (c1003n9 == null) {
            kotlin.jvm.internal.r.x(x8.f28357b);
            return null;
        }
        return c1003n9;
    }

    public final boolean isGeneralEventsDisabled() {
        return this.disableAllGeneralEvents;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r0 != false) goto L5;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isSameAs(com.inmobi.commons.core.configs.TelemetryConfig r8) {
        /*
            r7 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.r.g(r8, r0)
            java.lang.String r0 = r7.getAccountId$media_release()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L13
            java.lang.String r0 = r8.getAccountId$media_release()
            if (r0 == 0) goto L29
        L13:
            java.lang.String r0 = r7.getAccountId$media_release()
            if (r0 == 0) goto L2b
            java.lang.String r0 = r7.getAccountId$media_release()
            java.lang.String r3 = r8.getAccountId$media_release()
            r4 = 2
            r5 = 0
            boolean r0 = kotlin.text.j.y(r0, r3, r2, r4, r5)
            if (r0 == 0) goto L2b
        L29:
            r0 = r1
            goto L2c
        L2b:
            r0 = r2
        L2c:
            java.util.List r3 = r7.getPriorityEventsList()
            java.util.List r4 = r8.getPriorityEventsList()
            java.util.Iterator r4 = r4.iterator()
        L38:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L4b
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = r3.contains(r5)
            if (r5 != 0) goto L38
            return r2
        L4b:
            if (r0 == 0) goto Laa
            java.lang.String r0 = r8.telemetryUrl
            java.lang.String r3 = r7.telemetryUrl
            boolean r0 = kotlin.jvm.internal.r.b(r0, r3)
            if (r0 == 0) goto Laa
            double r3 = r8.samplingFactor
            double r5 = r7.samplingFactor
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto Laa
            long r3 = r8.eventTTL
            long r5 = r7.eventTTL
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto Laa
            int r0 = r8.maxEventsToPersist
            int r3 = r7.maxEventsToPersist
            if (r0 != r3) goto Laa
            int r0 = r8.maxRetryCount
            int r3 = r7.maxRetryCount
            if (r0 != r3) goto Laa
            com.inmobi.commons.core.configs.TelemetryConfig$AssetReportingConfig r0 = r8.getAssetConfig()
            boolean r0 = r0.isImageEnabled()
            com.inmobi.commons.core.configs.TelemetryConfig$AssetReportingConfig r3 = r7.getAssetConfig()
            boolean r3 = r3.isImageEnabled()
            if (r0 != r3) goto Laa
            com.inmobi.commons.core.configs.TelemetryConfig$AssetReportingConfig r0 = r8.getAssetConfig()
            boolean r0 = r0.isGifEnabled()
            com.inmobi.commons.core.configs.TelemetryConfig$AssetReportingConfig r3 = r7.getAssetConfig()
            boolean r3 = r3.isGifEnabled()
            if (r0 != r3) goto Laa
            com.inmobi.commons.core.configs.TelemetryConfig$AssetReportingConfig r8 = r8.getAssetConfig()
            boolean r8 = r8.isVideoEnabled()
            com.inmobi.commons.core.configs.TelemetryConfig$AssetReportingConfig r0 = r7.getAssetConfig()
            boolean r0 = r0.isVideoEnabled()
            if (r8 != r0) goto Laa
            goto Lab
        Laa:
            r1 = r2
        Lab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.commons.core.configs.TelemetryConfig.isSameAs(com.inmobi.commons.core.configs.TelemetryConfig):boolean");
    }

    @Override // com.inmobi.commons.core.configs.Config
    public boolean isValid() {
        if (AbstractC1043q4.a(this.telemetryUrl)) {
            return false;
        }
        long j10 = this.txLatency;
        if (j10 < this.processingInterval || j10 > this.eventTTL) {
            return false;
        }
        C1018o9 c1018o9 = this.networkType;
        int i10 = this.maxEventsToPersist;
        C1003n9 c1003n9 = c1018o9.wifi;
        C1003n9 c1003n92 = null;
        if (c1003n9 == null) {
            kotlin.jvm.internal.r.x(x8.f28357b);
            c1003n9 = null;
        }
        if (!c1003n9.a(i10)) {
            return false;
        }
        C1003n9 c1003n93 = c1018o9.others;
        if (c1003n93 != null) {
            c1003n92 = c1003n93;
        } else {
            kotlin.jvm.internal.r.x("others");
        }
        if (!c1003n92.a(i10) || this.processingInterval <= 0 || this.maxRetryCount < 0 || this.txLatency <= 0 || this.eventTTL <= 0 || this.maxEventsToPersist <= 0 || this.samplingFactor < 0.0d) {
            return false;
        }
        return true;
    }

    public final void setTelemetryUrl(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.telemetryUrl = str;
    }

    public final boolean shouldSendCrashEvents() {
        return this.sendCrashEvents;
    }

    @Override // com.inmobi.commons.core.configs.Config
    public JSONObject toJson() {
        Companion.getClass();
        JSONObject a10 = new U5().a(new C1105ub("priorityEvents", TelemetryConfig.class), (AbstractC1091tb) new C1114v6(new C0946jc(), String.class)).a(this);
        if (a10 == null) {
            String TAG = this.TAG;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            return new JSONObject();
        }
        return a10;
    }
}
