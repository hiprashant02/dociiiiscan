package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CrossTenantAccessPolicyB2BSetting implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32609a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32610b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Applications"}, value = "applications")

    /* renamed from: c  reason: collision with root package name */
    public CrossTenantAccessPolicyTargetConfiguration f32611c;
    @a
    @c(alternate = {"UsersAndGroups"}, value = "usersAndGroups")

    /* renamed from: d  reason: collision with root package name */
    public CrossTenantAccessPolicyTargetConfiguration f32612d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32610b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
