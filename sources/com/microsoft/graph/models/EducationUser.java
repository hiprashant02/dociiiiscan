package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.requests.EducationAssignmentCollectionPage;
import com.microsoft.graph.requests.EducationClassCollectionPage;
import com.microsoft.graph.requests.EducationRubricCollectionPage;
import com.microsoft.graph.requests.EducationSchoolCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationUser extends Entity {
    @a
    @c(alternate = {"RefreshTokensValidFromDateTime"}, value = "refreshTokensValidFromDateTime")
    public OffsetDateTime A;
    @a
    @c(alternate = {"ResidenceAddress"}, value = "residenceAddress")
    public PhysicalAddress B;
    @a
    @c(alternate = {"ShowInAddressList"}, value = "showInAddressList")
    public Boolean C;
    @a
    @c(alternate = {"Student"}, value = "student")
    public EducationStudent D;
    @a
    @c(alternate = {"Surname"}, value = "surname")
    public String E;
    @a
    @c(alternate = {"Teacher"}, value = "teacher")
    public EducationTeacher F;
    @a
    @c(alternate = {"UsageLocation"}, value = "usageLocation")
    public String G;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")
    public String H;
    @a
    @c(alternate = {"UserType"}, value = "userType")
    public String I;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")
    public EducationAssignmentCollectionPage J;
    @a
    @c(alternate = {"Rubrics"}, value = "rubrics")
    public EducationRubricCollectionPage K;
    public EducationClassCollectionPage L;
    public EducationSchoolCollectionPage M;
    public EducationClassCollectionPage N;
    @a
    @c(alternate = {"User"}, value = BoxUser.TYPE)
    public User O;
    @a
    @c(alternate = {"RelatedContacts"}, value = "relatedContacts")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<RelatedContact> f33586d;
    @a
    @c(alternate = {"AccountEnabled"}, value = "accountEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f33587e;
    @a
    @c(alternate = {"AssignedLicenses"}, value = "assignedLicenses")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AssignedLicense> f33588f;
    @a
    @c(alternate = {"AssignedPlans"}, value = "assignedPlans")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<AssignedPlan> f33589g;
    @a
    @c(alternate = {"BusinessPhones"}, value = "businessPhones")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<String> f33590h;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: i  reason: collision with root package name */
    public IdentitySet f33591i;
    @a
    @c(alternate = {"Department"}, value = "department")

    /* renamed from: j  reason: collision with root package name */
    public String f33592j;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: k  reason: collision with root package name */
    public String f33593k;
    @a
    @c(alternate = {"ExternalSource"}, value = "externalSource")

    /* renamed from: l  reason: collision with root package name */
    public EducationExternalSource f33594l;
    @a
    @c(alternate = {"ExternalSourceDetail"}, value = "externalSourceDetail")

    /* renamed from: m  reason: collision with root package name */
    public String f33595m;
    @a
    @c(alternate = {"GivenName"}, value = "givenName")

    /* renamed from: n  reason: collision with root package name */
    public String f33596n;
    @a
    @c(alternate = {"Mail"}, value = "mail")

    /* renamed from: o  reason: collision with root package name */
    public String f33597o;
    @a
    @c(alternate = {"MailingAddress"}, value = "mailingAddress")

    /* renamed from: p  reason: collision with root package name */
    public PhysicalAddress f33598p;
    @a
    @c(alternate = {"MailNickname"}, value = "mailNickname")

    /* renamed from: q  reason: collision with root package name */
    public String f33599q;
    @a
    @c(alternate = {"MiddleName"}, value = "middleName")

    /* renamed from: r  reason: collision with root package name */
    public String f33600r;
    @a
    @c(alternate = {"MobilePhone"}, value = "mobilePhone")

    /* renamed from: s  reason: collision with root package name */
    public String f33601s;
    @a
    @c(alternate = {"OfficeLocation"}, value = "officeLocation")

    /* renamed from: t  reason: collision with root package name */
    public String f33602t;
    @a
    @c(alternate = {"OnPremisesInfo"}, value = "onPremisesInfo")

    /* renamed from: u  reason: collision with root package name */
    public EducationOnPremisesInfo f33603u;
    @a
    @c(alternate = {"PasswordPolicies"}, value = "passwordPolicies")

    /* renamed from: v  reason: collision with root package name */
    public String f33604v;
    @a
    @c(alternate = {"PasswordProfile"}, value = "passwordProfile")

    /* renamed from: w  reason: collision with root package name */
    public PasswordProfile f33605w;
    @a
    @c(alternate = {"PreferredLanguage"}, value = "preferredLanguage")

    /* renamed from: x  reason: collision with root package name */
    public String f33606x;
    @a
    @c(alternate = {"PrimaryRole"}, value = "primaryRole")

    /* renamed from: y  reason: collision with root package name */
    public EducationUserRole f33607y;
    @a
    @c(alternate = {"ProvisionedPlans"}, value = "provisionedPlans")

    /* renamed from: z  reason: collision with root package name */
    public java.util.List<ProvisionedPlan> f33608z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("assignments")) {
            this.J = (EducationAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), EducationAssignmentCollectionPage.class);
        }
        if (kVar.v("rubrics")) {
            this.K = (EducationRubricCollectionPage) g0Var.b(kVar.s("rubrics"), EducationRubricCollectionPage.class);
        }
        if (kVar.v("classes")) {
            this.L = (EducationClassCollectionPage) g0Var.b(kVar.s("classes"), EducationClassCollectionPage.class);
        }
        if (kVar.v("schools")) {
            this.M = (EducationSchoolCollectionPage) g0Var.b(kVar.s("schools"), EducationSchoolCollectionPage.class);
        }
        if (kVar.v("taughtClasses")) {
            this.N = (EducationClassCollectionPage) g0Var.b(kVar.s("taughtClasses"), EducationClassCollectionPage.class);
        }
    }
}
