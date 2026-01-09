package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DelegatedAdminAccessAssignment extends Entity {
    @a
    @c(alternate = {"AccessContainer"}, value = "accessContainer")

    /* renamed from: d  reason: collision with root package name */
    public DelegatedAdminAccessContainer f32749d;
    @a
    @c(alternate = {"AccessDetails"}, value = "accessDetails")

    /* renamed from: e  reason: collision with root package name */
    public DelegatedAdminAccessDetails f32750e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f32751f;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f32752g;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: h  reason: collision with root package name */
    public DelegatedAdminAccessAssignmentStatus f32753h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
