package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DelegatedAdminServiceManagementDetailCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DelegatedAdminCustomer extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f32761d;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: e  reason: collision with root package name */
    public String f32762e;
    @a
    @c(alternate = {"ServiceManagementDetails"}, value = "serviceManagementDetails")

    /* renamed from: f  reason: collision with root package name */
    public DelegatedAdminServiceManagementDetailCollectionPage f32763f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("serviceManagementDetails")) {
            this.f32763f = (DelegatedAdminServiceManagementDetailCollectionPage) g0Var.b(kVar.s("serviceManagementDetails"), DelegatedAdminServiceManagementDetailCollectionPage.class);
        }
    }
}
