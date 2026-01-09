package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleManagementPolicyAssignment extends Entity {
    @a
    @c(alternate = {"PolicyId"}, value = "policyId")

    /* renamed from: d  reason: collision with root package name */
    public String f38001d;
    @a
    @c(alternate = {"RoleDefinitionId"}, value = "roleDefinitionId")

    /* renamed from: e  reason: collision with root package name */
    public String f38002e;
    @a
    @c(alternate = {"ScopeId"}, value = "scopeId")

    /* renamed from: f  reason: collision with root package name */
    public String f38003f;
    @a
    @c(alternate = {"ScopeType"}, value = "scopeType")

    /* renamed from: g  reason: collision with root package name */
    public String f38004g;
    @a
    @c(alternate = {"Policy"}, value = "policy")

    /* renamed from: h  reason: collision with root package name */
    public UnifiedRoleManagementPolicy f38005h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
