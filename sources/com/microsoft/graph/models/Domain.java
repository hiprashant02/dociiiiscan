package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.requests.DomainDnsRecordCollectionPage;
import com.microsoft.graph.requests.InternalDomainFederationCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Domain extends Entity {
    @a
    @c(alternate = {"AuthenticationType"}, value = "authenticationType")

    /* renamed from: d  reason: collision with root package name */
    public String f33310d;
    @a
    @c(alternate = {"AvailabilityStatus"}, value = "availabilityStatus")

    /* renamed from: e  reason: collision with root package name */
    public String f33311e;
    @a
    @c(alternate = {"IsAdminManaged"}, value = "isAdminManaged")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f33312f;
    @a
    @c(alternate = {"IsDefault"}, value = "isDefault")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f33313g;
    @a
    @c(alternate = {"IsInitial"}, value = "isInitial")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f33314h;
    @a
    @c(alternate = {"IsRoot"}, value = "isRoot")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f33315i;
    @a
    @c(alternate = {"IsVerified"}, value = "isVerified")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f33316j;
    @a
    @c(alternate = {"Manufacturer"}, value = "manufacturer")

    /* renamed from: k  reason: collision with root package name */
    public String f33317k;
    @a
    @c(alternate = {"Model"}, value = ge.B)

    /* renamed from: l  reason: collision with root package name */
    public String f33318l;
    @a
    @c(alternate = {"PasswordNotificationWindowInDays"}, value = "passwordNotificationWindowInDays")

    /* renamed from: m  reason: collision with root package name */
    public Integer f33319m;
    @a
    @c(alternate = {"PasswordValidityPeriodInDays"}, value = "passwordValidityPeriodInDays")

    /* renamed from: n  reason: collision with root package name */
    public Integer f33320n;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: o  reason: collision with root package name */
    public DomainState f33321o;
    @a
    @c(alternate = {"SupportedServices"}, value = "supportedServices")

    /* renamed from: p  reason: collision with root package name */
    public java.util.List<String> f33322p;

    /* renamed from: q  reason: collision with root package name */
    public DirectoryObjectCollectionPage f33323q;
    @a
    @c(alternate = {"FederationConfiguration"}, value = "federationConfiguration")

    /* renamed from: r  reason: collision with root package name */
    public InternalDomainFederationCollectionPage f33324r;
    @a
    @c(alternate = {"ServiceConfigurationRecords"}, value = "serviceConfigurationRecords")

    /* renamed from: s  reason: collision with root package name */
    public DomainDnsRecordCollectionPage f33325s;
    @a
    @c(alternate = {"VerificationDnsRecords"}, value = "verificationDnsRecords")

    /* renamed from: t  reason: collision with root package name */
    public DomainDnsRecordCollectionPage f33326t;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("domainNameReferences")) {
            this.f33323q = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("domainNameReferences"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("federationConfiguration")) {
            this.f33324r = (InternalDomainFederationCollectionPage) g0Var.b(kVar.s("federationConfiguration"), InternalDomainFederationCollectionPage.class);
        }
        if (kVar.v("serviceConfigurationRecords")) {
            this.f33325s = (DomainDnsRecordCollectionPage) g0Var.b(kVar.s("serviceConfigurationRecords"), DomainDnsRecordCollectionPage.class);
        }
        if (kVar.v("verificationDnsRecords")) {
            this.f33326t = (DomainDnsRecordCollectionPage) g0Var.b(kVar.s("verificationDnsRecords"), DomainDnsRecordCollectionPage.class);
        }
    }
}
