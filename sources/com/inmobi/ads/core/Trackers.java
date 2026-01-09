package com.inmobi.ads.core;

import androidx.annotation.Keep;
import java.util.List;
import yj.r;
@Keep
/* loaded from: classes2.dex */
public final class Trackers {
    private final List<String> imExts;
    private final String type = "";
    private final List<String> url;

    public Trackers() {
        List<String> j10;
        List<String> j11;
        j10 = r.j();
        this.imExts = j10;
        j11 = r.j();
        this.url = j11;
    }

    public final List<String> getImExts() {
        return this.imExts;
    }

    public final String getType() {
        return this.type;
    }

    public final List<String> getUrl() {
        return this.url;
    }
}
