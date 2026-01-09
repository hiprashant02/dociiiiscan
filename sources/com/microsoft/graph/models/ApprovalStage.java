package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ApprovalStage extends Entity {
    @a
    @c(alternate = {"AssignedToMe"}, value = "assignedToMe")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f31405d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f31406e;
    @a
    @c(alternate = {"Justification"}, value = "justification")

    /* renamed from: f  reason: collision with root package name */
    public String f31407f;
    @a
    @c(alternate = {"ReviewedBy"}, value = "reviewedBy")

    /* renamed from: g  reason: collision with root package name */
    public Identity f31408g;
    @a
    @c(alternate = {"ReviewedDateTime"}, value = "reviewedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f31409h;
    @a
    @c(alternate = {"ReviewResult"}, value = "reviewResult")

    /* renamed from: i  reason: collision with root package name */
    public String f31410i;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: j  reason: collision with root package name */
    public String f31411j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
