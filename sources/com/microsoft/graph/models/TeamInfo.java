package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamInfo extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f37558d;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: e  reason: collision with root package name */
    public String f37559e;
    @a
    @c(alternate = {"Team"}, value = "team")

    /* renamed from: f  reason: collision with root package name */
    public Team f37560f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
