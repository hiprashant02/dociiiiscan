package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TenantInformation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37735a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37736b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DefaultDomainName"}, value = "defaultDomainName")

    /* renamed from: c  reason: collision with root package name */
    public String f37737c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f37738d;
    @a
    @c(alternate = {"FederationBrandName"}, value = "federationBrandName")

    /* renamed from: e  reason: collision with root package name */
    public String f37739e;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: f  reason: collision with root package name */
    public String f37740f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37736b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
