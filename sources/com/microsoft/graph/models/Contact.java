package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.ExtensionCollectionPage;
import com.microsoft.graph.requests.MultiValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.requests.SingleValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Contact extends OutlookItem {
    @a
    @c(alternate = {"MiddleName"}, value = "middleName")
    public String A;
    @a
    @c(alternate = {"MobilePhone"}, value = "mobilePhone")
    public String B;
    @a
    @c(alternate = {"NickName"}, value = "nickName")
    public String C;
    @a
    @c(alternate = {"OfficeLocation"}, value = "officeLocation")
    public String D;
    @a
    @c(alternate = {"OtherAddress"}, value = "otherAddress")
    public PhysicalAddress E;
    @a
    @c(alternate = {"ParentFolderId"}, value = "parentFolderId")
    public String F;
    @a
    @c(alternate = {"PersonalNotes"}, value = "personalNotes")
    public String G;
    @a
    @c(alternate = {"Profession"}, value = "profession")
    public String H;
    @a
    @c(alternate = {"SpouseName"}, value = "spouseName")
    public String I;
    @a
    @c(alternate = {"Surname"}, value = "surname")
    public String J;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)
    public String K;
    @a
    @c(alternate = {"YomiCompanyName"}, value = "yomiCompanyName")
    public String L;
    @a
    @c(alternate = {"YomiGivenName"}, value = "yomiGivenName")
    public String M;
    @a
    @c(alternate = {"YomiSurname"}, value = "yomiSurname")
    public String N;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")
    public ExtensionCollectionPage O;
    @a
    @c(alternate = {"MultiValueExtendedProperties"}, value = "multiValueExtendedProperties")
    public MultiValueLegacyExtendedPropertyCollectionPage P;
    @a
    @c(alternate = {"Photo"}, value = "photo")
    public ProfilePhoto Q;
    @a
    @c(alternate = {"SingleValueExtendedProperties"}, value = "singleValueExtendedProperties")
    public SingleValueLegacyExtendedPropertyCollectionPage R;
    @a
    @c(alternate = {"AssistantName"}, value = "assistantName")

    /* renamed from: h  reason: collision with root package name */
    public String f32488h;
    @a
    @c(alternate = {"Birthday"}, value = "birthday")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f32489i;
    @a
    @c(alternate = {"BusinessAddress"}, value = "businessAddress")

    /* renamed from: j  reason: collision with root package name */
    public PhysicalAddress f32490j;
    @a
    @c(alternate = {"BusinessHomePage"}, value = "businessHomePage")

    /* renamed from: k  reason: collision with root package name */
    public String f32491k;
    @a
    @c(alternate = {"BusinessPhones"}, value = "businessPhones")

    /* renamed from: l  reason: collision with root package name */
    public java.util.List<String> f32492l;
    @a
    @c(alternate = {"Children"}, value = "children")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<String> f32493m;
    @a
    @c(alternate = {"CompanyName"}, value = "companyName")

    /* renamed from: n  reason: collision with root package name */
    public String f32494n;
    @a
    @c(alternate = {"Department"}, value = "department")

    /* renamed from: o  reason: collision with root package name */
    public String f32495o;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: p  reason: collision with root package name */
    public String f32496p;
    @a
    @c(alternate = {"EmailAddresses"}, value = "emailAddresses")

    /* renamed from: q  reason: collision with root package name */
    public java.util.List<EmailAddress> f32497q;
    @a
    @c(alternate = {"FileAs"}, value = "fileAs")

    /* renamed from: r  reason: collision with root package name */
    public String f32498r;
    @a
    @c(alternate = {"Generation"}, value = "generation")

    /* renamed from: s  reason: collision with root package name */
    public String f32499s;
    @a
    @c(alternate = {"GivenName"}, value = "givenName")

    /* renamed from: t  reason: collision with root package name */
    public String f32500t;
    @a
    @c(alternate = {"HomeAddress"}, value = "homeAddress")

    /* renamed from: u  reason: collision with root package name */
    public PhysicalAddress f32501u;
    @a
    @c(alternate = {"HomePhones"}, value = "homePhones")

    /* renamed from: v  reason: collision with root package name */
    public java.util.List<String> f32502v;
    @a
    @c(alternate = {"ImAddresses"}, value = "imAddresses")

    /* renamed from: w  reason: collision with root package name */
    public java.util.List<String> f32503w;
    @a
    @c(alternate = {"Initials"}, value = "initials")

    /* renamed from: x  reason: collision with root package name */
    public String f32504x;
    @a
    @c(alternate = {"JobTitle"}, value = "jobTitle")

    /* renamed from: y  reason: collision with root package name */
    public String f32505y;
    @a
    @c(alternate = {"Manager"}, value = "manager")

    /* renamed from: z  reason: collision with root package name */
    public String f32506z;

    @Override // com.microsoft.graph.models.OutlookItem, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("extensions")) {
            this.O = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
        if (kVar.v("multiValueExtendedProperties")) {
            this.P = (MultiValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("multiValueExtendedProperties"), MultiValueLegacyExtendedPropertyCollectionPage.class);
        }
        if (kVar.v("singleValueExtendedProperties")) {
            this.R = (SingleValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("singleValueExtendedProperties"), SingleValueLegacyExtendedPropertyCollectionPage.class);
        }
    }
}
