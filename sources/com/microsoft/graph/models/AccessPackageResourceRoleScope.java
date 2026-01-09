package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageResourceRoleScope extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30905d;
    @a
    @c(alternate = {"Role"}, value = "role")

    /* renamed from: e  reason: collision with root package name */
    public AccessPackageResourceRole f30906e;
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: f  reason: collision with root package name */
    public AccessPackageResourceScope f30907f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
