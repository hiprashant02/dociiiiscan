package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DeviceComplianceSettingStateCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceCompliancePolicySettingStateSummary extends Entity {
    @a
    @c(alternate = {"CompliantDeviceCount"}, value = "compliantDeviceCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f32923d;
    @a
    @c(alternate = {"ConflictDeviceCount"}, value = "conflictDeviceCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f32924e;
    @a
    @c(alternate = {"ErrorDeviceCount"}, value = "errorDeviceCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f32925f;
    @a
    @c(alternate = {"NonCompliantDeviceCount"}, value = "nonCompliantDeviceCount")

    /* renamed from: g  reason: collision with root package name */
    public Integer f32926g;
    @a
    @c(alternate = {"NotApplicableDeviceCount"}, value = "notApplicableDeviceCount")

    /* renamed from: h  reason: collision with root package name */
    public Integer f32927h;
    @a
    @c(alternate = {"PlatformType"}, value = "platformType")

    /* renamed from: i  reason: collision with root package name */
    public PolicyPlatformType f32928i;
    @a
    @c(alternate = {"RemediatedDeviceCount"}, value = "remediatedDeviceCount")

    /* renamed from: j  reason: collision with root package name */
    public Integer f32929j;
    @a
    @c(alternate = {"Setting"}, value = "setting")

    /* renamed from: k  reason: collision with root package name */
    public String f32930k;
    @a
    @c(alternate = {"SettingName"}, value = "settingName")

    /* renamed from: l  reason: collision with root package name */
    public String f32931l;
    @a
    @c(alternate = {"UnknownDeviceCount"}, value = "unknownDeviceCount")

    /* renamed from: m  reason: collision with root package name */
    public Integer f32932m;
    @a
    @c(alternate = {"DeviceComplianceSettingStates"}, value = "deviceComplianceSettingStates")

    /* renamed from: n  reason: collision with root package name */
    public DeviceComplianceSettingStateCollectionPage f32933n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("deviceComplianceSettingStates")) {
            this.f32933n = (DeviceComplianceSettingStateCollectionPage) g0Var.b(kVar.s("deviceComplianceSettingStates"), DeviceComplianceSettingStateCollectionPage.class);
        }
    }
}
