package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.models.IdentitySet;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DataSource extends Entity {
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f39482d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39483e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f39484f;
    @a
    @c(alternate = {"HoldStatus"}, value = "holdStatus")

    /* renamed from: g  reason: collision with root package name */
    public DataSourceHoldStatus f39485g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
