package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleAssignmentScheduleInstance extends UnifiedRoleScheduleInstanceBase {
    @a
    @c(alternate = {"AssignmentType"}, value = "assignmentType")

    /* renamed from: l  reason: collision with root package name */
    public String f37938l;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f37939m;
    @a
    @c(alternate = {"MemberType"}, value = "memberType")

    /* renamed from: n  reason: collision with root package name */
    public String f37940n;
    @a
    @c(alternate = {"RoleAssignmentOriginId"}, value = "roleAssignmentOriginId")

    /* renamed from: o  reason: collision with root package name */
    public String f37941o;
    @a
    @c(alternate = {"RoleAssignmentScheduleId"}, value = "roleAssignmentScheduleId")

    /* renamed from: p  reason: collision with root package name */
    public String f37942p;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: q  reason: collision with root package name */
    public OffsetDateTime f37943q;
    @a
    @c(alternate = {"ActivatedUsing"}, value = "activatedUsing")

    /* renamed from: r  reason: collision with root package name */
    public UnifiedRoleEligibilityScheduleInstance f37944r;

    @Override // com.microsoft.graph.models.UnifiedRoleScheduleInstanceBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
