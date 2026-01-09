package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.requests.EducationClassCollectionPage;
import com.microsoft.graph.requests.EducationUserCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationSchool extends EducationOrganization {
    @a
    @c(alternate = {"Address"}, value = "address")

    /* renamed from: h  reason: collision with root package name */
    public PhysicalAddress f33530h;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: i  reason: collision with root package name */
    public IdentitySet f33531i;
    @a
    @c(alternate = {"ExternalId"}, value = "externalId")

    /* renamed from: j  reason: collision with root package name */
    public String f33532j;
    @a
    @c(alternate = {"ExternalPrincipalId"}, value = "externalPrincipalId")

    /* renamed from: k  reason: collision with root package name */
    public String f33533k;
    @a
    @c(alternate = {"Fax"}, value = "fax")

    /* renamed from: l  reason: collision with root package name */
    public String f33534l;
    @a
    @c(alternate = {"HighestGrade"}, value = "highestGrade")

    /* renamed from: m  reason: collision with root package name */
    public String f33535m;
    @a
    @c(alternate = {"LowestGrade"}, value = "lowestGrade")

    /* renamed from: n  reason: collision with root package name */
    public String f33536n;
    @a
    @c(alternate = {"Phone"}, value = BoxUser.FIELD_PHONE)

    /* renamed from: o  reason: collision with root package name */
    public String f33537o;
    @a
    @c(alternate = {"PrincipalEmail"}, value = "principalEmail")

    /* renamed from: p  reason: collision with root package name */
    public String f33538p;
    @a
    @c(alternate = {"PrincipalName"}, value = "principalName")

    /* renamed from: q  reason: collision with root package name */
    public String f33539q;
    @a
    @c(alternate = {"SchoolNumber"}, value = "schoolNumber")

    /* renamed from: r  reason: collision with root package name */
    public String f33540r;
    @a
    @c(alternate = {"AdministrativeUnit"}, value = "administrativeUnit")

    /* renamed from: s  reason: collision with root package name */
    public AdministrativeUnit f33541s;

    /* renamed from: t  reason: collision with root package name */
    public EducationClassCollectionPage f33542t;

    /* renamed from: u  reason: collision with root package name */
    public EducationUserCollectionPage f33543u;

    @Override // com.microsoft.graph.models.EducationOrganization, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("classes")) {
            this.f33542t = (EducationClassCollectionPage) g0Var.b(kVar.s("classes"), EducationClassCollectionPage.class);
        }
        if (kVar.v("users")) {
            this.f33543u = (EducationUserCollectionPage) g0Var.b(kVar.s("users"), EducationUserCollectionPage.class);
        }
    }
}
