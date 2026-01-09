package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DataPolicyOperation extends Entity {
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32710d;
    @a
    @c(alternate = {"Progress"}, value = "progress")

    /* renamed from: e  reason: collision with root package name */
    public Double f32711e;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: f  reason: collision with root package name */
    public DataPolicyOperationStatus f32712f;
    @a
    @c(alternate = {"StorageLocation"}, value = "storageLocation")

    /* renamed from: g  reason: collision with root package name */
    public String f32713g;
    @a
    @c(alternate = {"SubmittedDateTime"}, value = "submittedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f32714h;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: i  reason: collision with root package name */
    public String f32715i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
