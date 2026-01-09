package com.google.firebase.analytics.connector.internal;

import bc.a;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
/* compiled from: com.google.android.gms:play-services-measurement-api@@21.1.1 */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final a.b f18463a;

    /* renamed from: b  reason: collision with root package name */
    private final AppMeasurementSdk f18464b;

    /* renamed from: c  reason: collision with root package name */
    private final e f18465c;

    public f(AppMeasurementSdk appMeasurementSdk, a.b bVar) {
        this.f18463a = bVar;
        this.f18464b = appMeasurementSdk;
        e eVar = new e(this);
        this.f18465c = eVar;
        appMeasurementSdk.registerOnMeasurementEventListener(eVar);
    }
}
