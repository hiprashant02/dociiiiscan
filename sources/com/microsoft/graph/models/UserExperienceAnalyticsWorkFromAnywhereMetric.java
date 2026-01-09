package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.UserExperienceAnalyticsWorkFromAnywhereDeviceCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsWorkFromAnywhereMetric extends Entity {
    @a
    @c(alternate = {"MetricDevices"}, value = "metricDevices")

    /* renamed from: d  reason: collision with root package name */
    public UserExperienceAnalyticsWorkFromAnywhereDeviceCollectionPage f38391d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("metricDevices")) {
            this.f38391d = (UserExperienceAnalyticsWorkFromAnywhereDeviceCollectionPage) g0Var.b(kVar.s("metricDevices"), UserExperienceAnalyticsWorkFromAnywhereDeviceCollectionPage.class);
        }
    }
}
