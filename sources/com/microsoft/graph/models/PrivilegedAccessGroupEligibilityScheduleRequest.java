package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxGroup;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrivilegedAccessGroupEligibilityScheduleRequest extends PrivilegedAccessScheduleRequest {
    @a
    @c(alternate = {"AccessId"}, value = "accessId")

    /* renamed from: o  reason: collision with root package name */
    public PrivilegedAccessGroupRelationships f36142o;
    @a
    @c(alternate = {"GroupId"}, value = "groupId")

    /* renamed from: p  reason: collision with root package name */
    public String f36143p;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: q  reason: collision with root package name */
    public String f36144q;
    @a
    @c(alternate = {"TargetScheduleId"}, value = "targetScheduleId")

    /* renamed from: r  reason: collision with root package name */
    public String f36145r;
    @a
    @c(alternate = {"Group"}, value = BoxGroup.TYPE)

    /* renamed from: s  reason: collision with root package name */
    public Group f36146s;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: t  reason: collision with root package name */
    public DirectoryObject f36147t;
    @a
    @c(alternate = {"TargetSchedule"}, value = "targetSchedule")

    /* renamed from: u  reason: collision with root package name */
    public PrivilegedAccessGroupEligibilitySchedule f36148u;

    @Override // com.microsoft.graph.models.PrivilegedAccessScheduleRequest, com.microsoft.graph.models.Request, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
