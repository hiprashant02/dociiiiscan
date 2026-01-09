package com.inmobi.media;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
/* renamed from: com.inmobi.media.uc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1106uc {

    /* renamed from: a  reason: collision with root package name */
    public final C0976lc f23037a;

    /* renamed from: b  reason: collision with root package name */
    public final Eb f23038b;

    /* renamed from: c  reason: collision with root package name */
    public final C1120vc f23039c;

    public C1106uc(C0976lc telemetryConfigMetaData, List samplingEvents) {
        kotlin.jvm.internal.r.g(telemetryConfigMetaData, "telemetryConfigMetaData");
        kotlin.jvm.internal.r.g(samplingEvents, "samplingEvents");
        this.f23037a = telemetryConfigMetaData;
        double random = Math.random();
        this.f23038b = new Eb(telemetryConfigMetaData, random, samplingEvents);
        this.f23039c = new C1120vc(telemetryConfigMetaData, random);
    }

    public final int a(EnumC0991mc telemetryEventType, String eventType) {
        kotlin.jvm.internal.r.g(telemetryEventType, "telemetryEventType");
        kotlin.jvm.internal.r.g(eventType, "eventType");
        int ordinal = telemetryEventType.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C1120vc c1120vc = this.f23039c;
                c1120vc.getClass();
                kotlin.jvm.internal.r.g(eventType, "eventType");
                if (c1120vc.f23057b < c1120vc.f23056a.f22693g) {
                    C0931ic c0931ic = C0931ic.f22580a;
                    return 2;
                }
                return 0;
            }
            throw new NoWhenBranchMatchedException();
        }
        Eb eb2 = this.f23038b;
        eb2.getClass();
        kotlin.jvm.internal.r.g(eventType, "eventType");
        if (!eb2.f21479c.contains(eventType)) {
            return 1;
        }
        if (eb2.f21478b < eb2.f21477a.f22693g) {
            C0931ic c0931ic2 = C0931ic.f22580a;
            return 2;
        }
        return 0;
    }
}
