package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedAppPolicyDeploymentSummary extends Entity {
    @a
    @c(alternate = {"ConfigurationDeployedUserCount"}, value = "configurationDeployedUserCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f34714d;
    @a
    @c(alternate = {"ConfigurationDeploymentSummaryPerApp"}, value = "configurationDeploymentSummaryPerApp")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<ManagedAppPolicyDeploymentSummaryPerApp> f34715e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f34716f;
    @a
    @c(alternate = {"LastRefreshTime"}, value = "lastRefreshTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f34717g;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: h  reason: collision with root package name */
    public String f34718h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
