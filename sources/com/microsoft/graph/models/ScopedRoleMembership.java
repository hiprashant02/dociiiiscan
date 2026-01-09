package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ScopedRoleMembership extends Entity {
    @a
    @c(alternate = {"AdministrativeUnitId"}, value = "administrativeUnitId")

    /* renamed from: d  reason: collision with root package name */
    public String f36683d;
    @a
    @c(alternate = {"RoleId"}, value = "roleId")

    /* renamed from: e  reason: collision with root package name */
    public String f36684e;
    @a
    @c(alternate = {"RoleMemberInfo"}, value = "roleMemberInfo")

    /* renamed from: f  reason: collision with root package name */
    public Identity f36685f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
