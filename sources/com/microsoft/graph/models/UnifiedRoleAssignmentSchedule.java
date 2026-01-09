package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleAssignmentSchedule extends UnifiedRoleScheduleBase {
    @a
    @c(alternate = {"AssignmentType"}, value = "assignmentType")

    /* renamed from: p  reason: collision with root package name */
    public String f37934p;
    @a
    @c(alternate = {"MemberType"}, value = "memberType")

    /* renamed from: q  reason: collision with root package name */
    public String f37935q;
    @a
    @c(alternate = {"ScheduleInfo"}, value = "scheduleInfo")

    /* renamed from: r  reason: collision with root package name */
    public RequestSchedule f37936r;
    @a
    @c(alternate = {"ActivatedUsing"}, value = "activatedUsing")

    /* renamed from: s  reason: collision with root package name */
    public UnifiedRoleEligibilitySchedule f37937s;

    @Override // com.microsoft.graph.models.UnifiedRoleScheduleBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
