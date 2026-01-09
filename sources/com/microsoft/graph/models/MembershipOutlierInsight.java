package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MembershipOutlierInsight extends GovernanceInsight {
    @a
    @c(alternate = {"ContainerId"}, value = "containerId")

    /* renamed from: e  reason: collision with root package name */
    public String f34952e;
    @a
    @c(alternate = {"MemberId"}, value = "memberId")

    /* renamed from: f  reason: collision with root package name */
    public String f34953f;
    @a
    @c(alternate = {"OutlierContainerType"}, value = "outlierContainerType")

    /* renamed from: g  reason: collision with root package name */
    public OutlierContainerType f34954g;
    @a
    @c(alternate = {"OutlierMemberType"}, value = "outlierMemberType")

    /* renamed from: h  reason: collision with root package name */
    public OutlierMemberType f34955h;
    @a
    @c(alternate = {"Container"}, value = "container")

    /* renamed from: i  reason: collision with root package name */
    public DirectoryObject f34956i;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: j  reason: collision with root package name */
    public User f34957j;
    @a
    @c(alternate = {"Member"}, value = "member")

    /* renamed from: k  reason: collision with root package name */
    public DirectoryObject f34958k;

    @Override // com.microsoft.graph.models.GovernanceInsight, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
