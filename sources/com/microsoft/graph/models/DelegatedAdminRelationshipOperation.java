package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DelegatedAdminRelationshipOperation extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32781d;
    @a
    @c(alternate = {"Data"}, value = "data")

    /* renamed from: e  reason: collision with root package name */
    public String f32782e;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f32783f;
    @a
    @c(alternate = {"OperationType"}, value = "operationType")

    /* renamed from: g  reason: collision with root package name */
    public DelegatedAdminRelationshipOperationType f32784g;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: h  reason: collision with root package name */
    public LongRunningOperationStatus f32785h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
