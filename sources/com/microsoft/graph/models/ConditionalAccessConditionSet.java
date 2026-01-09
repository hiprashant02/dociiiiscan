package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessConditionSet implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32381a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32382b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Applications"}, value = "applications")

    /* renamed from: c  reason: collision with root package name */
    public ConditionalAccessApplications f32383c;
    @a
    @c(alternate = {"ClientApplications"}, value = "clientApplications")

    /* renamed from: d  reason: collision with root package name */
    public ConditionalAccessClientApplications f32384d;
    @a
    @c(alternate = {"ClientAppTypes"}, value = "clientAppTypes")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<ConditionalAccessClientApp> f32385e;
    @a
    @c(alternate = {"Devices"}, value = "devices")

    /* renamed from: f  reason: collision with root package name */
    public ConditionalAccessDevices f32386f;
    @a
    @c(alternate = {"Locations"}, value = "locations")

    /* renamed from: g  reason: collision with root package name */
    public ConditionalAccessLocations f32387g;
    @a
    @c(alternate = {"Platforms"}, value = "platforms")

    /* renamed from: h  reason: collision with root package name */
    public ConditionalAccessPlatforms f32388h;
    @a
    @c(alternate = {"ServicePrincipalRiskLevels"}, value = "servicePrincipalRiskLevels")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<RiskLevel> f32389i;
    @a
    @c(alternate = {"SignInRiskLevels"}, value = "signInRiskLevels")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<RiskLevel> f32390j;
    @a
    @c(alternate = {"UserRiskLevels"}, value = "userRiskLevels")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<RiskLevel> f32391k;
    @a
    @c(alternate = {"Users"}, value = "users")

    /* renamed from: l  reason: collision with root package name */
    public ConditionalAccessUsers f32392l;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32382b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
