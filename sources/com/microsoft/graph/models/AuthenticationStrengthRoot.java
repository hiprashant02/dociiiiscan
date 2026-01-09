package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AuthenticationMethodModeDetailCollectionPage;
import com.microsoft.graph.requests.AuthenticationStrengthPolicyCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationStrengthRoot extends Entity {
    @a
    @c(alternate = {"Combinations"}, value = "combinations")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<EnumSet<AuthenticationMethodModes>> f31687d;
    @a
    @c(alternate = {"AuthenticationMethodModes"}, value = "authenticationMethodModes")

    /* renamed from: e  reason: collision with root package name */
    public AuthenticationMethodModeDetailCollectionPage f31688e;
    @a
    @c(alternate = {"Policies"}, value = "policies")

    /* renamed from: f  reason: collision with root package name */
    public AuthenticationStrengthPolicyCollectionPage f31689f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("authenticationMethodModes")) {
            this.f31688e = (AuthenticationMethodModeDetailCollectionPage) g0Var.b(kVar.s("authenticationMethodModes"), AuthenticationMethodModeDetailCollectionPage.class);
        }
        if (kVar.v("policies")) {
            this.f31689f = (AuthenticationStrengthPolicyCollectionPage) g0Var.b(kVar.s("policies"), AuthenticationStrengthPolicyCollectionPage.class);
        }
    }
}
