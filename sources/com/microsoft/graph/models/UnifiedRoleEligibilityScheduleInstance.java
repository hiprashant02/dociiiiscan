package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleEligibilityScheduleInstance extends UnifiedRoleScheduleInstanceBase {
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f37972l;
    @a
    @c(alternate = {"MemberType"}, value = "memberType")

    /* renamed from: m  reason: collision with root package name */
    public String f37973m;
    @a
    @c(alternate = {"RoleEligibilityScheduleId"}, value = "roleEligibilityScheduleId")

    /* renamed from: n  reason: collision with root package name */
    public String f37974n;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: o  reason: collision with root package name */
    public OffsetDateTime f37975o;

    @Override // com.microsoft.graph.models.UnifiedRoleScheduleInstanceBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
