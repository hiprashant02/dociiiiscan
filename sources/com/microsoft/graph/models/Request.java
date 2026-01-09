package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Request extends Entity {
    @a
    @c(alternate = {"ApprovalId"}, value = "approvalId")

    /* renamed from: d  reason: collision with root package name */
    public String f36408d;
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f36409e;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: f  reason: collision with root package name */
    public IdentitySet f36410f;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f36411g;
    @a
    @c(alternate = {"CustomData"}, value = "customData")

    /* renamed from: h  reason: collision with root package name */
    public String f36412h;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: i  reason: collision with root package name */
    public String f36413i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
