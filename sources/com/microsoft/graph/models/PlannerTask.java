package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerTask extends Entity {
    @a
    @c(alternate = {"Details"}, value = "details")
    public PlannerTaskDetails A;
    @a
    @c(alternate = {"ProgressTaskBoardFormat"}, value = "progressTaskBoardFormat")
    public PlannerProgressTaskBoardTaskFormat B;
    @a
    @c(alternate = {"ActiveChecklistItemCount"}, value = "activeChecklistItemCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f35806d;
    @a
    @c(alternate = {"AppliedCategories"}, value = "appliedCategories")

    /* renamed from: e  reason: collision with root package name */
    public PlannerAppliedCategories f35807e;
    @a
    @c(alternate = {"AssigneePriority"}, value = "assigneePriority")

    /* renamed from: f  reason: collision with root package name */
    public String f35808f;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: g  reason: collision with root package name */
    public PlannerAssignments f35809g;
    @a
    @c(alternate = {"BucketId"}, value = "bucketId")

    /* renamed from: h  reason: collision with root package name */
    public String f35810h;
    @a
    @c(alternate = {"ChecklistItemCount"}, value = "checklistItemCount")

    /* renamed from: i  reason: collision with root package name */
    public Integer f35811i;
    @a
    @c(alternate = {"CompletedBy"}, value = "completedBy")

    /* renamed from: j  reason: collision with root package name */
    public IdentitySet f35812j;
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f35813k;
    @a
    @c(alternate = {"ConversationThreadId"}, value = "conversationThreadId")

    /* renamed from: l  reason: collision with root package name */
    public String f35814l;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: m  reason: collision with root package name */
    public IdentitySet f35815m;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f35816n;
    @a
    @c(alternate = {"DueDateTime"}, value = "dueDateTime")

    /* renamed from: o  reason: collision with root package name */
    public OffsetDateTime f35817o;
    @a
    @c(alternate = {"HasDescription"}, value = "hasDescription")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f35818p;
    @a
    @c(alternate = {"OrderHint"}, value = "orderHint")

    /* renamed from: q  reason: collision with root package name */
    public String f35819q;
    @a
    @c(alternate = {"PercentComplete"}, value = "percentComplete")

    /* renamed from: r  reason: collision with root package name */
    public Integer f35820r;
    @a
    @c(alternate = {"PlanId"}, value = "planId")

    /* renamed from: s  reason: collision with root package name */
    public String f35821s;
    @a
    @c(alternate = {"PreviewType"}, value = "previewType")

    /* renamed from: t  reason: collision with root package name */
    public PlannerPreviewType f35822t;
    @a
    @c(alternate = {"Priority"}, value = "priority")

    /* renamed from: u  reason: collision with root package name */
    public Integer f35823u;
    @a
    @c(alternate = {"ReferenceCount"}, value = "referenceCount")

    /* renamed from: v  reason: collision with root package name */
    public Integer f35824v;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: w  reason: collision with root package name */
    public OffsetDateTime f35825w;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: x  reason: collision with root package name */
    public String f35826x;
    @a
    @c(alternate = {"AssignedToTaskBoardFormat"}, value = "assignedToTaskBoardFormat")

    /* renamed from: y  reason: collision with root package name */
    public PlannerAssignedToTaskBoardTaskFormat f35827y;
    @a
    @c(alternate = {"BucketTaskBoardFormat"}, value = "bucketTaskBoardFormat")

    /* renamed from: z  reason: collision with root package name */
    public PlannerBucketTaskBoardTaskFormat f35828z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
