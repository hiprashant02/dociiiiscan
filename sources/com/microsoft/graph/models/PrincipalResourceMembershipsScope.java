package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrincipalResourceMembershipsScope extends AccessReviewScope {
    @a
    @c(alternate = {"PrincipalScopes"}, value = "principalScopes")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<AccessReviewScope> f35884c;
    @a
    @c(alternate = {"ResourceScopes"}, value = "resourceScopes")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<AccessReviewScope> f35885d;

    @Override // com.microsoft.graph.models.AccessReviewScope, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
