package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsWorkFromAnywhereDevicesSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38364a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38365b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AutopilotDevicesSummary"}, value = "autopilotDevicesSummary")

    /* renamed from: c  reason: collision with root package name */
    public UserExperienceAnalyticsAutopilotDevicesSummary f38366c;
    @a
    @c(alternate = {"CloudIdentityDevicesSummary"}, value = "cloudIdentityDevicesSummary")

    /* renamed from: d  reason: collision with root package name */
    public UserExperienceAnalyticsCloudIdentityDevicesSummary f38367d;
    @a
    @c(alternate = {"CloudManagementDevicesSummary"}, value = "cloudManagementDevicesSummary")

    /* renamed from: e  reason: collision with root package name */
    public UserExperienceAnalyticsCloudManagementDevicesSummary f38368e;
    @a
    @c(alternate = {"CoManagedDevices"}, value = "coManagedDevices")

    /* renamed from: f  reason: collision with root package name */
    public Integer f38369f;
    @a
    @c(alternate = {"DevicesNotAutopilotRegistered"}, value = "devicesNotAutopilotRegistered")

    /* renamed from: g  reason: collision with root package name */
    public Integer f38370g;
    @a
    @c(alternate = {"DevicesWithoutAutopilotProfileAssigned"}, value = "devicesWithoutAutopilotProfileAssigned")

    /* renamed from: h  reason: collision with root package name */
    public Integer f38371h;
    @a
    @c(alternate = {"DevicesWithoutCloudIdentity"}, value = "devicesWithoutCloudIdentity")

    /* renamed from: i  reason: collision with root package name */
    public Integer f38372i;
    @a
    @c(alternate = {"IntuneDevices"}, value = "intuneDevices")

    /* renamed from: j  reason: collision with root package name */
    public Integer f38373j;
    @a
    @c(alternate = {"TenantAttachDevices"}, value = "tenantAttachDevices")

    /* renamed from: k  reason: collision with root package name */
    public Integer f38374k;
    @a
    @c(alternate = {"TotalDevices"}, value = "totalDevices")

    /* renamed from: l  reason: collision with root package name */
    public Integer f38375l;
    @a
    @c(alternate = {"UnsupportedOSversionDevices"}, value = "unsupportedOSversionDevices")

    /* renamed from: m  reason: collision with root package name */
    public Integer f38376m;
    @a
    @c(alternate = {"Windows10Devices"}, value = "windows10Devices")

    /* renamed from: n  reason: collision with root package name */
    public Integer f38377n;
    @a
    @c(alternate = {"Windows10DevicesSummary"}, value = "windows10DevicesSummary")

    /* renamed from: o  reason: collision with root package name */
    public UserExperienceAnalyticsWindows10DevicesSummary f38378o;
    @a
    @c(alternate = {"Windows10DevicesWithoutTenantAttach"}, value = "windows10DevicesWithoutTenantAttach")

    /* renamed from: p  reason: collision with root package name */
    public Integer f38379p;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38365b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
