package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsWorkFromAnywhereDevice extends Entity {
    @a
    @c(alternate = {"ProcessorFamilyCheckFailed"}, value = "processorFamilyCheckFailed")
    public Boolean A;
    @a
    @c(alternate = {"ProcessorSpeedCheckFailed"}, value = "processorSpeedCheckFailed")
    public Boolean B;
    @a
    @c(alternate = {"RamCheckFailed"}, value = "ramCheckFailed")
    public Boolean C;
    @a
    @c(alternate = {"SecureBootCheckFailed"}, value = "secureBootCheckFailed")
    public Boolean D;
    @a
    @c(alternate = {"SerialNumber"}, value = "serialNumber")
    public String E;
    @a
    @c(alternate = {"StorageCheckFailed"}, value = "storageCheckFailed")
    public Boolean F;
    @a
    @c(alternate = {"TenantAttached"}, value = "tenantAttached")
    public Boolean G;
    @a
    @c(alternate = {"TpmCheckFailed"}, value = "tpmCheckFailed")
    public Boolean H;
    @a
    @c(alternate = {"UpgradeEligibility"}, value = "upgradeEligibility")
    public OperatingSystemUpgradeEligibility I;
    @a
    @c(alternate = {"WindowsScore"}, value = "windowsScore")
    public Double J;
    @a
    @c(alternate = {"WorkFromAnywhereScore"}, value = "workFromAnywhereScore")
    public Double K;
    @a
    @c(alternate = {"AutoPilotProfileAssigned"}, value = "autoPilotProfileAssigned")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f38341d;
    @a
    @c(alternate = {"AutoPilotRegistered"}, value = "autoPilotRegistered")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f38342e;
    @a
    @c(alternate = {"AzureAdDeviceId"}, value = "azureAdDeviceId")

    /* renamed from: f  reason: collision with root package name */
    public String f38343f;
    @a
    @c(alternate = {"AzureAdJoinType"}, value = "azureAdJoinType")

    /* renamed from: g  reason: collision with root package name */
    public String f38344g;
    @a
    @c(alternate = {"AzureAdRegistered"}, value = "azureAdRegistered")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f38345h;
    @a
    @c(alternate = {"CloudIdentityScore"}, value = "cloudIdentityScore")

    /* renamed from: i  reason: collision with root package name */
    public Double f38346i;
    @a
    @c(alternate = {"CloudManagementScore"}, value = "cloudManagementScore")

    /* renamed from: j  reason: collision with root package name */
    public Double f38347j;
    @a
    @c(alternate = {"CloudProvisioningScore"}, value = "cloudProvisioningScore")

    /* renamed from: k  reason: collision with root package name */
    public Double f38348k;
    @a
    @c(alternate = {"CompliancePolicySetToIntune"}, value = "compliancePolicySetToIntune")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f38349l;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: m  reason: collision with root package name */
    public String f38350m;
    @a
    @c(alternate = {"DeviceName"}, value = "deviceName")

    /* renamed from: n  reason: collision with root package name */
    public String f38351n;
    @a
    @c(alternate = {"HealthStatus"}, value = "healthStatus")

    /* renamed from: o  reason: collision with root package name */
    public UserExperienceAnalyticsHealthState f38352o;
    @a
    @c(alternate = {"IsCloudManagedGatewayEnabled"}, value = "isCloudManagedGatewayEnabled")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f38353p;
    @a
    @c(alternate = {"ManagedBy"}, value = "managedBy")

    /* renamed from: q  reason: collision with root package name */
    public String f38354q;
    @a
    @c(alternate = {"Manufacturer"}, value = "manufacturer")

    /* renamed from: r  reason: collision with root package name */
    public String f38355r;
    @a
    @c(alternate = {"Model"}, value = ge.B)

    /* renamed from: s  reason: collision with root package name */
    public String f38356s;
    @a
    @c(alternate = {"OsCheckFailed"}, value = "osCheckFailed")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f38357t;
    @a
    @c(alternate = {"OsDescription"}, value = "osDescription")

    /* renamed from: u  reason: collision with root package name */
    public String f38358u;
    @a
    @c(alternate = {"OsVersion"}, value = "osVersion")

    /* renamed from: v  reason: collision with root package name */
    public String f38359v;
    @a
    @c(alternate = {"OtherWorkloadsSetToIntune"}, value = "otherWorkloadsSetToIntune")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f38360w;
    @a
    @c(alternate = {"Ownership"}, value = "ownership")

    /* renamed from: x  reason: collision with root package name */
    public String f38361x;
    @a
    @c(alternate = {"Processor64BitCheckFailed"}, value = "processor64BitCheckFailed")

    /* renamed from: y  reason: collision with root package name */
    public Boolean f38362y;
    @a
    @c(alternate = {"ProcessorCoreCountCheckFailed"}, value = "processorCoreCountCheckFailed")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f38363z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
