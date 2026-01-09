package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AuthenticationContextClassReferenceCollectionPage;
import com.microsoft.graph.requests.ConditionalAccessPolicyCollectionPage;
import com.microsoft.graph.requests.ConditionalAccessTemplateCollectionPage;
import com.microsoft.graph.requests.NamedLocationCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessRoot extends Entity {
    @a
    @c(alternate = {"AuthenticationStrength"}, value = "authenticationStrength")

    /* renamed from: d  reason: collision with root package name */
    public AuthenticationStrengthRoot f32437d;
    @a
    @c(alternate = {"AuthenticationContextClassReferences"}, value = "authenticationContextClassReferences")

    /* renamed from: e  reason: collision with root package name */
    public AuthenticationContextClassReferenceCollectionPage f32438e;
    @a
    @c(alternate = {"NamedLocations"}, value = "namedLocations")

    /* renamed from: f  reason: collision with root package name */
    public NamedLocationCollectionPage f32439f;
    @a
    @c(alternate = {"Policies"}, value = "policies")

    /* renamed from: g  reason: collision with root package name */
    public ConditionalAccessPolicyCollectionPage f32440g;
    @a
    @c(alternate = {"Templates"}, value = "templates")

    /* renamed from: h  reason: collision with root package name */
    public ConditionalAccessTemplateCollectionPage f32441h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("authenticationContextClassReferences")) {
            this.f32438e = (AuthenticationContextClassReferenceCollectionPage) g0Var.b(kVar.s("authenticationContextClassReferences"), AuthenticationContextClassReferenceCollectionPage.class);
        }
        if (kVar.v("namedLocations")) {
            this.f32439f = (NamedLocationCollectionPage) g0Var.b(kVar.s("namedLocations"), NamedLocationCollectionPage.class);
        }
        if (kVar.v("policies")) {
            this.f32440g = (ConditionalAccessPolicyCollectionPage) g0Var.b(kVar.s("policies"), ConditionalAccessPolicyCollectionPage.class);
        }
        if (kVar.v("templates")) {
            this.f32441h = (ConditionalAccessTemplateCollectionPage) g0Var.b(kVar.s("templates"), ConditionalAccessTemplateCollectionPage.class);
        }
    }
}
