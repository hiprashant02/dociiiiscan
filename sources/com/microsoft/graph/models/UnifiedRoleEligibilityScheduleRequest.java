package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleEligibilityScheduleRequest extends Request {
    @a
    @c(alternate = {"Action"}, value = "action")

    /* renamed from: j  reason: collision with root package name */
    public UnifiedRoleScheduleRequestActions f37976j;
    @a
    @c(alternate = {"AppScopeId"}, value = "appScopeId")

    /* renamed from: k  reason: collision with root package name */
    public String f37977k;
    @a
    @c(alternate = {"DirectoryScopeId"}, value = "directoryScopeId")

    /* renamed from: l  reason: collision with root package name */
    public String f37978l;
    @a
    @c(alternate = {"IsValidationOnly"}, value = "isValidationOnly")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f37979m;
    @a
    @c(alternate = {"Justification"}, value = "justification")

    /* renamed from: n  reason: collision with root package name */
    public String f37980n;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: o  reason: collision with root package name */
    public String f37981o;
    @a
    @c(alternate = {"RoleDefinitionId"}, value = "roleDefinitionId")

    /* renamed from: p  reason: collision with root package name */
    public String f37982p;
    @a
    @c(alternate = {"ScheduleInfo"}, value = "scheduleInfo")

    /* renamed from: q  reason: collision with root package name */
    public RequestSchedule f37983q;
    @a
    @c(alternate = {"TargetScheduleId"}, value = "targetScheduleId")

    /* renamed from: r  reason: collision with root package name */
    public String f37984r;
    @a
    @c(alternate = {"TicketInfo"}, value = "ticketInfo")

    /* renamed from: s  reason: collision with root package name */
    public TicketInfo f37985s;
    @a
    @c(alternate = {"AppScope"}, value = "appScope")

    /* renamed from: t  reason: collision with root package name */
    public AppScope f37986t;
    @a
    @c(alternate = {"DirectoryScope"}, value = "directoryScope")

    /* renamed from: u  reason: collision with root package name */
    public DirectoryObject f37987u;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: v  reason: collision with root package name */
    public DirectoryObject f37988v;
    @a
    @c(alternate = {"RoleDefinition"}, value = "roleDefinition")

    /* renamed from: w  reason: collision with root package name */
    public UnifiedRoleDefinition f37989w;
    @a
    @c(alternate = {"TargetSchedule"}, value = "targetSchedule")

    /* renamed from: x  reason: collision with root package name */
    public UnifiedRoleEligibilitySchedule f37990x;

    @Override // com.microsoft.graph.models.Request, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
