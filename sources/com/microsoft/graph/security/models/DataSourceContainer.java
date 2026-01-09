package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DataSourceContainer extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f39486d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f39487e;
    @a
    @c(alternate = {"HoldStatus"}, value = "holdStatus")

    /* renamed from: f  reason: collision with root package name */
    public DataSourceHoldStatus f39488f;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f39489g;
    @a
    @c(alternate = {"ReleasedDateTime"}, value = "releasedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f39490h;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: i  reason: collision with root package name */
    public DataSourceContainerStatus f39491i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
