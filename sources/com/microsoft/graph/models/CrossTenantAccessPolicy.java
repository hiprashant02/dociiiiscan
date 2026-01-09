package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.CrossTenantAccessPolicyConfigurationPartnerCollectionPage;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CrossTenantAccessPolicy extends PolicyBase {
    @a
    @c(alternate = {"AllowedCloudEndpoints"}, value = "allowedCloudEndpoints")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<String> f32606g;
    @a
    @c(alternate = {AuthenticationConstants.Broker.ACCOUNT_DEFAULT_NAME}, value = "default")

    /* renamed from: h  reason: collision with root package name */
    public CrossTenantAccessPolicyConfigurationDefault f32607h;
    @a
    @c(alternate = {"Partners"}, value = "partners")

    /* renamed from: i  reason: collision with root package name */
    public CrossTenantAccessPolicyConfigurationPartnerCollectionPage f32608i;

    @Override // com.microsoft.graph.models.PolicyBase, com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("partners")) {
            this.f32608i = (CrossTenantAccessPolicyConfigurationPartnerCollectionPage) g0Var.b(kVar.s("partners"), CrossTenantAccessPolicyConfigurationPartnerCollectionPage.class);
        }
    }
}
