package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.TargetedManagedAppPolicyAssignmentCollectionPage;
import com.microsoft.graph.requests.WindowsInformationProtectionAppLockerFileCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsInformationProtection extends ManagedAppPolicy {
    @a
    @c(alternate = {"ProtectionUnderLockConfigRequired"}, value = "protectionUnderLockConfigRequired")
    public Boolean A;
    @a
    @c(alternate = {"RevokeOnUnenrollDisabled"}, value = "revokeOnUnenrollDisabled")
    public Boolean B;
    @a
    @c(alternate = {"RightsManagementServicesTemplateId"}, value = "rightsManagementServicesTemplateId")
    public UUID C;
    @a
    @c(alternate = {"SmbAutoEncryptedFileExtensions"}, value = "smbAutoEncryptedFileExtensions")
    public java.util.List<WindowsInformationProtectionResourceCollection> D;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")
    public TargetedManagedAppPolicyAssignmentCollectionPage E;
    @a
    @c(alternate = {"ExemptAppLockerFiles"}, value = "exemptAppLockerFiles")
    public WindowsInformationProtectionAppLockerFileCollectionPage F;
    @a
    @c(alternate = {"ProtectedAppLockerFiles"}, value = "protectedAppLockerFiles")
    public WindowsInformationProtectionAppLockerFileCollectionPage G;
    @a
    @c(alternate = {"AzureRightsManagementServicesAllowed"}, value = "azureRightsManagementServicesAllowed")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f38905i;
    @a
    @c(alternate = {"DataRecoveryCertificate"}, value = "dataRecoveryCertificate")

    /* renamed from: j  reason: collision with root package name */
    public WindowsInformationProtectionDataRecoveryCertificate f38906j;
    @a
    @c(alternate = {"EnforcementLevel"}, value = "enforcementLevel")

    /* renamed from: k  reason: collision with root package name */
    public WindowsInformationProtectionEnforcementLevel f38907k;
    @a
    @c(alternate = {"EnterpriseDomain"}, value = "enterpriseDomain")

    /* renamed from: l  reason: collision with root package name */
    public String f38908l;
    @a
    @c(alternate = {"EnterpriseInternalProxyServers"}, value = "enterpriseInternalProxyServers")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<WindowsInformationProtectionResourceCollection> f38909m;
    @a
    @c(alternate = {"EnterpriseIPRanges"}, value = "enterpriseIPRanges")

    /* renamed from: n  reason: collision with root package name */
    public java.util.List<WindowsInformationProtectionIPRangeCollection> f38910n;
    @a
    @c(alternate = {"EnterpriseIPRangesAreAuthoritative"}, value = "enterpriseIPRangesAreAuthoritative")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f38911o;
    @a
    @c(alternate = {"EnterpriseNetworkDomainNames"}, value = "enterpriseNetworkDomainNames")

    /* renamed from: p  reason: collision with root package name */
    public java.util.List<WindowsInformationProtectionResourceCollection> f38912p;
    @a
    @c(alternate = {"EnterpriseProtectedDomainNames"}, value = "enterpriseProtectedDomainNames")

    /* renamed from: q  reason: collision with root package name */
    public java.util.List<WindowsInformationProtectionResourceCollection> f38913q;
    @a
    @c(alternate = {"EnterpriseProxiedDomains"}, value = "enterpriseProxiedDomains")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<WindowsInformationProtectionProxiedDomainCollection> f38914r;
    @a
    @c(alternate = {"EnterpriseProxyServers"}, value = "enterpriseProxyServers")

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<WindowsInformationProtectionResourceCollection> f38915s;
    @a
    @c(alternate = {"EnterpriseProxyServersAreAuthoritative"}, value = "enterpriseProxyServersAreAuthoritative")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f38916t;
    @a
    @c(alternate = {"ExemptApps"}, value = "exemptApps")

    /* renamed from: u  reason: collision with root package name */
    public java.util.List<WindowsInformationProtectionApp> f38917u;
    @a
    @c(alternate = {"IconsVisible"}, value = "iconsVisible")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f38918v;
    @a
    @c(alternate = {"IndexingEncryptedStoresOrItemsBlocked"}, value = "indexingEncryptedStoresOrItemsBlocked")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f38919w;
    @a
    @c(alternate = {"IsAssigned"}, value = "isAssigned")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f38920x;
    @a
    @c(alternate = {"NeutralDomainResources"}, value = "neutralDomainResources")

    /* renamed from: y  reason: collision with root package name */
    public java.util.List<WindowsInformationProtectionResourceCollection> f38921y;
    @a
    @c(alternate = {"ProtectedApps"}, value = "protectedApps")

    /* renamed from: z  reason: collision with root package name */
    public java.util.List<WindowsInformationProtectionApp> f38922z;

    @Override // com.microsoft.graph.models.ManagedAppPolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("assignments")) {
            this.E = (TargetedManagedAppPolicyAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), TargetedManagedAppPolicyAssignmentCollectionPage.class);
        }
        if (kVar.v("exemptAppLockerFiles")) {
            this.F = (WindowsInformationProtectionAppLockerFileCollectionPage) g0Var.b(kVar.s("exemptAppLockerFiles"), WindowsInformationProtectionAppLockerFileCollectionPage.class);
        }
        if (kVar.v("protectedAppLockerFiles")) {
            this.G = (WindowsInformationProtectionAppLockerFileCollectionPage) g0Var.b(kVar.s("protectedAppLockerFiles"), WindowsInformationProtectionAppLockerFileCollectionPage.class);
        }
    }
}
