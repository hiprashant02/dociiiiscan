package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CrossTenantIdentitySyncPolicyPartner implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32644a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32645b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: c  reason: collision with root package name */
    public String f32646c;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: d  reason: collision with root package name */
    public String f32647d;
    @a
    @c(alternate = {"UserSyncInbound"}, value = "userSyncInbound")

    /* renamed from: e  reason: collision with root package name */
    public CrossTenantUserSyncInbound f32648e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32645b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
