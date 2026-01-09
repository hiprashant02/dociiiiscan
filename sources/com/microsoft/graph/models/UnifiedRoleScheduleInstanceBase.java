package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleScheduleInstanceBase extends Entity {
    @a
    @c(alternate = {"AppScopeId"}, value = "appScopeId")

    /* renamed from: d  reason: collision with root package name */
    public String f38041d;
    @a
    @c(alternate = {"DirectoryScopeId"}, value = "directoryScopeId")

    /* renamed from: e  reason: collision with root package name */
    public String f38042e;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: f  reason: collision with root package name */
    public String f38043f;
    @a
    @c(alternate = {"RoleDefinitionId"}, value = "roleDefinitionId")

    /* renamed from: g  reason: collision with root package name */
    public String f38044g;
    @a
    @c(alternate = {"AppScope"}, value = "appScope")

    /* renamed from: h  reason: collision with root package name */
    public AppScope f38045h;
    @a
    @c(alternate = {"DirectoryScope"}, value = "directoryScope")

    /* renamed from: i  reason: collision with root package name */
    public DirectoryObject f38046i;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: j  reason: collision with root package name */
    public DirectoryObject f38047j;
    @a
    @c(alternate = {"RoleDefinition"}, value = "roleDefinition")

    /* renamed from: k  reason: collision with root package name */
    public UnifiedRoleDefinition f38048k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
