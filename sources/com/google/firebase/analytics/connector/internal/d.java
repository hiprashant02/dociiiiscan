package com.google.firebase.analytics.connector.internal;

import bc.a;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashSet;
import java.util.Set;
/* compiled from: com.google.android.gms:play-services-measurement-api@@21.1.1 */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    final Set f18458a;

    /* renamed from: b  reason: collision with root package name */
    private final a.b f18459b;

    /* renamed from: c  reason: collision with root package name */
    private final AppMeasurementSdk f18460c;

    /* renamed from: d  reason: collision with root package name */
    private final c f18461d;

    public d(AppMeasurementSdk appMeasurementSdk, a.b bVar) {
        this.f18459b = bVar;
        this.f18460c = appMeasurementSdk;
        c cVar = new c(this);
        this.f18461d = cVar;
        appMeasurementSdk.registerOnMeasurementEventListener(cVar);
        this.f18458a = new HashSet();
    }
}
