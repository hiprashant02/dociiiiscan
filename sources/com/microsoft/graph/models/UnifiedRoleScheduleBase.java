package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleScheduleBase extends Entity {
    @a
    @c(alternate = {"AppScopeId"}, value = "appScopeId")

    /* renamed from: d  reason: collision with root package name */
    public String f38029d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f38030e;
    @a
    @c(alternate = {"CreatedUsing"}, value = "createdUsing")

    /* renamed from: f  reason: collision with root package name */
    public String f38031f;
    @a
    @c(alternate = {"DirectoryScopeId"}, value = "directoryScopeId")

    /* renamed from: g  reason: collision with root package name */
    public String f38032g;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f38033h;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: i  reason: collision with root package name */
    public String f38034i;
    @a
    @c(alternate = {"RoleDefinitionId"}, value = "roleDefinitionId")

    /* renamed from: j  reason: collision with root package name */
    public String f38035j;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: k  reason: collision with root package name */
    public String f38036k;
    @a
    @c(alternate = {"AppScope"}, value = "appScope")

    /* renamed from: l  reason: collision with root package name */
    public AppScope f38037l;
    @a
    @c(alternate = {"DirectoryScope"}, value = "directoryScope")

    /* renamed from: m  reason: collision with root package name */
    public DirectoryObject f38038m;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: n  reason: collision with root package name */
    public DirectoryObject f38039n;
    @a
    @c(alternate = {"RoleDefinition"}, value = "roleDefinition")

    /* renamed from: o  reason: collision with root package name */
    public UnifiedRoleDefinition f38040o;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
