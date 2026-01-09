package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsInsight implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38311a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38312b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"InsightId"}, value = "insightId")

    /* renamed from: c  reason: collision with root package name */
    public String f38313c;
    @a
    @c(alternate = {"Severity"}, value = "severity")

    /* renamed from: d  reason: collision with root package name */
    public UserExperienceAnalyticsInsightSeverity f38314d;
    @a
    @c(alternate = {"UserExperienceAnalyticsMetricId"}, value = "userExperienceAnalyticsMetricId")

    /* renamed from: e  reason: collision with root package name */
    public String f38315e;
    @a
    @c(alternate = {"Values"}, value = "values")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<UserExperienceAnalyticsInsightValue> f38316f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38312b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
