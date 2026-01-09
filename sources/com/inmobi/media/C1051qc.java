package com.inmobi.media;

import android.os.Build;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedHashMap;
/* renamed from: com.inmobi.media.qc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1051qc {

    /* renamed from: a  reason: collision with root package name */
    public TelemetryConfig f22856a;

    public C1051qc(TelemetryConfig telemetryConfig) {
        kotlin.jvm.internal.r.g(telemetryConfig, "telemetryConfig");
        this.f22856a = telemetryConfig;
    }

    public final void a(C0815b1 c0815b1) {
        if (Build.VERSION.SDK_INT < 30 || c0815b1 == null || c0815b1.f22258g != 6) {
            return;
        }
        a("ANREvent", c0815b1);
    }

    public final void a(String str, C1141x5 c1141x5) {
        if (this.f22856a.getPriorityEventsList().contains(str) && c1141x5 != null && Xc.a(c1141x5)) {
            C0931ic.b(str, new LinkedHashMap(), EnumC0991mc.f22736a);
        }
    }
}
