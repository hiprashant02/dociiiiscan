package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleAssignmentScheduleRequest extends Request {
    @a
    @c(alternate = {"Action"}, value = "action")

    /* renamed from: j  reason: collision with root package name */
    public UnifiedRoleScheduleRequestActions f37945j;
    @a
    @c(alternate = {"AppScopeId"}, value = "appScopeId")

    /* renamed from: k  reason: collision with root package name */
    public String f37946k;
    @a
    @c(alternate = {"DirectoryScopeId"}, value = "directoryScopeId")

    /* renamed from: l  reason: collision with root package name */
    public String f37947l;
    @a
    @c(alternate = {"IsValidationOnly"}, value = "isValidationOnly")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f37948m;
    @a
    @c(alternate = {"Justification"}, value = "justification")

    /* renamed from: n  reason: collision with root package name */
    public String f37949n;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: o  reason: collision with root package name */
    public String f37950o;
    @a
    @c(alternate = {"RoleDefinitionId"}, value = "roleDefinitionId")

    /* renamed from: p  reason: collision with root package name */
    public String f37951p;
    @a
    @c(alternate = {"ScheduleInfo"}, value = "scheduleInfo")

    /* renamed from: q  reason: collision with root package name */
    public RequestSchedule f37952q;
    @a
    @c(alternate = {"TargetScheduleId"}, value = "targetScheduleId")

    /* renamed from: r  reason: collision with root package name */
    public String f37953r;
    @a
    @c(alternate = {"TicketInfo"}, value = "ticketInfo")

    /* renamed from: s  reason: collision with root package name */
    public TicketInfo f37954s;
    @a
    @c(alternate = {"ActivatedUsing"}, value = "activatedUsing")

    /* renamed from: t  reason: collision with root package name */
    public UnifiedRoleEligibilitySchedule f37955t;
    @a
    @c(alternate = {"AppScope"}, value = "appScope")

    /* renamed from: u  reason: collision with root package name */
    public AppScope f37956u;
    @a
    @c(alternate = {"DirectoryScope"}, value = "directoryScope")

    /* renamed from: v  reason: collision with root package name */
    public DirectoryObject f37957v;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: w  reason: collision with root package name */
    public DirectoryObject f37958w;
    @a
    @c(alternate = {"RoleDefinition"}, value = "roleDefinition")

    /* renamed from: x  reason: collision with root package name */
    public UnifiedRoleDefinition f37959x;
    @a
    @c(alternate = {"TargetSchedule"}, value = "targetSchedule")

    /* renamed from: y  reason: collision with root package name */
    public UnifiedRoleAssignmentSchedule f37960y;

    @Override // com.microsoft.graph.models.Request, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
