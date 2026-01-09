package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LearningAssignment extends LearningCourseActivity {
    @a
    @c(alternate = {"AssignedDateTime"}, value = "assignedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f34414k;
    @a
    @c(alternate = {"AssignerUserId"}, value = "assignerUserId")

    /* renamed from: l  reason: collision with root package name */
    public String f34415l;
    @a
    @c(alternate = {"AssignmentType"}, value = "assignmentType")

    /* renamed from: m  reason: collision with root package name */
    public AssignmentType f34416m;
    @a
    @c(alternate = {"DueDateTime"}, value = "dueDateTime")

    /* renamed from: n  reason: collision with root package name */
    public DateTimeTimeZone f34417n;
    @a
    @c(alternate = {"Notes"}, value = "notes")

    /* renamed from: o  reason: collision with root package name */
    public ItemBody f34418o;

    @Override // com.microsoft.graph.models.LearningCourseActivity, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
