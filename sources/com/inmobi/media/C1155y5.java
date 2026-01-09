package com.inmobi.media;

import com.inmobi.commons.core.configs.CrashConfig;
/* renamed from: com.inmobi.media.y5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1155y5 {

    /* renamed from: a  reason: collision with root package name */
    public final Fb f23121a;

    /* renamed from: b  reason: collision with root package name */
    public final Fb f23122b;

    /* renamed from: c  reason: collision with root package name */
    public final Fb f23123c;

    /* renamed from: d  reason: collision with root package name */
    public final Fb f23124d;

    public C1155y5(CrashConfig config) {
        kotlin.jvm.internal.r.g(config, "config");
        this.f23121a = new Fb(config.getCrashConfig().getSamplingPercent());
        this.f23122b = new Fb(config.getCatchConfig().getSamplingPercent());
        this.f23123c = new Fb(config.getANRConfig().getWatchdog().getSamplingPercent());
        this.f23124d = new Fb(config.getANRConfig().getAppExitReason().getSamplingPercent());
    }
}
