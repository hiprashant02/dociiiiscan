package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.microsoft.graph.requests.CertificateBasedAuthConfigurationCollectionPage;
import com.microsoft.graph.requests.ExtensionCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Organization extends DirectoryObject {
    @a
    @c(alternate = {"VerifiedDomains"}, value = "verifiedDomains")
    public java.util.List<VerifiedDomain> A;
    @a
    @c(alternate = {"MobileDeviceManagementAuthority"}, value = "mobileDeviceManagementAuthority")
    public MdmAuthority B;
    @a
    @c(alternate = {"Branding"}, value = "branding")
    public OrganizationalBranding C;
    @a
    @c(alternate = {"CertificateBasedAuthConfiguration"}, value = "certificateBasedAuthConfiguration")
    public CertificateBasedAuthConfigurationCollectionPage D;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")
    public ExtensionCollectionPage E;
    @a
    @c(alternate = {"AssignedPlans"}, value = "assignedPlans")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AssignedPlan> f35439e;
    @a
    @c(alternate = {"BusinessPhones"}, value = "businessPhones")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f35440f;
    @a
    @c(alternate = {"City"}, value = "city")

    /* renamed from: g  reason: collision with root package name */
    public String f35441g;
    @a
    @c(alternate = {"Country"}, value = ImpressionData.IMPRESSION_DATA_KEY_COUNTRY)

    /* renamed from: h  reason: collision with root package name */
    public String f35442h;
    @a
    @c(alternate = {"CountryLetterCode"}, value = "countryLetterCode")

    /* renamed from: i  reason: collision with root package name */
    public String f35443i;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f35444j;
    @a
    @c(alternate = {"DefaultUsageLocation"}, value = "defaultUsageLocation")

    /* renamed from: k  reason: collision with root package name */
    public String f35445k;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: l  reason: collision with root package name */
    public String f35446l;
    @a
    @c(alternate = {"MarketingNotificationEmails"}, value = "marketingNotificationEmails")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<String> f35447m;
    @a
    @c(alternate = {"OnPremisesLastSyncDateTime"}, value = "onPremisesLastSyncDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f35448n;
    @a
    @c(alternate = {"OnPremisesSyncEnabled"}, value = "onPremisesSyncEnabled")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f35449o;
    @a
    @c(alternate = {"PartnerTenantType"}, value = "partnerTenantType")

    /* renamed from: p  reason: collision with root package name */
    public PartnerTenantType f35450p;
    @a
    @c(alternate = {"PostalCode"}, value = "postalCode")

    /* renamed from: q  reason: collision with root package name */
    public String f35451q;
    @a
    @c(alternate = {"PreferredLanguage"}, value = "preferredLanguage")

    /* renamed from: r  reason: collision with root package name */
    public String f35452r;
    @a
    @c(alternate = {"PrivacyProfile"}, value = "privacyProfile")

    /* renamed from: s  reason: collision with root package name */
    public PrivacyProfile f35453s;
    @a
    @c(alternate = {"ProvisionedPlans"}, value = "provisionedPlans")

    /* renamed from: t  reason: collision with root package name */
    public java.util.List<ProvisionedPlan> f35454t;
    @a
    @c(alternate = {"SecurityComplianceNotificationMails"}, value = "securityComplianceNotificationMails")

    /* renamed from: u  reason: collision with root package name */
    public java.util.List<String> f35455u;
    @a
    @c(alternate = {"SecurityComplianceNotificationPhones"}, value = "securityComplianceNotificationPhones")

    /* renamed from: v  reason: collision with root package name */
    public java.util.List<String> f35456v;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: w  reason: collision with root package name */
    public String f35457w;
    @a
    @c(alternate = {"Street"}, value = "street")

    /* renamed from: x  reason: collision with root package name */
    public String f35458x;
    @a
    @c(alternate = {"TechnicalNotificationMails"}, value = "technicalNotificationMails")

    /* renamed from: y  reason: collision with root package name */
    public java.util.List<String> f35459y;
    @a
    @c(alternate = {"TenantType"}, value = "tenantType")

    /* renamed from: z  reason: collision with root package name */
    public String f35460z;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("certificateBasedAuthConfiguration")) {
            this.D = (CertificateBasedAuthConfigurationCollectionPage) g0Var.b(kVar.s("certificateBasedAuthConfiguration"), CertificateBasedAuthConfigurationCollectionPage.class);
        }
        if (kVar.v("extensions")) {
            this.E = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
    }
}
