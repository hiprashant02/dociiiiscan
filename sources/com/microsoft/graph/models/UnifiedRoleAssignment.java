package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleAssignment extends Entity {
    @a
    @c(alternate = {"AppScopeId"}, value = "appScopeId")

    /* renamed from: d  reason: collision with root package name */
    public String f37925d;
    @a
    @c(alternate = {"Condition"}, value = "condition")

    /* renamed from: e  reason: collision with root package name */
    public String f37926e;
    @a
    @c(alternate = {"DirectoryScopeId"}, value = "directoryScopeId")

    /* renamed from: f  reason: collision with root package name */
    public String f37927f;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: g  reason: collision with root package name */
    public String f37928g;
    @a
    @c(alternate = {"RoleDefinitionId"}, value = "roleDefinitionId")

    /* renamed from: h  reason: collision with root package name */
    public String f37929h;
    @a
    @c(alternate = {"AppScope"}, value = "appScope")

    /* renamed from: i  reason: collision with root package name */
    public AppScope f37930i;
    @a
    @c(alternate = {"DirectoryScope"}, value = "directoryScope")

    /* renamed from: j  reason: collision with root package name */
    public DirectoryObject f37931j;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: k  reason: collision with root package name */
    public DirectoryObject f37932k;
    @a
    @c(alternate = {"RoleDefinition"}, value = "roleDefinition")

    /* renamed from: l  reason: collision with root package name */
    public UnifiedRoleDefinition f37933l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
