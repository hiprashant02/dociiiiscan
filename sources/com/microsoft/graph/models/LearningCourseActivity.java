package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LearningCourseActivity extends Entity {
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f34437d;
    @a
    @c(alternate = {"CompletionPercentage"}, value = "completionPercentage")

    /* renamed from: e  reason: collision with root package name */
    public Integer f34438e;
    @a
    @c(alternate = {"ExternalcourseActivityId"}, value = "externalcourseActivityId")

    /* renamed from: f  reason: collision with root package name */
    public String f34439f;
    @a
    @c(alternate = {"LearnerUserId"}, value = "learnerUserId")

    /* renamed from: g  reason: collision with root package name */
    public String f34440g;
    @a
    @c(alternate = {"LearningContentId"}, value = "learningContentId")

    /* renamed from: h  reason: collision with root package name */
    public String f34441h;
    @a
    @c(alternate = {"LearningProviderId"}, value = "learningProviderId")

    /* renamed from: i  reason: collision with root package name */
    public String f34442i;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: j  reason: collision with root package name */
    public CourseStatus f34443j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
