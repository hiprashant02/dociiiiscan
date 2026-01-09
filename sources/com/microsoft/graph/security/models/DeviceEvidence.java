package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceEvidence extends AlertEvidence {
    @a
    @c(alternate = {"AzureAdDeviceId"}, value = "azureAdDeviceId")

    /* renamed from: j  reason: collision with root package name */
    public String f39492j;
    @a
    @c(alternate = {"DefenderAvStatus"}, value = "defenderAvStatus")

    /* renamed from: k  reason: collision with root package name */
    public DefenderAvStatus f39493k;
    @a
    @c(alternate = {"DeviceDnsName"}, value = "deviceDnsName")

    /* renamed from: l  reason: collision with root package name */
    public String f39494l;
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f39495m;
    @a
    @c(alternate = {"HealthStatus"}, value = "healthStatus")

    /* renamed from: n  reason: collision with root package name */
    public DeviceHealthStatus f39496n;
    @a
    @c(alternate = {"IpInterfaces"}, value = "ipInterfaces")

    /* renamed from: o  reason: collision with root package name */
    public List<String> f39497o;
    @a
    @c(alternate = {"LoggedOnUsers"}, value = "loggedOnUsers")

    /* renamed from: p  reason: collision with root package name */
    public List<LoggedOnUser> f39498p;
    @a
    @c(alternate = {"MdeDeviceId"}, value = "mdeDeviceId")

    /* renamed from: q  reason: collision with root package name */
    public String f39499q;
    @a
    @c(alternate = {"OnboardingStatus"}, value = "onboardingStatus")

    /* renamed from: r  reason: collision with root package name */
    public OnboardingStatus f39500r;
    @a
    @c(alternate = {"OsBuild"}, value = "osBuild")

    /* renamed from: s  reason: collision with root package name */
    public Long f39501s;
    @a
    @c(alternate = {"OsPlatform"}, value = "osPlatform")

    /* renamed from: t  reason: collision with root package name */
    public String f39502t;
    @a
    @c(alternate = {"RbacGroupId"}, value = "rbacGroupId")

    /* renamed from: u  reason: collision with root package name */
    public Integer f39503u;
    @a
    @c(alternate = {"RbacGroupName"}, value = "rbacGroupName")

    /* renamed from: v  reason: collision with root package name */
    public String f39504v;
    @a
    @c(alternate = {"RiskScore"}, value = "riskScore")

    /* renamed from: w  reason: collision with root package name */
    public DeviceRiskScore f39505w;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: x  reason: collision with root package name */
    public String f39506x;
    @a
    @c(alternate = {"VmMetadata"}, value = "vmMetadata")

    /* renamed from: y  reason: collision with root package name */
    public VmMetadata f39507y;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
