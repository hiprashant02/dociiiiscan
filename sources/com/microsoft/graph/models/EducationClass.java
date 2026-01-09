package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxGroup;
import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.EducationAssignmentCollectionPage;
import com.microsoft.graph.requests.EducationCategoryCollectionPage;
import com.microsoft.graph.requests.EducationSchoolCollectionPage;
import com.microsoft.graph.requests.EducationUserCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationClass extends Entity {
    @a
    @c(alternate = {"ClassCode"}, value = "classCode")

    /* renamed from: d  reason: collision with root package name */
    public String f33445d;
    @a
    @c(alternate = {"Course"}, value = "course")

    /* renamed from: e  reason: collision with root package name */
    public EducationCourse f33446e;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: f  reason: collision with root package name */
    public IdentitySet f33447f;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: g  reason: collision with root package name */
    public String f33448g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f33449h;
    @a
    @c(alternate = {"ExternalId"}, value = "externalId")

    /* renamed from: i  reason: collision with root package name */
    public String f33450i;
    @a
    @c(alternate = {"ExternalName"}, value = "externalName")

    /* renamed from: j  reason: collision with root package name */
    public String f33451j;
    @a
    @c(alternate = {"ExternalSource"}, value = "externalSource")

    /* renamed from: k  reason: collision with root package name */
    public EducationExternalSource f33452k;
    @a
    @c(alternate = {"ExternalSourceDetail"}, value = "externalSourceDetail")

    /* renamed from: l  reason: collision with root package name */
    public String f33453l;
    @a
    @c(alternate = {"Grade"}, value = "grade")

    /* renamed from: m  reason: collision with root package name */
    public String f33454m;
    @a
    @c(alternate = {"MailNickname"}, value = "mailNickname")

    /* renamed from: n  reason: collision with root package name */
    public String f33455n;
    @a
    @c(alternate = {"Term"}, value = "term")

    /* renamed from: o  reason: collision with root package name */
    public EducationTerm f33456o;
    @a
    @c(alternate = {"AssignmentCategories"}, value = "assignmentCategories")

    /* renamed from: p  reason: collision with root package name */
    public EducationCategoryCollectionPage f33457p;
    @a
    @c(alternate = {"AssignmentDefaults"}, value = "assignmentDefaults")

    /* renamed from: q  reason: collision with root package name */
    public EducationAssignmentDefaults f33458q;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: r  reason: collision with root package name */
    public EducationAssignmentCollectionPage f33459r;
    @a
    @c(alternate = {"AssignmentSettings"}, value = "assignmentSettings")

    /* renamed from: s  reason: collision with root package name */
    public EducationAssignmentSettings f33460s;
    @a
    @c(alternate = {"Group"}, value = BoxGroup.TYPE)

    /* renamed from: t  reason: collision with root package name */
    public Group f33461t;

    /* renamed from: u  reason: collision with root package name */
    public EducationUserCollectionPage f33462u;

    /* renamed from: v  reason: collision with root package name */
    public EducationSchoolCollectionPage f33463v;

    /* renamed from: w  reason: collision with root package name */
    public EducationUserCollectionPage f33464w;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("assignmentCategories")) {
            this.f33457p = (EducationCategoryCollectionPage) g0Var.b(kVar.s("assignmentCategories"), EducationCategoryCollectionPage.class);
        }
        if (kVar.v("assignments")) {
            this.f33459r = (EducationAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), EducationAssignmentCollectionPage.class);
        }
        if (kVar.v("members")) {
            this.f33462u = (EducationUserCollectionPage) g0Var.b(kVar.s("members"), EducationUserCollectionPage.class);
        }
        if (kVar.v("schools")) {
            this.f33463v = (EducationSchoolCollectionPage) g0Var.b(kVar.s("schools"), EducationSchoolCollectionPage.class);
        }
        if (kVar.v("teachers")) {
            this.f33464w = (EducationUserCollectionPage) g0Var.b(kVar.s("teachers"), EducationUserCollectionPage.class);
        }
    }
}
