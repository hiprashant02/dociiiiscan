package com.vungle.ads;

import android.os.Build;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.util.o;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: AnalyticsClient.kt */
/* loaded from: classes2.dex */
public final class AnalyticsClient {
    private static final int MAX_BATCH_SIZE = 20;
    private static final long REFRESH_TIME_MILLIS = 5000;
    private static final String TAG = "AnalyticsClient";
    private static com.vungle.ads.internal.executor.i executor;
    private static boolean metricsEnabled;
    private static com.vungle.ads.internal.network.j vungleApiClient;
    public static final AnalyticsClient INSTANCE = new AnalyticsClient();
    private static final BlockingQueue<Sdk$SDKError.a> errors = new LinkedBlockingQueue();
    private static final BlockingQueue<Sdk$SDKMetric.a> metrics = new LinkedBlockingQueue();
    private static final BlockingQueue<Sdk$SDKError.a> pendingErrors = new LinkedBlockingQueue();
    private static final BlockingQueue<Sdk$SDKMetric.a> pendingMetrics = new LinkedBlockingQueue();
    private static LogLevel logLevel = LogLevel.ERROR_LOG_LEVEL_ERROR;
    private static boolean refreshEnabled = true;
    private static final AtomicBoolean isInitialized = new AtomicBoolean(false);

    /* compiled from: AnalyticsClient.kt */
    /* loaded from: classes2.dex */
    public enum LogLevel {
        ERROR_LOG_LEVEL_OFF(0),
        ERROR_LOG_LEVEL_ERROR(1),
        ERROR_LOG_LEVEL_DEBUG(2);
        
        public static final a Companion = new a(null);
        private final int level;

        /* compiled from: AnalyticsClient.kt */
        /* loaded from: classes2.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final LogLevel fromValue(int i10) {
                LogLevel logLevel = LogLevel.ERROR_LOG_LEVEL_DEBUG;
                if (i10 == logLevel.getLevel()) {
                    return logLevel;
                }
                LogLevel logLevel2 = LogLevel.ERROR_LOG_LEVEL_ERROR;
                if (i10 == logLevel2.getLevel()) {
                    return logLevel2;
                }
                LogLevel logLevel3 = LogLevel.ERROR_LOG_LEVEL_OFF;
                if (i10 == logLevel3.getLevel()) {
                    return logLevel3;
                }
                return logLevel2;
            }
        }

        LogLevel(int i10) {
            this.level = i10;
        }

        public final int getLevel() {
            return this.level;
        }
    }

    /* compiled from: AnalyticsClient.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void onFailure();

        void onSuccess();
    }

    /* compiled from: AnalyticsClient.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a {
        final /* synthetic */ BlockingQueue<Sdk$SDKError.a> $currentSendingErrors;

        b(BlockingQueue<Sdk$SDKError.a> blockingQueue) {
            this.$currentSendingErrors = blockingQueue;
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onFailure() {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.d(AnalyticsClient.TAG, "Failed to send " + this.$currentSendingErrors.size() + " errors");
            AnalyticsClient.INSTANCE.getErrors$vungle_ads_release().addAll(this.$currentSendingErrors);
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onSuccess() {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.d(AnalyticsClient.TAG, "Sent " + this.$currentSendingErrors.size() + " errors");
        }
    }

    /* compiled from: AnalyticsClient.kt */
    /* loaded from: classes2.dex */
    public static final class c implements a {
        final /* synthetic */ BlockingQueue<Sdk$SDKMetric.a> $currentSendingMetrics;

        c(BlockingQueue<Sdk$SDKMetric.a> blockingQueue) {
            this.$currentSendingMetrics = blockingQueue;
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onFailure() {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.d(AnalyticsClient.TAG, "Failed to send " + this.$currentSendingMetrics.size() + " metrics");
            AnalyticsClient.INSTANCE.getMetrics$vungle_ads_release().addAll(this.$currentSendingMetrics);
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onSuccess() {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.d(AnalyticsClient.TAG, "Sent " + this.$currentSendingMetrics.size() + " metrics");
        }
    }

    private AnalyticsClient() {
    }

    private final void flushErrors() {
        com.vungle.ads.internal.network.j jVar;
        o.a aVar = com.vungle.ads.internal.util.o.Companion;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Sending ");
        BlockingQueue<Sdk$SDKError.a> blockingQueue = errors;
        sb2.append(blockingQueue.size());
        sb2.append(" errors");
        aVar.d(TAG, sb2.toString());
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        blockingQueue.drainTo(linkedBlockingQueue);
        if (!linkedBlockingQueue.isEmpty() && (jVar = vungleApiClient) != null) {
            jVar.reportErrors(linkedBlockingQueue, new b(linkedBlockingQueue));
        }
    }

    private final void flushMetrics() {
        com.vungle.ads.internal.network.j jVar;
        o.a aVar = com.vungle.ads.internal.util.o.Companion;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Sending ");
        BlockingQueue<Sdk$SDKMetric.a> blockingQueue = metrics;
        sb2.append(blockingQueue.size());
        sb2.append(" metrics");
        aVar.d(TAG, sb2.toString());
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        blockingQueue.drainTo(linkedBlockingQueue);
        if (!linkedBlockingQueue.isEmpty() && (jVar = vungleApiClient) != null) {
            jVar.reportMetrics(linkedBlockingQueue, new c(linkedBlockingQueue));
        }
    }

    private final Sdk$SDKMetric.a genMetric(Sdk$SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.n nVar, String str) {
        String str2;
        String headerUa;
        long j11;
        String vmVersion$vungle_ads_release;
        Sdk$SDKMetric.a value = Sdk$SDKMetric.newBuilder().setType(sDKMetricType).setValue(j10);
        String str3 = Build.MANUFACTURER;
        Sdk$SDKMetric.a model = value.setMake(str3).setModel(Build.MODEL);
        if (kotlin.jvm.internal.r.b("Amazon", str3)) {
            str2 = "amazon";
        } else {
            str2 = "android";
        }
        Sdk$SDKMetric.a osVersion = model.setOs(str2).setOsVersion(String.valueOf(Build.VERSION.SDK_INT));
        String str4 = "";
        Sdk$SDKMetric.a eventId = osVersion.setPlacementReferenceId((nVar == null || (r4 = nVar.getPlacementRefId$vungle_ads_release()) == null) ? "" : "").setCreativeId((nVar == null || (r4 = nVar.getCreativeId$vungle_ads_release()) == null) ? "" : "").setEventId((nVar == null || (r4 = nVar.getEventId$vungle_ads_release()) == null) ? "" : "");
        if (str == null) {
            str = "";
        }
        Sdk$SDKMetric.a meta = eventId.setMeta(str);
        if (nVar == null || (headerUa = nVar.getMediationName$vungle_ads_release()) == null) {
            headerUa = com.vungle.ads.internal.network.l.INSTANCE.getHeaderUa();
        }
        Sdk$SDKMetric.a adSource = meta.setMediationName(headerUa).setAdSource((nVar == null || (r4 = nVar.getAdSource$vungle_ads_release()) == null) ? "" : "");
        if (nVar != null && (vmVersion$vungle_ads_release = nVar.getVmVersion$vungle_ads_release()) != null) {
            str4 = vmVersion$vungle_ads_release;
        }
        Sdk$SDKMetric.a vmVersion = adSource.setVmVersion(str4);
        if (com.vungle.ads.internal.util.a.Companion.isForeground()) {
            j11 = 0;
        } else {
            j11 = 2;
        }
        Sdk$SDKMetric.a appState = vmVersion.setAppState(j11);
        kotlin.jvm.internal.r.f(appState, "newBuilder()\n           …isForeground()) 0 else 2)");
        return appState;
    }

    static /* synthetic */ Sdk$SDKMetric.a genMetric$default(AnalyticsClient analyticsClient, Sdk$SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.n nVar, String str, int i10, Object obj) {
        com.vungle.ads.internal.util.n nVar2;
        String str2;
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        long j11 = j10;
        if ((i10 & 4) != 0) {
            nVar2 = null;
        } else {
            nVar2 = nVar;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        } else {
            str2 = str;
        }
        return analyticsClient.genMetric(sDKMetricType, j11, nVar2, str2);
    }

    private final Sdk$SDKError.a genSDKError(Sdk$SDKError.Reason reason, String str, com.vungle.ads.internal.util.n nVar) {
        String str2;
        String headerUa;
        long j10;
        String vmVersion$vungle_ads_release;
        Sdk$SDKError.a newBuilder = Sdk$SDKError.newBuilder();
        String str3 = Build.MANUFACTURER;
        if (kotlin.jvm.internal.r.b("Amazon", str3)) {
            str2 = "amazon";
        } else {
            str2 = "android";
        }
        Sdk$SDKError.a at2 = newBuilder.setOs(str2).setOsVersion(String.valueOf(Build.VERSION.SDK_INT)).setMake(str3).setModel(Build.MODEL).setReason(reason).setMessage(str).setAt(System.currentTimeMillis());
        String str4 = "";
        Sdk$SDKError.a adSource = at2.setPlacementReferenceId((nVar == null || (r0 = nVar.getPlacementRefId$vungle_ads_release()) == null) ? "" : "").setCreativeId((nVar == null || (r0 = nVar.getCreativeId$vungle_ads_release()) == null) ? "" : "").setEventId((nVar == null || (r0 = nVar.getEventId$vungle_ads_release()) == null) ? "" : "").setAdSource((nVar == null || (r0 = nVar.getAdSource$vungle_ads_release()) == null) ? "" : "");
        if (nVar != null && (vmVersion$vungle_ads_release = nVar.getVmVersion$vungle_ads_release()) != null) {
            str4 = vmVersion$vungle_ads_release;
        }
        Sdk$SDKError.a vmVersion = adSource.setVmVersion(str4);
        if (nVar == null || (headerUa = nVar.getMediationName$vungle_ads_release()) == null) {
            headerUa = com.vungle.ads.internal.network.l.INSTANCE.getHeaderUa();
        }
        Sdk$SDKError.a mediationName = vmVersion.setMediationName(headerUa);
        if (com.vungle.ads.internal.util.a.Companion.isForeground()) {
            j10 = 0;
        } else {
            j10 = 2;
        }
        Sdk$SDKError.a appState = mediationName.setAppState(j10);
        kotlin.jvm.internal.r.f(appState, "newBuilder()\n           …isForeground()) 0 else 2)");
        return appState;
    }

    static /* synthetic */ Sdk$SDKError.a genSDKError$default(AnalyticsClient analyticsClient, Sdk$SDKError.Reason reason, String str, com.vungle.ads.internal.util.n nVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        return analyticsClient.genSDKError(reason, str, nVar);
    }

    /* renamed from: initOrUpdate$lambda-1 */
    public static final void m11initOrUpdate$lambda1(com.vungle.ads.internal.executor.i executor2) {
        kotlin.jvm.internal.r.g(executor2, "$executor");
        executor2.execute(new e());
    }

    /* renamed from: initOrUpdate$lambda-1$lambda-0 */
    public static final void m12initOrUpdate$lambda1$lambda0() {
        INSTANCE.report();
    }

    /* renamed from: logError$lambda-2 */
    public static final void m13logError$lambda2(Sdk$SDKError.Reason reason, String message, com.vungle.ads.internal.util.n nVar) {
        kotlin.jvm.internal.r.g(reason, "$reason");
        kotlin.jvm.internal.r.g(message, "$message");
        INSTANCE.logErrorInSameThread(reason, message, nVar);
    }

    public static /* synthetic */ void logError$vungle_ads_release$default(AnalyticsClient analyticsClient, Sdk$SDKError.Reason reason, String str, com.vungle.ads.internal.util.n nVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        analyticsClient.logError$vungle_ads_release(reason, str, nVar);
    }

    private final synchronized void logErrorInSameThread(Sdk$SDKError.Reason reason, String str, com.vungle.ads.internal.util.n nVar) {
        if (logLevel == LogLevel.ERROR_LOG_LEVEL_OFF) {
            return;
        }
        try {
            Sdk$SDKError.a genSDKError = genSDKError(reason, str, nVar);
            BlockingQueue<Sdk$SDKError.a> blockingQueue = errors;
            blockingQueue.put(genSDKError);
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.w(TAG, "Logging error: " + reason + " with message: " + str + ", mediation: " + genSDKError.getMediationName());
            if (blockingQueue.size() >= 20) {
                report();
            }
        } catch (Exception e10) {
            com.vungle.ads.internal.util.o.Companion.e(TAG, "Cannot logError", e10);
        }
    }

    static /* synthetic */ void logErrorInSameThread$default(AnalyticsClient analyticsClient, Sdk$SDKError.Reason reason, String str, com.vungle.ads.internal.util.n nVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        analyticsClient.logErrorInSameThread(reason, str, nVar);
    }

    /* renamed from: logMetric$lambda-3 */
    public static final void m14logMetric$lambda3(Sdk$SDKMetric.SDKMetricType metricType, long j10, com.vungle.ads.internal.util.n nVar, String str) {
        kotlin.jvm.internal.r.g(metricType, "$metricType");
        INSTANCE.logMetricInSameThread(metricType, j10, nVar, str);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient analyticsClient, Sdk$SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.n nVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        analyticsClient.logMetric$vungle_ads_release(sDKMetricType, j10, (i10 & 4) != 0 ? null : nVar, (i10 & 8) != 0 ? null : str);
    }

    private final synchronized void logMetricInSameThread(Sdk$SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.n nVar, String str) {
        String str2;
        if (!metricsEnabled) {
            return;
        }
        try {
            Sdk$SDKMetric.a genMetric = genMetric(sDKMetricType, j10, nVar, str);
            BlockingQueue<Sdk$SDKMetric.a> blockingQueue = metrics;
            blockingQueue.put(genMetric);
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Logging Metric ");
            sb2.append(sDKMetricType);
            sb2.append(" with value ");
            sb2.append(j10);
            sb2.append(" for placement ");
            if (nVar != null) {
                str2 = nVar.getPlacementRefId$vungle_ads_release();
            } else {
                str2 = null;
            }
            sb2.append(str2);
            sb2.append(" mediation:");
            sb2.append(genMetric.getMediationName());
            aVar.w(TAG, sb2.toString());
            if (blockingQueue.size() >= 20) {
                report();
            }
        } catch (Exception e10) {
            com.vungle.ads.internal.util.o.Companion.e(TAG, "Cannot logMetrics", e10);
        }
    }

    static /* synthetic */ void logMetricInSameThread$default(AnalyticsClient analyticsClient, Sdk$SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.n nVar, String str, int i10, Object obj) {
        com.vungle.ads.internal.util.n nVar2;
        String str2;
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        long j11 = j10;
        if ((i10 & 4) != 0) {
            nVar2 = null;
        } else {
            nVar2 = nVar;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        } else {
            str2 = str;
        }
        analyticsClient.logMetricInSameThread(sDKMetricType, j11, nVar2, str2);
    }

    private final synchronized void report() {
        if (logLevel != LogLevel.ERROR_LOG_LEVEL_OFF && errors.size() > 0) {
            flushErrors();
        }
        if (metricsEnabled && metrics.size() > 0) {
            flushMetrics();
        }
    }

    public final BlockingQueue<Sdk$SDKError.a> getErrors$vungle_ads_release() {
        return errors;
    }

    public final com.vungle.ads.internal.executor.i getExecutor$vungle_ads_release() {
        return executor;
    }

    public final BlockingQueue<Sdk$SDKMetric.a> getMetrics$vungle_ads_release() {
        return metrics;
    }

    public final boolean getMetricsEnabled$vungle_ads_release() {
        return metricsEnabled;
    }

    public final BlockingQueue<Sdk$SDKError.a> getPendingErrors$vungle_ads_release() {
        return pendingErrors;
    }

    public final BlockingQueue<Sdk$SDKMetric.a> getPendingMetrics$vungle_ads_release() {
        return pendingMetrics;
    }

    public final boolean getRefreshEnabled$vungle_ads_release() {
        return refreshEnabled;
    }

    public final com.vungle.ads.internal.network.j getVungleApiClient$vungle_ads_release() {
        return vungleApiClient;
    }

    public final synchronized void initOrUpdate$vungle_ads_release(com.vungle.ads.internal.network.j vungleApiClient2, com.vungle.ads.internal.executor.i executor2, int i10, boolean z10) {
        kotlin.jvm.internal.r.g(vungleApiClient2, "vungleApiClient");
        kotlin.jvm.internal.r.g(executor2, "executor");
        logLevel = LogLevel.Companion.fromValue(i10);
        metricsEnabled = z10;
        if (i10 == LogLevel.ERROR_LOG_LEVEL_DEBUG.getLevel()) {
            com.vungle.ads.internal.util.o.Companion.enable(true);
        } else if (i10 == LogLevel.ERROR_LOG_LEVEL_ERROR.getLevel()) {
            com.vungle.ads.internal.util.o.Companion.enable(false);
        } else if (i10 == LogLevel.ERROR_LOG_LEVEL_OFF.getLevel()) {
            com.vungle.ads.internal.util.o.Companion.enable(false);
        }
        if (isInitialized.getAndSet(true)) {
            com.vungle.ads.internal.util.o.Companion.d(TAG, "AnalyticsClient already initialized");
            return;
        }
        executor = executor2;
        vungleApiClient = vungleApiClient2;
        try {
            BlockingQueue<Sdk$SDKError.a> blockingQueue = pendingErrors;
            if (!blockingQueue.isEmpty()) {
                blockingQueue.drainTo(errors);
            }
        } catch (Exception e10) {
            com.vungle.ads.internal.util.o.Companion.e(TAG, "Failed to add pendingErrors to errors queue.", e10);
        }
        try {
            BlockingQueue<Sdk$SDKMetric.a> blockingQueue2 = pendingMetrics;
            if (!blockingQueue2.isEmpty()) {
                blockingQueue2.drainTo(metrics);
            }
        } catch (Exception e11) {
            com.vungle.ads.internal.util.o.Companion.e(TAG, "Failed to add pendingMetrics to metrics queue.", e11);
        }
        if (refreshEnabled) {
            Executors.newSingleThreadScheduledExecutor().scheduleWithFixedDelay(new f(executor2), 5000L, 5000L, TimeUnit.MILLISECONDS);
        }
    }

    public final AtomicBoolean isInitialized$vungle_ads_release() {
        return isInitialized;
    }

    public final synchronized void logError$vungle_ads_release(Sdk$SDKError.Reason reason, String message, com.vungle.ads.internal.util.n nVar) {
        com.vungle.ads.internal.executor.i iVar;
        kotlin.jvm.internal.r.g(reason, "reason");
        kotlin.jvm.internal.r.g(message, "message");
        try {
            iVar = executor;
        } catch (Exception e10) {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.e(TAG, "Cannot logError " + reason + ", " + message + ", " + nVar, e10);
        }
        if (iVar == null) {
            pendingErrors.put(genSDKError(reason, message, nVar));
            return;
        }
        if (iVar != null) {
            iVar.execute(new com.vungle.ads.c(reason, message, nVar));
        }
    }

    public final synchronized void logMetric$vungle_ads_release(Sdk$SDKMetric.SDKMetricType metricType, long j10, com.vungle.ads.internal.util.n nVar, String str) {
        com.vungle.ads.internal.executor.i iVar;
        kotlin.jvm.internal.r.g(metricType, "metricType");
        try {
            iVar = executor;
        } catch (Exception e10) {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.e(TAG, "Cannot logMetric " + metricType + ", " + j10 + ", " + nVar + ", " + str, e10);
        }
        if (iVar == null) {
            pendingMetrics.put(genMetric(metricType, j10, nVar, str));
            return;
        }
        if (iVar != null) {
            iVar.execute(new d(metricType, j10, nVar, str));
        }
    }

    public final void setExecutor$vungle_ads_release(com.vungle.ads.internal.executor.i iVar) {
        executor = iVar;
    }

    public final void setMetricsEnabled$vungle_ads_release(boolean z10) {
        metricsEnabled = z10;
    }

    public final void setRefreshEnabled$vungle_ads_release(boolean z10) {
        refreshEnabled = z10;
    }

    public final void setVungleApiClient$vungle_ads_release(com.vungle.ads.internal.network.j jVar) {
        vungleApiClient = jVar;
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient analyticsClient, a0 a0Var, com.vungle.ads.internal.util.n nVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = null;
        }
        if ((i10 & 4) != 0) {
            str = a0Var.getMeta();
        }
        analyticsClient.logMetric$vungle_ads_release(a0Var, nVar, str);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient analyticsClient, b0 b0Var, com.vungle.ads.internal.util.n nVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = null;
        }
        if ((i10 & 4) != 0) {
            str = b0Var.getMeta();
        }
        analyticsClient.logMetric$vungle_ads_release(b0Var, nVar, str);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient analyticsClient, x xVar, com.vungle.ads.internal.util.n nVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = null;
        }
        if ((i10 & 4) != 0) {
            str = xVar.getMeta();
        }
        analyticsClient.logMetric$vungle_ads_release(xVar, nVar, str);
    }

    public final synchronized void logMetric$vungle_ads_release(a0 singleValueMetric, com.vungle.ads.internal.util.n nVar, String str) {
        kotlin.jvm.internal.r.g(singleValueMetric, "singleValueMetric");
        logMetric$vungle_ads_release(singleValueMetric.getMetricType(), singleValueMetric.getValue(), nVar, str);
    }

    public final synchronized void logMetric$vungle_ads_release(b0 timeIntervalMetric, com.vungle.ads.internal.util.n nVar, String str) {
        kotlin.jvm.internal.r.g(timeIntervalMetric, "timeIntervalMetric");
        logMetric$vungle_ads_release(timeIntervalMetric.getMetricType(), timeIntervalMetric.getValue(), nVar, str);
    }

    public final synchronized void logMetric$vungle_ads_release(x oneShotTimeIntervalMetric, com.vungle.ads.internal.util.n nVar, String str) {
        kotlin.jvm.internal.r.g(oneShotTimeIntervalMetric, "oneShotTimeIntervalMetric");
        if (!oneShotTimeIntervalMetric.isLogged()) {
            logMetric$vungle_ads_release((b0) oneShotTimeIntervalMetric, nVar, str);
            oneShotTimeIntervalMetric.markLogged();
        }
    }

    public static /* synthetic */ void getErrors$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getExecutor$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getMetrics$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getMetricsEnabled$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getPendingErrors$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getPendingMetrics$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getRefreshEnabled$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getVungleApiClient$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void isInitialized$vungle_ads_release$annotations() {
    }
}
