package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxGroup;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrivilegedAccessGroupEligibilityScheduleInstance extends PrivilegedAccessScheduleInstance {
    @a
    @c(alternate = {"AccessId"}, value = "accessId")

    /* renamed from: f  reason: collision with root package name */
    public PrivilegedAccessGroupRelationships f36135f;
    @a
    @c(alternate = {"EligibilityScheduleId"}, value = "eligibilityScheduleId")

    /* renamed from: g  reason: collision with root package name */
    public String f36136g;
    @a
    @c(alternate = {"GroupId"}, value = "groupId")

    /* renamed from: h  reason: collision with root package name */
    public String f36137h;
    @a
    @c(alternate = {"MemberType"}, value = "memberType")

    /* renamed from: i  reason: collision with root package name */
    public PrivilegedAccessGroupMemberType f36138i;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: j  reason: collision with root package name */
    public String f36139j;
    @a
    @c(alternate = {"Group"}, value = BoxGroup.TYPE)

    /* renamed from: k  reason: collision with root package name */
    public Group f36140k;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: l  reason: collision with root package name */
    public DirectoryObject f36141l;

    @Override // com.microsoft.graph.models.PrivilegedAccessScheduleInstance, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
