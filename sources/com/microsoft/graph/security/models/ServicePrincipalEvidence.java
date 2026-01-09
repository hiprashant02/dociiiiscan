package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServicePrincipalEvidence extends AlertEvidence {
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: j  reason: collision with root package name */
    public String f39923j;
    @a
    @c(alternate = {"AppOwnerTenantId"}, value = "appOwnerTenantId")

    /* renamed from: k  reason: collision with root package name */
    public String f39924k;
    @a
    @c(alternate = {"ServicePrincipalName"}, value = "servicePrincipalName")

    /* renamed from: l  reason: collision with root package name */
    public String f39925l;
    @a
    @c(alternate = {"ServicePrincipalObjectId"}, value = "servicePrincipalObjectId")

    /* renamed from: m  reason: collision with root package name */
    public String f39926m;
    @a
    @c(alternate = {"ServicePrincipalType"}, value = "servicePrincipalType")

    /* renamed from: n  reason: collision with root package name */
    public ServicePrincipalType f39927n;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: o  reason: collision with root package name */
    public String f39928o;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
