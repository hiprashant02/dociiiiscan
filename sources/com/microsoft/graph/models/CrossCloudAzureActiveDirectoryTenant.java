package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CrossCloudAzureActiveDirectoryTenant extends IdentitySource {
    @a
    @c(alternate = {"CloudInstance"}, value = "cloudInstance")

    /* renamed from: c  reason: collision with root package name */
    public String f32603c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f32604d;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: e  reason: collision with root package name */
    public String f32605e;

    @Override // com.microsoft.graph.models.IdentitySource, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
