package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamsAsyncOperation extends Entity {
    @a
    @c(alternate = {"AttemptsCount"}, value = "attemptsCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f37629d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f37630e;
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: f  reason: collision with root package name */
    public OperationError f37631f;
    @a
    @c(alternate = {"LastActionDateTime"}, value = "lastActionDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f37632g;
    @a
    @c(alternate = {"OperationType"}, value = "operationType")

    /* renamed from: h  reason: collision with root package name */
    public TeamsAsyncOperationType f37633h;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: i  reason: collision with root package name */
    public TeamsAsyncOperationStatus f37634i;
    @a
    @c(alternate = {"TargetResourceId"}, value = "targetResourceId")

    /* renamed from: j  reason: collision with root package name */
    public String f37635j;
    @a
    @c(alternate = {"TargetResourceLocation"}, value = "targetResourceLocation")

    /* renamed from: k  reason: collision with root package name */
    public String f37636k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
