package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import com.inmobi.media.AbstractC1043q4;
import com.inmobi.media.C0848d4;
import com.inmobi.media.C0877f3;
import com.inmobi.media.C1003n9;
import com.inmobi.media.C1018o9;
import com.inmobi.media.H4;
import com.inmobi.media.U5;
import com.ironsource.x8;
import kotlin.jvm.internal.r;
import org.json.JSONObject;
@Keep
/* loaded from: classes2.dex */
public final class CrashConfig extends Config {
    public static final C0877f3 Companion = new C0877f3();
    public static final long DEFAULT_ANR_WATCHDOG_INTERVAL = 4500;
    public static final long DEFAULT_APP_EXIT_REASON_WAIT_INTERVAL = 1000;
    public static final double DEFAULT_APP_EXIT_SAMPLING_PERCENT = 0.0d;
    public static final boolean DEFAULT_CATCH_ENABLED = false;
    public static final double DEFAULT_CATCH_SAMPLING_PERCENT = 0.0d;
    public static final boolean DEFAULT_CRASH_ENABLED = true;
    public static final double DEFAULT_CRASH_SAMPLING_PERCENT = 1.0d;
    public static final long DEFAULT_EVENT_TTL_SEC = 259200;
    public static final long DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL = 30000;
    public static final long DEFAULT_INGESTION_LATENCY_SEC = 86400;
    public static final int DEFAULT_MAX_BATCH_SIZE = 2;
    public static final int DEFAULT_MAX_EVENTS_TO_PERSIST = 50;
    public static final int DEFAULT_MAX_NO_OF_LINES = 200;
    public static final int DEFAULT_MAX_RETRIES = 3;
    public static final int DEFAULT_MIN_BATCH_SIZE = 1;
    public static final long DEFAULT_PROCESSING_INTERVAL_SEC = 60;
    public static final long DEFAULT_RETRY_INTERVAL_SEC = 10;
    public static final String DEFAULT_URL = "https://crash-metrics.sdk.inmobi.com/trace";
    public static final double DEFAULT_WATCHDOG_SAMPLING_PERCENT = 0.0d;
    @H4
    private final String TAG;
    private ANRConfig anr;
    private CatchConfig catchConfig;
    private boolean catchEnabled;
    private CrashIncidentConfig crashConfig;
    private boolean crashEnabled;
    private long eventTTL;
    private int maxEventsToPersist;
    private int maxRetryCount;
    private C1018o9 networkType;
    private long processingInterval;
    private long txLatency;
    private String url;

    @Keep
    /* loaded from: classes2.dex */
    public static final class ANRConfig {
        private AppExitReasonConfig appExitReason = new AppExitReasonConfig();
        private WatchDogConfig watchdog = new WatchDogConfig();

        public final AppExitReasonConfig getAppExitReason() {
            return this.appExitReason;
        }

        public final WatchDogConfig getWatchdog() {
            return this.watchdog;
        }
    }

    @Keep
    /* loaded from: classes2.dex */
    public static final class AppExitReasonConfig {
        private boolean enabled;
        private long incidentWaitInterval = 1000;
        private long incompleteLogThresholdTime = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        private int maxNumberOfLines = 200;
        private boolean reportToLogs;
        private double samplingPercent;
        private boolean useForReporting;

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getIncidentWaitInterval() {
            return this.incidentWaitInterval;
        }

        public final long getIncompleteLogThresholdTime() {
            return this.incompleteLogThresholdTime;
        }

        public final int getMaxNumberOfLines() {
            return this.maxNumberOfLines;
        }

        public final boolean getReportToLogs() {
            return this.reportToLogs;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }

        public final boolean getUseForReporting() {
            return this.useForReporting;
        }
    }

    @Keep
    /* loaded from: classes2.dex */
    public static final class CatchConfig {
        private boolean enabled;
        private double samplingPercent;

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }
    }

    @Keep
    /* loaded from: classes2.dex */
    public static final class CrashIncidentConfig {
        private boolean reportOOMInfo;
        private boolean reportSessionInfo;
        private boolean enabled = true;
        private double samplingPercent = 1.0d;

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final boolean getReportOOMInfo() {
            return this.reportOOMInfo;
        }

        public final boolean getReportSessionInfo() {
            return this.reportSessionInfo;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }
    }

    @Keep
    /* loaded from: classes2.dex */
    public static final class WatchDogConfig {
        private boolean enabled;
        private long interval = CrashConfig.DEFAULT_ANR_WATCHDOG_INTERVAL;
        private double samplingPercent;
        private boolean useForReporting;

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getInterval() {
            return this.interval;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }

        public final boolean getUseForReporting() {
            return this.useForReporting;
        }
    }

    public CrashConfig(String str) {
        super(str);
        this.TAG = "CrashConfig";
        this.url = DEFAULT_URL;
        this.processingInterval = 60L;
        this.maxRetryCount = 3;
        this.maxEventsToPersist = 50;
        this.eventTTL = DEFAULT_EVENT_TTL_SEC;
        this.txLatency = 86400L;
        this.crashEnabled = true;
        this.networkType = new C1018o9();
        this.anr = new ANRConfig();
        this.crashConfig = new CrashIncidentConfig();
        this.catchConfig = new CatchConfig();
        setDefaultNetworkConfig();
    }

    private final void setDefaultNetworkConfig() {
        C1018o9 c1018o9 = this.networkType;
        C1003n9 c1003n9 = new C1003n9();
        c1003n9.a(10L);
        c1003n9.c(1);
        c1003n9.b(2);
        c1018o9.getClass();
        r.g(c1003n9, "<set-?>");
        c1018o9.wifi = c1003n9;
        C1018o9 c1018o92 = this.networkType;
        C1003n9 c1003n92 = new C1003n9();
        c1003n92.a(10L);
        c1003n92.c(1);
        c1003n92.b(2);
        c1018o92.getClass();
        r.g(c1003n92, "<set-?>");
        c1018o92.others = c1003n92;
    }

    public final ANRConfig getANRConfig() {
        return this.anr;
    }

    public final CatchConfig getCatchConfig() {
        return this.catchConfig;
    }

    public final CrashIncidentConfig getCrashConfig() {
        return this.crashConfig;
    }

    public final C0848d4 getEventConfig() {
        return new C0848d4(this.maxRetryCount, this.eventTTL, this.processingInterval, this.txLatency, getWifiConfig().b(), getWifiConfig().a(), getMobileConfig().b(), getMobileConfig().a(), getWifiConfig().c(), getMobileConfig().c());
    }

    public final long getEventTTL() {
        return this.eventTTL;
    }

    public final int getMaxEventsToPersist() {
        return this.maxEventsToPersist;
    }

    public final C1003n9 getMobileConfig() {
        C1003n9 c1003n9 = this.networkType.others;
        if (c1003n9 == null) {
            r.x("others");
            return null;
        }
        return c1003n9;
    }

    @Override // com.inmobi.commons.core.configs.Config
    public String getType() {
        return "crashReporting";
    }

    public final String getUrl() {
        return this.url;
    }

    public final C1003n9 getWifiConfig() {
        C1003n9 c1003n9 = this.networkType.wifi;
        if (c1003n9 == null) {
            r.x(x8.f28357b);
            return null;
        }
        return c1003n9;
    }

    @Override // com.inmobi.commons.core.configs.Config
    public boolean isValid() {
        if (AbstractC1043q4.a(this.url)) {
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
            r.x(x8.f28357b);
            c1003n9 = null;
        }
        if (!c1003n9.a(i10)) {
            return false;
        }
        C1003n9 c1003n93 = c1018o9.others;
        if (c1003n93 != null) {
            c1003n92 = c1003n93;
        } else {
            r.x("others");
        }
        if (!c1003n92.a(i10) || this.processingInterval <= 0 || this.maxRetryCount < 0 || this.txLatency <= 0 || this.eventTTL <= 0 || this.maxEventsToPersist <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.inmobi.commons.core.configs.Config
    public JSONObject toJson() {
        Companion.getClass();
        JSONObject a10 = new U5().a(this);
        if (a10 == null) {
            String TAG = this.TAG;
            r.f(TAG, "TAG");
            return new JSONObject();
        }
        return a10;
    }
}
