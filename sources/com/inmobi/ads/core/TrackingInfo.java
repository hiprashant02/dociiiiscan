package com.inmobi.ads.core;

import androidx.annotation.Keep;
import java.util.List;
import yj.r;
@Keep
/* loaded from: classes2.dex */
public final class TrackingInfo {
    private final String imBaseUrl = "";
    private final List<Trackers> trackers;

    public TrackingInfo() {
        List<Trackers> j10;
        j10 = r.j();
        this.trackers = j10;
    }

    public final String getImBaseUrl() {
        return this.imBaseUrl;
    }

    public final List<Trackers> getTrackers() {
        return this.trackers;
    }
}
