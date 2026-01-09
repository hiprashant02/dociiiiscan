package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TenantAppManagementPolicy extends PolicyBase {
    @a
    @c(alternate = {"ApplicationRestrictions"}, value = "applicationRestrictions")

    /* renamed from: g  reason: collision with root package name */
    public AppManagementConfiguration f37732g;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f37733h;
    @a
    @c(alternate = {"ServicePrincipalRestrictions"}, value = "servicePrincipalRestrictions")

    /* renamed from: i  reason: collision with root package name */
    public AppManagementConfiguration f37734i;

    @Override // com.microsoft.graph.models.PolicyBase, com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
