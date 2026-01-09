package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuditEvent extends Entity {
    @a
    @c(alternate = {"Activity"}, value = "activity")

    /* renamed from: d  reason: collision with root package name */
    public String f31606d;
    @a
    @c(alternate = {"ActivityDateTime"}, value = "activityDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f31607e;
    @a
    @c(alternate = {"ActivityOperationType"}, value = "activityOperationType")

    /* renamed from: f  reason: collision with root package name */
    public String f31608f;
    @a
    @c(alternate = {"ActivityResult"}, value = "activityResult")

    /* renamed from: g  reason: collision with root package name */
    public String f31609g;
    @a
    @c(alternate = {"ActivityType"}, value = "activityType")

    /* renamed from: h  reason: collision with root package name */
    public String f31610h;
    @a
    @c(alternate = {"Actor"}, value = "actor")

    /* renamed from: i  reason: collision with root package name */
    public AuditActor f31611i;
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: j  reason: collision with root package name */
    public String f31612j;
    @a
    @c(alternate = {"ComponentName"}, value = "componentName")

    /* renamed from: k  reason: collision with root package name */
    public String f31613k;
    @a
    @c(alternate = {"CorrelationId"}, value = "correlationId")

    /* renamed from: l  reason: collision with root package name */
    public UUID f31614l;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: m  reason: collision with root package name */
    public String f31615m;
    @a
    @c(alternate = {"Resources"}, value = "resources")

    /* renamed from: n  reason: collision with root package name */
    public java.util.List<AuditResource> f31616n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
