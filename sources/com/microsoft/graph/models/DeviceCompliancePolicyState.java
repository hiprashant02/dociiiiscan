package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceCompliancePolicyState extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f32934d;
    @a
    @c(alternate = {"PlatformType"}, value = "platformType")

    /* renamed from: e  reason: collision with root package name */
    public PolicyPlatformType f32935e;
    @a
    @c(alternate = {"SettingCount"}, value = "settingCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f32936f;
    @a
    @c(alternate = {"SettingStates"}, value = "settingStates")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<DeviceCompliancePolicySettingState> f32937g;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: h  reason: collision with root package name */
    public ComplianceStatus f32938h;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: i  reason: collision with root package name */
    public Integer f32939i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
