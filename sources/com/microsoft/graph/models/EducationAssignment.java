package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.EducationAssignmentResourceCollectionPage;
import com.microsoft.graph.requests.EducationCategoryCollectionPage;
import com.microsoft.graph.requests.EducationSubmissionCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationAssignment extends Entity {
    @a
    @c(alternate = {"GradingCategory"}, value = "gradingCategory")
    public EducationGradingCategory A;
    @a
    @c(alternate = {"Resources"}, value = "resources")
    public EducationAssignmentResourceCollectionPage B;
    @a
    @c(alternate = {"Rubric"}, value = "rubric")
    public EducationRubric C;
    @a
    @c(alternate = {"Submissions"}, value = "submissions")
    public EducationSubmissionCollectionPage D;
    @a
    @c(alternate = {"AddedStudentAction"}, value = "addedStudentAction")

    /* renamed from: d  reason: collision with root package name */
    public EducationAddedStudentAction f33402d;
    @a
    @c(alternate = {"AddToCalendarAction"}, value = "addToCalendarAction")

    /* renamed from: e  reason: collision with root package name */
    public EducationAddToCalendarOptions f33403e;
    @a
    @c(alternate = {"AllowLateSubmissions"}, value = "allowLateSubmissions")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f33404f;
    @a
    @c(alternate = {"AllowStudentsToAddResourcesToSubmission"}, value = "allowStudentsToAddResourcesToSubmission")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f33405g;
    @a
    @c(alternate = {"AssignDateTime"}, value = "assignDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f33406h;
    @a
    @c(alternate = {"AssignedDateTime"}, value = "assignedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f33407i;
    @a
    @c(alternate = {"AssignTo"}, value = "assignTo")

    /* renamed from: j  reason: collision with root package name */
    public EducationAssignmentRecipient f33408j;
    @a
    @c(alternate = {"ClassId"}, value = "classId")

    /* renamed from: k  reason: collision with root package name */
    public String f33409k;
    @a
    @c(alternate = {"CloseDateTime"}, value = "closeDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f33410l;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: m  reason: collision with root package name */
    public IdentitySet f33411m;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f33412n;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: o  reason: collision with root package name */
    public String f33413o;
    @a
    @c(alternate = {"DueDateTime"}, value = "dueDateTime")

    /* renamed from: p  reason: collision with root package name */
    public OffsetDateTime f33414p;
    @a
    @c(alternate = {"FeedbackResourcesFolderUrl"}, value = "feedbackResourcesFolderUrl")

    /* renamed from: q  reason: collision with root package name */
    public String f33415q;
    @a
    @c(alternate = {"Grading"}, value = "grading")

    /* renamed from: r  reason: collision with root package name */
    public EducationAssignmentGradeType f33416r;
    @a
    @c(alternate = {"Instructions"}, value = "instructions")

    /* renamed from: s  reason: collision with root package name */
    public EducationItemBody f33417s;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: t  reason: collision with root package name */
    public IdentitySet f33418t;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: u  reason: collision with root package name */
    public OffsetDateTime f33419u;
    @a
    @c(alternate = {"NotificationChannelUrl"}, value = "notificationChannelUrl")

    /* renamed from: v  reason: collision with root package name */
    public String f33420v;
    @a
    @c(alternate = {"ResourcesFolderUrl"}, value = "resourcesFolderUrl")

    /* renamed from: w  reason: collision with root package name */
    public String f33421w;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: x  reason: collision with root package name */
    public EducationAssignmentStatus f33422x;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: y  reason: collision with root package name */
    public String f33423y;
    @a
    @c(alternate = {"Categories"}, value = "categories")

    /* renamed from: z  reason: collision with root package name */
    public EducationCategoryCollectionPage f33424z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("categories")) {
            this.f33424z = (EducationCategoryCollectionPage) g0Var.b(kVar.s("categories"), EducationCategoryCollectionPage.class);
        }
        if (kVar.v("resources")) {
            this.B = (EducationAssignmentResourceCollectionPage) g0Var.b(kVar.s("resources"), EducationAssignmentResourceCollectionPage.class);
        }
        if (kVar.v("submissions")) {
            this.D = (EducationSubmissionCollectionPage) g0Var.b(kVar.s("submissions"), EducationSubmissionCollectionPage.class);
        }
    }
}
