package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.requests.DeviceCompliancePolicyStateCollectionPage;
import com.microsoft.graph.requests.DeviceConfigurationStateCollectionPage;
import com.microsoft.graph.requests.DeviceLogCollectionResponseCollectionPage;
import com.microsoft.graph.requests.UserCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedDevice extends Entity {
    @a
    @c(alternate = {"Iccid"}, value = "iccid")
    public String A;
    @a
    @c(alternate = {"Imei"}, value = "imei")
    public String B;
    @a
    @c(alternate = {"IsEncrypted"}, value = "isEncrypted")
    public Boolean C;
    @a
    @c(alternate = {"IsSupervised"}, value = "isSupervised")
    public Boolean D;
    @a
    @c(alternate = {"JailBroken"}, value = "jailBroken")
    public String E;
    @a
    @c(alternate = {"LastSyncDateTime"}, value = "lastSyncDateTime")
    public OffsetDateTime F;
    @a
    @c(alternate = {"ManagedDeviceName"}, value = "managedDeviceName")
    public String G;
    @a
    @c(alternate = {"ManagedDeviceOwnerType"}, value = "managedDeviceOwnerType")
    public ManagedDeviceOwnerType H;
    @a
    @c(alternate = {"ManagementAgent"}, value = "managementAgent")
    public ManagementAgentType I;
    @a
    @c(alternate = {"ManagementCertificateExpirationDate"}, value = "managementCertificateExpirationDate")
    public OffsetDateTime J;
    @a
    @c(alternate = {"Manufacturer"}, value = "manufacturer")
    public String K;
    @a
    @c(alternate = {"Meid"}, value = "meid")
    public String L;
    @a
    @c(alternate = {"Model"}, value = ge.B)
    public String M;
    @a
    @c(alternate = {"Notes"}, value = "notes")
    public String N;
    @a
    @c(alternate = {"OperatingSystem"}, value = "operatingSystem")
    public String O;
    @a
    @c(alternate = {"OsVersion"}, value = "osVersion")
    public String P;
    @a
    @c(alternate = {"PartnerReportedThreatState"}, value = "partnerReportedThreatState")
    public ManagedDevicePartnerReportedHealthState Q;
    @a
    @c(alternate = {"PhoneNumber"}, value = "phoneNumber")
    public String R;
    @a
    @c(alternate = {"PhysicalMemoryInBytes"}, value = "physicalMemoryInBytes")
    public Long S;
    @a
    @c(alternate = {"RemoteAssistanceSessionErrorDetails"}, value = "remoteAssistanceSessionErrorDetails")
    public String T;
    @a
    @c(alternate = {"RemoteAssistanceSessionUrl"}, value = "remoteAssistanceSessionUrl")
    public String U;
    @a
    @c(alternate = {"RequireUserEnrollmentApproval"}, value = "requireUserEnrollmentApproval")
    public Boolean V;
    @a
    @c(alternate = {"SerialNumber"}, value = "serialNumber")
    public String W;
    @a
    @c(alternate = {"SubscriberCarrier"}, value = "subscriberCarrier")
    public String X;
    @a
    @c(alternate = {"TotalStorageSpaceInBytes"}, value = "totalStorageSpaceInBytes")
    public Long Y;
    @a
    @c(alternate = {"Udid"}, value = "udid")
    public String Z;
    @a
    @c(alternate = {"UserDisplayName"}, value = "userDisplayName")

    /* renamed from: a0  reason: collision with root package name */
    public String f34759a0;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: b0  reason: collision with root package name */
    public String f34760b0;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: c0  reason: collision with root package name */
    public String f34761c0;
    @a
    @c(alternate = {"ActivationLockBypassCode"}, value = "activationLockBypassCode")

    /* renamed from: d  reason: collision with root package name */
    public String f34762d;
    @a
    @c(alternate = {"WiFiMacAddress"}, value = "wiFiMacAddress")

    /* renamed from: d0  reason: collision with root package name */
    public String f34763d0;
    @a
    @c(alternate = {"AndroidSecurityPatchLevel"}, value = "androidSecurityPatchLevel")

    /* renamed from: e  reason: collision with root package name */
    public String f34764e;
    @a
    @c(alternate = {"DeviceCompliancePolicyStates"}, value = "deviceCompliancePolicyStates")

    /* renamed from: e0  reason: collision with root package name */
    public DeviceCompliancePolicyStateCollectionPage f34765e0;
    @a
    @c(alternate = {"AzureADDeviceId"}, value = "azureADDeviceId")

    /* renamed from: f  reason: collision with root package name */
    public String f34766f;
    @a
    @c(alternate = {"DeviceConfigurationStates"}, value = "deviceConfigurationStates")

    /* renamed from: f0  reason: collision with root package name */
    public DeviceConfigurationStateCollectionPage f34767f0;
    @a
    @c(alternate = {"AzureADRegistered"}, value = "azureADRegistered")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f34768g;
    @a
    @c(alternate = {"DeviceCategory"}, value = "deviceCategory")

    /* renamed from: g0  reason: collision with root package name */
    public DeviceCategory f34769g0;
    @a
    @c(alternate = {"ComplianceGracePeriodExpirationDateTime"}, value = "complianceGracePeriodExpirationDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f34770h;
    @a
    @c(alternate = {"LogCollectionRequests"}, value = "logCollectionRequests")

    /* renamed from: h0  reason: collision with root package name */
    public DeviceLogCollectionResponseCollectionPage f34771h0;
    @a
    @c(alternate = {"ComplianceState"}, value = "complianceState")

    /* renamed from: i  reason: collision with root package name */
    public ComplianceState f34772i;

    /* renamed from: i0  reason: collision with root package name */
    public UserCollectionPage f34773i0;
    @a
    @c(alternate = {"ConfigurationManagerClientEnabledFeatures"}, value = "configurationManagerClientEnabledFeatures")

    /* renamed from: j  reason: collision with root package name */
    public ConfigurationManagerClientEnabledFeatures f34774j;
    @a
    @c(alternate = {"WindowsProtectionState"}, value = "windowsProtectionState")

    /* renamed from: j0  reason: collision with root package name */
    public WindowsProtectionState f34775j0;
    @a
    @c(alternate = {"DeviceActionResults"}, value = "deviceActionResults")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<DeviceActionResult> f34776k;
    @a
    @c(alternate = {"DeviceCategoryDisplayName"}, value = "deviceCategoryDisplayName")

    /* renamed from: l  reason: collision with root package name */
    public String f34777l;
    @a
    @c(alternate = {"DeviceEnrollmentType"}, value = "deviceEnrollmentType")

    /* renamed from: m  reason: collision with root package name */
    public DeviceEnrollmentType f34778m;
    @a
    @c(alternate = {"DeviceHealthAttestationState"}, value = "deviceHealthAttestationState")

    /* renamed from: n  reason: collision with root package name */
    public DeviceHealthAttestationState f34779n;
    @a
    @c(alternate = {"DeviceName"}, value = "deviceName")

    /* renamed from: o  reason: collision with root package name */
    public String f34780o;
    @a
    @c(alternate = {"DeviceRegistrationState"}, value = "deviceRegistrationState")

    /* renamed from: p  reason: collision with root package name */
    public DeviceRegistrationState f34781p;
    @a
    @c(alternate = {"EasActivated"}, value = "easActivated")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f34782q;
    @a
    @c(alternate = {"EasActivationDateTime"}, value = "easActivationDateTime")

    /* renamed from: r  reason: collision with root package name */
    public OffsetDateTime f34783r;
    @a
    @c(alternate = {"EasDeviceId"}, value = "easDeviceId")

    /* renamed from: s  reason: collision with root package name */
    public String f34784s;
    @a
    @c(alternate = {"EmailAddress"}, value = "emailAddress")

    /* renamed from: t  reason: collision with root package name */
    public String f34785t;
    @a
    @c(alternate = {"EnrolledDateTime"}, value = "enrolledDateTime")

    /* renamed from: u  reason: collision with root package name */
    public OffsetDateTime f34786u;
    @a
    @c(alternate = {"EthernetMacAddress"}, value = "ethernetMacAddress")

    /* renamed from: v  reason: collision with root package name */
    public String f34787v;
    @a
    @c(alternate = {"ExchangeAccessState"}, value = "exchangeAccessState")

    /* renamed from: w  reason: collision with root package name */
    public DeviceManagementExchangeAccessState f34788w;
    @a
    @c(alternate = {"ExchangeAccessStateReason"}, value = "exchangeAccessStateReason")

    /* renamed from: x  reason: collision with root package name */
    public DeviceManagementExchangeAccessStateReason f34789x;
    @a
    @c(alternate = {"ExchangeLastSuccessfulSyncDateTime"}, value = "exchangeLastSuccessfulSyncDateTime")

    /* renamed from: y  reason: collision with root package name */
    public OffsetDateTime f34790y;
    @a
    @c(alternate = {"FreeStorageSpaceInBytes"}, value = "freeStorageSpaceInBytes")

    /* renamed from: z  reason: collision with root package name */
    public Long f34791z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("deviceCompliancePolicyStates")) {
            this.f34765e0 = (DeviceCompliancePolicyStateCollectionPage) g0Var.b(kVar.s("deviceCompliancePolicyStates"), DeviceCompliancePolicyStateCollectionPage.class);
        }
        if (kVar.v("deviceConfigurationStates")) {
            this.f34767f0 = (DeviceConfigurationStateCollectionPage) g0Var.b(kVar.s("deviceConfigurationStates"), DeviceConfigurationStateCollectionPage.class);
        }
        if (kVar.v("logCollectionRequests")) {
            this.f34771h0 = (DeviceLogCollectionResponseCollectionPage) g0Var.b(kVar.s("logCollectionRequests"), DeviceLogCollectionResponseCollectionPage.class);
        }
        if (kVar.v("users")) {
            this.f34773i0 = (UserCollectionPage) g0Var.b(kVar.s("users"), UserCollectionPage.class);
        }
    }
}
