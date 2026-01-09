package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ResellerDelegatedAdminRelationship extends DelegatedAdminRelationship {
    @a
    @c(alternate = {"IndirectProviderTenantId"}, value = "indirectProviderTenantId")

    /* renamed from: q  reason: collision with root package name */
    public String f36428q;
    @a
    @c(alternate = {"IsPartnerConsentPending"}, value = "isPartnerConsentPending")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f36429r;

    @Override // com.microsoft.graph.models.DelegatedAdminRelationship, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
