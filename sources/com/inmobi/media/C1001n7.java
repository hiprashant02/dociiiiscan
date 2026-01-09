package com.inmobi.media;

import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedHashMap;
/* renamed from: com.inmobi.media.n7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1001n7 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public static final C1001n7 f22769a = new C1001n7();

    public C1001n7() {
        super(0);
    }

    @Override // jk.a
    public final Object invoke() {
        LinkedHashMap linkedHashMap = K2.f21604a;
        return ((TelemetryConfig) V4.a("telemetry", "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig", null)).getLpConfig();
    }
}
