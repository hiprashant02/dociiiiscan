package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxGroup;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrivilegedAccessGroupAssignmentScheduleInstance extends PrivilegedAccessScheduleInstance {
    @a
    @c(alternate = {"AccessId"}, value = "accessId")

    /* renamed from: f  reason: collision with root package name */
    public PrivilegedAccessGroupRelationships f36112f;
    @a
    @c(alternate = {"AssignmentScheduleId"}, value = "assignmentScheduleId")

    /* renamed from: g  reason: collision with root package name */
    public String f36113g;
    @a
    @c(alternate = {"AssignmentType"}, value = "assignmentType")

    /* renamed from: h  reason: collision with root package name */
    public PrivilegedAccessGroupAssignmentType f36114h;
    @a
    @c(alternate = {"GroupId"}, value = "groupId")

    /* renamed from: i  reason: collision with root package name */
    public String f36115i;
    @a
    @c(alternate = {"MemberType"}, value = "memberType")

    /* renamed from: j  reason: collision with root package name */
    public PrivilegedAccessGroupMemberType f36116j;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: k  reason: collision with root package name */
    public String f36117k;
    @a
    @c(alternate = {"ActivatedUsing"}, value = "activatedUsing")

    /* renamed from: l  reason: collision with root package name */
    public PrivilegedAccessGroupEligibilityScheduleInstance f36118l;
    @a
    @c(alternate = {"Group"}, value = BoxGroup.TYPE)

    /* renamed from: m  reason: collision with root package name */
    public Group f36119m;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: n  reason: collision with root package name */
    public DirectoryObject f36120n;

    @Override // com.microsoft.graph.models.PrivilegedAccessScheduleInstance, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
