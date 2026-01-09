package com.vungle.ads.internal.downloader;

import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.b0;
import com.vungle.ads.internal.e;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.util.n;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: DownloadRequest.kt */
/* loaded from: classes5.dex */
public final class DownloadRequest {
    private final AdAsset asset;
    private final AtomicBoolean cancelled;
    private b0 downloadDuration;
    private final n logEntry;
    private final Priority priority;

    /* compiled from: DownloadRequest.kt */
    /* loaded from: classes5.dex */
    public enum Priority {
        CRITICAL(-2147483647),
        HIGHEST(0),
        HIGH(1),
        LOWEST(Integer.MAX_VALUE);
        
        private final int priority;

        Priority(int i10) {
            this.priority = i10;
        }

        public final int getPriority() {
            return this.priority;
        }
    }

    public DownloadRequest(Priority priority, AdAsset asset, n nVar) {
        r.g(priority, "priority");
        r.g(asset, "asset");
        this.priority = priority;
        this.asset = asset;
        this.logEntry = nVar;
        this.cancelled = new AtomicBoolean(false);
    }

    public final void cancel() {
        this.cancelled.set(true);
    }

    public final AdAsset getAsset() {
        return this.asset;
    }

    public final n getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    /* renamed from: getPriority  reason: collision with other method in class */
    public final Priority m32getPriority() {
        return this.priority;
    }

    public final boolean isCancelled() {
        return this.cancelled.get();
    }

    public final boolean isHtmlTemplate() {
        return r.b(this.asset.getAdIdentifier(), com.vungle.ads.internal.model.a.KEY_VM);
    }

    public final boolean isMainVideo() {
        return r.b(this.asset.getAdIdentifier(), e.KEY_MAIN_VIDEO);
    }

    public final boolean isTemplate() {
        if (this.asset.getFileType() != AdAsset.FileType.ZIP && !isHtmlTemplate()) {
            return false;
        }
        return true;
    }

    public final void startRecord() {
        b0 b0Var = new b0(Sdk$SDKMetric.SDKMetricType.TEMPLATE_DOWNLOAD_DURATION_MS);
        this.downloadDuration = b0Var;
        b0Var.markStart();
    }

    public final void stopRecord() {
        b0 b0Var = this.downloadDuration;
        if (b0Var != null) {
            b0Var.markEnd();
            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(b0Var, this.logEntry, this.asset.getServerPath());
        }
    }

    public String toString() {
        return "DownloadRequest{, priority=" + this.priority + ", url='" + this.asset.getServerPath() + "', path='" + this.asset.getLocalPath() + "', cancelled=" + this.cancelled + ", logEntry=" + this.logEntry + '}';
    }

    public final int getPriority() {
        return this.priority.getPriority();
    }

    public /* synthetic */ DownloadRequest(Priority priority, AdAsset adAsset, n nVar, int i10, j jVar) {
        this(priority, adAsset, (i10 & 4) != 0 ? null : nVar);
    }
}
