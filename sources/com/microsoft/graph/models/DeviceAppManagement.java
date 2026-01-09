package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AndroidManagedAppProtectionCollectionPage;
import com.microsoft.graph.requests.DefaultManagedAppProtectionCollectionPage;
import com.microsoft.graph.requests.IosManagedAppProtectionCollectionPage;
import com.microsoft.graph.requests.ManagedAppPolicyCollectionPage;
import com.microsoft.graph.requests.ManagedAppRegistrationCollectionPage;
import com.microsoft.graph.requests.ManagedAppStatusCollectionPage;
import com.microsoft.graph.requests.ManagedDeviceMobileAppConfigurationCollectionPage;
import com.microsoft.graph.requests.ManagedEBookCollectionPage;
import com.microsoft.graph.requests.MdmWindowsInformationProtectionPolicyCollectionPage;
import com.microsoft.graph.requests.MobileAppCategoryCollectionPage;
import com.microsoft.graph.requests.MobileAppCollectionPage;
import com.microsoft.graph.requests.TargetedManagedAppConfigurationCollectionPage;
import com.microsoft.graph.requests.VppTokenCollectionPage;
import com.microsoft.graph.requests.WindowsInformationProtectionPolicyCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceAppManagement extends Entity {
    @a
    @c(alternate = {"IsEnabledForMicrosoftStoreForBusiness"}, value = "isEnabledForMicrosoftStoreForBusiness")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f32849d;
    @a
    @c(alternate = {"MicrosoftStoreForBusinessLanguage"}, value = "microsoftStoreForBusinessLanguage")

    /* renamed from: e  reason: collision with root package name */
    public String f32850e;
    @a
    @c(alternate = {"MicrosoftStoreForBusinessLastCompletedApplicationSyncTime"}, value = "microsoftStoreForBusinessLastCompletedApplicationSyncTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f32851f;
    @a
    @c(alternate = {"MicrosoftStoreForBusinessLastSuccessfulSyncDateTime"}, value = "microsoftStoreForBusinessLastSuccessfulSyncDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f32852g;
    @a
    @c(alternate = {"ManagedEBooks"}, value = "managedEBooks")

    /* renamed from: h  reason: collision with root package name */
    public ManagedEBookCollectionPage f32853h;
    @a
    @c(alternate = {"MobileAppCategories"}, value = "mobileAppCategories")

    /* renamed from: i  reason: collision with root package name */
    public MobileAppCategoryCollectionPage f32854i;
    @a
    @c(alternate = {"MobileAppConfigurations"}, value = "mobileAppConfigurations")

    /* renamed from: j  reason: collision with root package name */
    public ManagedDeviceMobileAppConfigurationCollectionPage f32855j;
    @a
    @c(alternate = {"MobileApps"}, value = "mobileApps")

    /* renamed from: k  reason: collision with root package name */
    public MobileAppCollectionPage f32856k;
    @a
    @c(alternate = {"VppTokens"}, value = "vppTokens")

    /* renamed from: l  reason: collision with root package name */
    public VppTokenCollectionPage f32857l;
    @a
    @c(alternate = {"AndroidManagedAppProtections"}, value = "androidManagedAppProtections")

    /* renamed from: m  reason: collision with root package name */
    public AndroidManagedAppProtectionCollectionPage f32858m;
    @a
    @c(alternate = {"DefaultManagedAppProtections"}, value = "defaultManagedAppProtections")

    /* renamed from: n  reason: collision with root package name */
    public DefaultManagedAppProtectionCollectionPage f32859n;
    @a
    @c(alternate = {"IosManagedAppProtections"}, value = "iosManagedAppProtections")

    /* renamed from: o  reason: collision with root package name */
    public IosManagedAppProtectionCollectionPage f32860o;
    @a
    @c(alternate = {"ManagedAppPolicies"}, value = "managedAppPolicies")

    /* renamed from: p  reason: collision with root package name */
    public ManagedAppPolicyCollectionPage f32861p;
    @a
    @c(alternate = {"ManagedAppRegistrations"}, value = "managedAppRegistrations")

    /* renamed from: q  reason: collision with root package name */
    public ManagedAppRegistrationCollectionPage f32862q;
    @a
    @c(alternate = {"ManagedAppStatuses"}, value = "managedAppStatuses")

    /* renamed from: r  reason: collision with root package name */
    public ManagedAppStatusCollectionPage f32863r;
    @a
    @c(alternate = {"MdmWindowsInformationProtectionPolicies"}, value = "mdmWindowsInformationProtectionPolicies")

    /* renamed from: s  reason: collision with root package name */
    public MdmWindowsInformationProtectionPolicyCollectionPage f32864s;
    @a
    @c(alternate = {"TargetedManagedAppConfigurations"}, value = "targetedManagedAppConfigurations")

    /* renamed from: t  reason: collision with root package name */
    public TargetedManagedAppConfigurationCollectionPage f32865t;
    @a
    @c(alternate = {"WindowsInformationProtectionPolicies"}, value = "windowsInformationProtectionPolicies")

    /* renamed from: u  reason: collision with root package name */
    public WindowsInformationProtectionPolicyCollectionPage f32866u;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("managedEBooks")) {
            this.f32853h = (ManagedEBookCollectionPage) g0Var.b(kVar.s("managedEBooks"), ManagedEBookCollectionPage.class);
        }
        if (kVar.v("mobileAppCategories")) {
            this.f32854i = (MobileAppCategoryCollectionPage) g0Var.b(kVar.s("mobileAppCategories"), MobileAppCategoryCollectionPage.class);
        }
        if (kVar.v("mobileAppConfigurations")) {
            this.f32855j = (ManagedDeviceMobileAppConfigurationCollectionPage) g0Var.b(kVar.s("mobileAppConfigurations"), ManagedDeviceMobileAppConfigurationCollectionPage.class);
        }
        if (kVar.v("mobileApps")) {
            this.f32856k = (MobileAppCollectionPage) g0Var.b(kVar.s("mobileApps"), MobileAppCollectionPage.class);
        }
        if (kVar.v("vppTokens")) {
            this.f32857l = (VppTokenCollectionPage) g0Var.b(kVar.s("vppTokens"), VppTokenCollectionPage.class);
        }
        if (kVar.v("androidManagedAppProtections")) {
            this.f32858m = (AndroidManagedAppProtectionCollectionPage) g0Var.b(kVar.s("androidManagedAppProtections"), AndroidManagedAppProtectionCollectionPage.class);
        }
        if (kVar.v("defaultManagedAppProtections")) {
            this.f32859n = (DefaultManagedAppProtectionCollectionPage) g0Var.b(kVar.s("defaultManagedAppProtections"), DefaultManagedAppProtectionCollectionPage.class);
        }
        if (kVar.v("iosManagedAppProtections")) {
            this.f32860o = (IosManagedAppProtectionCollectionPage) g0Var.b(kVar.s("iosManagedAppProtections"), IosManagedAppProtectionCollectionPage.class);
        }
        if (kVar.v("managedAppPolicies")) {
            this.f32861p = (ManagedAppPolicyCollectionPage) g0Var.b(kVar.s("managedAppPolicies"), ManagedAppPolicyCollectionPage.class);
        }
        if (kVar.v("managedAppRegistrations")) {
            this.f32862q = (ManagedAppRegistrationCollectionPage) g0Var.b(kVar.s("managedAppRegistrations"), ManagedAppRegistrationCollectionPage.class);
        }
        if (kVar.v("managedAppStatuses")) {
            this.f32863r = (ManagedAppStatusCollectionPage) g0Var.b(kVar.s("managedAppStatuses"), ManagedAppStatusCollectionPage.class);
        }
        if (kVar.v("mdmWindowsInformationProtectionPolicies")) {
            this.f32864s = (MdmWindowsInformationProtectionPolicyCollectionPage) g0Var.b(kVar.s("mdmWindowsInformationProtectionPolicies"), MdmWindowsInformationProtectionPolicyCollectionPage.class);
        }
        if (kVar.v("targetedManagedAppConfigurations")) {
            this.f32865t = (TargetedManagedAppConfigurationCollectionPage) g0Var.b(kVar.s("targetedManagedAppConfigurations"), TargetedManagedAppConfigurationCollectionPage.class);
        }
        if (kVar.v("windowsInformationProtectionPolicies")) {
            this.f32866u = (WindowsInformationProtectionPolicyCollectionPage) g0Var.b(kVar.s("windowsInformationProtectionPolicies"), WindowsInformationProtectionPolicyCollectionPage.class);
        }
    }
}
