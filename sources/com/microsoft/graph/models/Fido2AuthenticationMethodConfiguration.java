package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AuthenticationMethodTargetCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Fido2AuthenticationMethodConfiguration extends AuthenticationMethodConfiguration {
    @a
    @c(alternate = {"IsAttestationEnforced"}, value = "isAttestationEnforced")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f33779f;
    @a
    @c(alternate = {"IsSelfServiceRegistrationAllowed"}, value = "isSelfServiceRegistrationAllowed")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f33780g;
    @a
    @c(alternate = {"KeyRestrictions"}, value = "keyRestrictions")

    /* renamed from: h  reason: collision with root package name */
    public Fido2KeyRestrictions f33781h;
    @a
    @c(alternate = {"IncludeTargets"}, value = "includeTargets")

    /* renamed from: i  reason: collision with root package name */
    public AuthenticationMethodTargetCollectionPage f33782i;

    @Override // com.microsoft.graph.models.AuthenticationMethodConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("includeTargets")) {
            this.f33782i = (AuthenticationMethodTargetCollectionPage) g0Var.b(kVar.s("includeTargets"), AuthenticationMethodTargetCollectionPage.class);
        }
    }
}
