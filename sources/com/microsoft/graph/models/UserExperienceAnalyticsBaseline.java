package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsBaseline extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f38235d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f38236e;
    @a
    @c(alternate = {"IsBuiltIn"}, value = "isBuiltIn")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f38237f;
    @a
    @c(alternate = {"AppHealthMetrics"}, value = "appHealthMetrics")

    /* renamed from: g  reason: collision with root package name */
    public UserExperienceAnalyticsCategory f38238g;
    @a
    @c(alternate = {"BatteryHealthMetrics"}, value = "batteryHealthMetrics")

    /* renamed from: h  reason: collision with root package name */
    public UserExperienceAnalyticsCategory f38239h;
    @a
    @c(alternate = {"BestPracticesMetrics"}, value = "bestPracticesMetrics")

    /* renamed from: i  reason: collision with root package name */
    public UserExperienceAnalyticsCategory f38240i;
    @a
    @c(alternate = {"DeviceBootPerformanceMetrics"}, value = "deviceBootPerformanceMetrics")

    /* renamed from: j  reason: collision with root package name */
    public UserExperienceAnalyticsCategory f38241j;
    @a
    @c(alternate = {"RebootAnalyticsMetrics"}, value = "rebootAnalyticsMetrics")

    /* renamed from: k  reason: collision with root package name */
    public UserExperienceAnalyticsCategory f38242k;
    @a
    @c(alternate = {"ResourcePerformanceMetrics"}, value = "resourcePerformanceMetrics")

    /* renamed from: l  reason: collision with root package name */
    public UserExperienceAnalyticsCategory f38243l;
    @a
    @c(alternate = {"WorkFromAnywhereMetrics"}, value = "workFromAnywhereMetrics")

    /* renamed from: m  reason: collision with root package name */
    public UserExperienceAnalyticsCategory f38244m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
