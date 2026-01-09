package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OrgContact extends DirectoryObject {
    @a
    @c(alternate = {"Addresses"}, value = "addresses")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<PhysicalOfficeAddress> f35420e;
    @a
    @c(alternate = {"CompanyName"}, value = "companyName")

    /* renamed from: f  reason: collision with root package name */
    public String f35421f;
    @a
    @c(alternate = {"Department"}, value = "department")

    /* renamed from: g  reason: collision with root package name */
    public String f35422g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f35423h;
    @a
    @c(alternate = {"GivenName"}, value = "givenName")

    /* renamed from: i  reason: collision with root package name */
    public String f35424i;
    @a
    @c(alternate = {"JobTitle"}, value = "jobTitle")

    /* renamed from: j  reason: collision with root package name */
    public String f35425j;
    @a
    @c(alternate = {"Mail"}, value = "mail")

    /* renamed from: k  reason: collision with root package name */
    public String f35426k;
    @a
    @c(alternate = {"MailNickname"}, value = "mailNickname")

    /* renamed from: l  reason: collision with root package name */
    public String f35427l;
    @a
    @c(alternate = {"OnPremisesLastSyncDateTime"}, value = "onPremisesLastSyncDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f35428m;
    @a
    @c(alternate = {"OnPremisesProvisioningErrors"}, value = "onPremisesProvisioningErrors")

    /* renamed from: n  reason: collision with root package name */
    public java.util.List<OnPremisesProvisioningError> f35429n;
    @a
    @c(alternate = {"OnPremisesSyncEnabled"}, value = "onPremisesSyncEnabled")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f35430o;
    @a
    @c(alternate = {"Phones"}, value = "phones")

    /* renamed from: p  reason: collision with root package name */
    public java.util.List<Phone> f35431p;
    @a
    @c(alternate = {"ProxyAddresses"}, value = "proxyAddresses")

    /* renamed from: q  reason: collision with root package name */
    public java.util.List<String> f35432q;
    @a
    @c(alternate = {"ServiceProvisioningErrors"}, value = "serviceProvisioningErrors")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<ServiceProvisioningError> f35433r;
    @a
    @c(alternate = {"Surname"}, value = "surname")

    /* renamed from: s  reason: collision with root package name */
    public String f35434s;

    /* renamed from: t  reason: collision with root package name */
    public DirectoryObjectCollectionPage f35435t;
    @a
    @c(alternate = {"Manager"}, value = "manager")

    /* renamed from: u  reason: collision with root package name */
    public DirectoryObject f35436u;

    /* renamed from: v  reason: collision with root package name */
    public DirectoryObjectCollectionPage f35437v;

    /* renamed from: w  reason: collision with root package name */
    public DirectoryObjectCollectionPage f35438w;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("directReports")) {
            this.f35435t = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("directReports"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("memberOf")) {
            this.f35437v = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("memberOf"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("transitiveMemberOf")) {
            this.f35438w = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("transitiveMemberOf"), DirectoryObjectCollectionPage.class);
        }
    }
}
