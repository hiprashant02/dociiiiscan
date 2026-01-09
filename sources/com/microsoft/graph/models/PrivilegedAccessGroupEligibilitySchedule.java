package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxGroup;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrivilegedAccessGroupEligibilitySchedule extends PrivilegedAccessSchedule {
    @a
    @c(alternate = {"AccessId"}, value = "accessId")

    /* renamed from: i  reason: collision with root package name */
    public PrivilegedAccessGroupRelationships f36129i;
    @a
    @c(alternate = {"GroupId"}, value = "groupId")

    /* renamed from: j  reason: collision with root package name */
    public String f36130j;
    @a
    @c(alternate = {"MemberType"}, value = "memberType")

    /* renamed from: k  reason: collision with root package name */
    public PrivilegedAccessGroupMemberType f36131k;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: l  reason: collision with root package name */
    public String f36132l;
    @a
    @c(alternate = {"Group"}, value = BoxGroup.TYPE)

    /* renamed from: m  reason: collision with root package name */
    public Group f36133m;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: n  reason: collision with root package name */
    public DirectoryObject f36134n;

    @Override // com.microsoft.graph.models.PrivilegedAccessSchedule, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
