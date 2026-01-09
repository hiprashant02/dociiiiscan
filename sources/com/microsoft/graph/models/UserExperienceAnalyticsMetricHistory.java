package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsMetricHistory extends Entity {
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: d  reason: collision with root package name */
    public String f38321d;
    @a
    @c(alternate = {"MetricDateTime"}, value = "metricDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f38322e;
    @a
    @c(alternate = {"MetricType"}, value = "metricType")

    /* renamed from: f  reason: collision with root package name */
    public String f38323f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
