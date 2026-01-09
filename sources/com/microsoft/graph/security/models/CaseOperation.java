package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.models.IdentitySet;
import com.microsoft.graph.models.ResultInfo;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CaseOperation extends Entity {
    @a
    @c(alternate = {"Action"}, value = "action")

    /* renamed from: d  reason: collision with root package name */
    public CaseAction f39450d;
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39451e;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: f  reason: collision with root package name */
    public IdentitySet f39452f;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f39453g;
    @a
    @c(alternate = {"PercentProgress"}, value = "percentProgress")

    /* renamed from: h  reason: collision with root package name */
    public Integer f39454h;
    @a
    @c(alternate = {"ResultInfo"}, value = "resultInfo")

    /* renamed from: i  reason: collision with root package name */
    public ResultInfo f39455i;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: j  reason: collision with root package name */
    public CaseOperationStatus f39456j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
