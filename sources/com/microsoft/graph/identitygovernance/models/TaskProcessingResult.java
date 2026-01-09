package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.models.User;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TaskProcessingResult extends Entity {
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30632d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f30633e;
    @a
    @c(alternate = {"FailureReason"}, value = "failureReason")

    /* renamed from: f  reason: collision with root package name */
    public String f30634f;
    @a
    @c(alternate = {"ProcessingStatus"}, value = "processingStatus")

    /* renamed from: g  reason: collision with root package name */
    public LifecycleWorkflowProcessingStatus f30635g;
    @a
    @c(alternate = {"StartedDateTime"}, value = "startedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f30636h;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: i  reason: collision with root package name */
    public User f30637i;
    @a
    @c(alternate = {"Task"}, value = "task")

    /* renamed from: j  reason: collision with root package name */
    public Task f30638j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
