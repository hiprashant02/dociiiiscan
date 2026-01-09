package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DelegatedAdminCustomerCollectionPage;
import com.microsoft.graph.requests.DelegatedAdminRelationshipCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TenantRelationship implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37741a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37742b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DelegatedAdminCustomers"}, value = "delegatedAdminCustomers")

    /* renamed from: c  reason: collision with root package name */
    public DelegatedAdminCustomerCollectionPage f37743c;
    @a
    @c(alternate = {"DelegatedAdminRelationships"}, value = "delegatedAdminRelationships")

    /* renamed from: d  reason: collision with root package name */
    public DelegatedAdminRelationshipCollectionPage f37744d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37742b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("delegatedAdminCustomers")) {
            this.f37743c = (DelegatedAdminCustomerCollectionPage) g0Var.b(kVar.s("delegatedAdminCustomers"), DelegatedAdminCustomerCollectionPage.class);
        }
        if (kVar.v("delegatedAdminRelationships")) {
            this.f37744d = (DelegatedAdminRelationshipCollectionPage) g0Var.b(kVar.s("delegatedAdminRelationships"), DelegatedAdminRelationshipCollectionPage.class);
        }
    }
}
