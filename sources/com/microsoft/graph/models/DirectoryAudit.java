package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DirectoryAudit extends Entity {
    @a
    @c(alternate = {"ActivityDateTime"}, value = "activityDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f33255d;
    @a
    @c(alternate = {"ActivityDisplayName"}, value = "activityDisplayName")

    /* renamed from: e  reason: collision with root package name */
    public String f33256e;
    @a
    @c(alternate = {"AdditionalDetails"}, value = "additionalDetails")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<KeyValue> f33257f;
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: g  reason: collision with root package name */
    public String f33258g;
    @a
    @c(alternate = {"CorrelationId"}, value = "correlationId")

    /* renamed from: h  reason: collision with root package name */
    public String f33259h;
    @a
    @c(alternate = {"InitiatedBy"}, value = "initiatedBy")

    /* renamed from: i  reason: collision with root package name */
    public AuditActivityInitiator f33260i;
    @a
    @c(alternate = {"LoggedByService"}, value = "loggedByService")

    /* renamed from: j  reason: collision with root package name */
    public String f33261j;
    @a
    @c(alternate = {"OperationType"}, value = "operationType")

    /* renamed from: k  reason: collision with root package name */
    public String f33262k;
    @a
    @c(alternate = {"Result"}, value = "result")

    /* renamed from: l  reason: collision with root package name */
    public OperationResult f33263l;
    @a
    @c(alternate = {"ResultReason"}, value = "resultReason")

    /* renamed from: m  reason: collision with root package name */
    public String f33264m;
    @a
    @c(alternate = {"TargetResources"}, value = "targetResources")

    /* renamed from: n  reason: collision with root package name */
    public java.util.List<TargetResource> f33265n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
