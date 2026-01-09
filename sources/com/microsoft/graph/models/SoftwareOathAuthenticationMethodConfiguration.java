package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AuthenticationMethodTargetCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SoftwareOathAuthenticationMethodConfiguration extends AuthenticationMethodConfiguration {
    @a
    @c(alternate = {"IncludeTargets"}, value = "includeTargets")

    /* renamed from: f  reason: collision with root package name */
    public AuthenticationMethodTargetCollectionPage f37243f;

    @Override // com.microsoft.graph.models.AuthenticationMethodConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("includeTargets")) {
            this.f37243f = (AuthenticationMethodTargetCollectionPage) g0Var.b(kVar.s("includeTargets"), AuthenticationMethodTargetCollectionPage.class);
        }
    }
}
