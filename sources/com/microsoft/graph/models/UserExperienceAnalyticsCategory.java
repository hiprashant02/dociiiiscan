package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.UserExperienceAnalyticsMetricCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsCategory extends Entity {
    @a
    @c(alternate = {"Insights"}, value = "insights")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<UserExperienceAnalyticsInsight> f38245d;
    @a
    @c(alternate = {"MetricValues"}, value = "metricValues")

    /* renamed from: e  reason: collision with root package name */
    public UserExperienceAnalyticsMetricCollectionPage f38246e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("metricValues")) {
            this.f38246e = (UserExperienceAnalyticsMetricCollectionPage) g0Var.b(kVar.s("metricValues"), UserExperienceAnalyticsMetricCollectionPage.class);
        }
    }
}
