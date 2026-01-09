package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.requests.ExtensionCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Device extends DirectoryObject {
    @a
    @c(alternate = {"TrustType"}, value = "trustType")
    public String A;
    public DirectoryObjectCollectionPage B;
    public DirectoryObjectCollectionPage C;
    public DirectoryObjectCollectionPage D;
    public DirectoryObjectCollectionPage E;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")
    public ExtensionCollectionPage F;
    @a
    @c(alternate = {"AccountEnabled"}, value = "accountEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f32816e;
    @a
    @c(alternate = {"AlternativeSecurityIds"}, value = "alternativeSecurityIds")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AlternativeSecurityId> f32817f;
    @a
    @c(alternate = {"ApproximateLastSignInDateTime"}, value = "approximateLastSignInDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f32818g;
    @a
    @c(alternate = {"ComplianceExpirationDateTime"}, value = "complianceExpirationDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f32819h;
    @a
    @c(alternate = {"DeviceCategory"}, value = "deviceCategory")

    /* renamed from: i  reason: collision with root package name */
    public String f32820i;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: j  reason: collision with root package name */
    public String f32821j;
    @a
    @c(alternate = {"DeviceMetadata"}, value = "deviceMetadata")

    /* renamed from: k  reason: collision with root package name */
    public String f32822k;
    @a
    @c(alternate = {"DeviceOwnership"}, value = "deviceOwnership")

    /* renamed from: l  reason: collision with root package name */
    public String f32823l;
    @a
    @c(alternate = {"DeviceVersion"}, value = "deviceVersion")

    /* renamed from: m  reason: collision with root package name */
    public Integer f32824m;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: n  reason: collision with root package name */
    public String f32825n;
    @a
    @c(alternate = {"EnrollmentProfileName"}, value = "enrollmentProfileName")

    /* renamed from: o  reason: collision with root package name */
    public String f32826o;
    @a
    @c(alternate = {"IsCompliant"}, value = "isCompliant")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f32827p;
    @a
    @c(alternate = {"IsManaged"}, value = "isManaged")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f32828q;
    @a
    @c(alternate = {"MdmAppId"}, value = "mdmAppId")

    /* renamed from: r  reason: collision with root package name */
    public String f32829r;
    @a
    @c(alternate = {"OnPremisesLastSyncDateTime"}, value = "onPremisesLastSyncDateTime")

    /* renamed from: s  reason: collision with root package name */
    public OffsetDateTime f32830s;
    @a
    @c(alternate = {"OnPremisesSyncEnabled"}, value = "onPremisesSyncEnabled")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f32831t;
    @a
    @c(alternate = {"OperatingSystem"}, value = "operatingSystem")

    /* renamed from: u  reason: collision with root package name */
    public String f32832u;
    @a
    @c(alternate = {"OperatingSystemVersion"}, value = "operatingSystemVersion")

    /* renamed from: v  reason: collision with root package name */
    public String f32833v;
    @a
    @c(alternate = {"PhysicalIds"}, value = "physicalIds")

    /* renamed from: w  reason: collision with root package name */
    public java.util.List<String> f32834w;
    @a
    @c(alternate = {"ProfileType"}, value = "profileType")

    /* renamed from: x  reason: collision with root package name */
    public String f32835x;
    @a
    @c(alternate = {"RegistrationDateTime"}, value = "registrationDateTime")

    /* renamed from: y  reason: collision with root package name */
    public OffsetDateTime f32836y;
    @a
    @c(alternate = {"SystemLabels"}, value = "systemLabels")

    /* renamed from: z  reason: collision with root package name */
    public java.util.List<String> f32837z;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("memberOf")) {
            this.B = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("memberOf"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("registeredOwners")) {
            this.C = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("registeredOwners"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("registeredUsers")) {
            this.D = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("registeredUsers"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("transitiveMemberOf")) {
            this.E = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("transitiveMemberOf"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("extensions")) {
            this.F = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
    }
}
