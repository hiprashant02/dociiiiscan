package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxGroup;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrivilegedAccessGroupAssignmentSchedule extends PrivilegedAccessSchedule {
    @a
    @c(alternate = {"AccessId"}, value = "accessId")

    /* renamed from: i  reason: collision with root package name */
    public PrivilegedAccessGroupRelationships f36104i;
    @a
    @c(alternate = {"AssignmentType"}, value = "assignmentType")

    /* renamed from: j  reason: collision with root package name */
    public PrivilegedAccessGroupAssignmentType f36105j;
    @a
    @c(alternate = {"GroupId"}, value = "groupId")

    /* renamed from: k  reason: collision with root package name */
    public String f36106k;
    @a
    @c(alternate = {"MemberType"}, value = "memberType")

    /* renamed from: l  reason: collision with root package name */
    public PrivilegedAccessGroupMemberType f36107l;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: m  reason: collision with root package name */
    public String f36108m;
    @a
    @c(alternate = {"ActivatedUsing"}, value = "activatedUsing")

    /* renamed from: n  reason: collision with root package name */
    public PrivilegedAccessGroupEligibilitySchedule f36109n;
    @a
    @c(alternate = {"Group"}, value = BoxGroup.TYPE)

    /* renamed from: o  reason: collision with root package name */
    public Group f36110o;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: p  reason: collision with root package name */
    public DirectoryObject f36111p;

    @Override // com.microsoft.graph.models.PrivilegedAccessSchedule, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
