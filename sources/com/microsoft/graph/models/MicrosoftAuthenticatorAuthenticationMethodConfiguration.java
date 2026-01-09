package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.MicrosoftAuthenticatorAuthenticationMethodTargetCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MicrosoftAuthenticatorAuthenticationMethodConfiguration extends AuthenticationMethodConfiguration {
    @a
    @c(alternate = {"FeatureSettings"}, value = "featureSettings")

    /* renamed from: f  reason: collision with root package name */
    public MicrosoftAuthenticatorFeatureSettings f35049f;
    @a
    @c(alternate = {"IsSoftwareOathEnabled"}, value = "isSoftwareOathEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f35050g;
    @a
    @c(alternate = {"IncludeTargets"}, value = "includeTargets")

    /* renamed from: h  reason: collision with root package name */
    public MicrosoftAuthenticatorAuthenticationMethodTargetCollectionPage f35051h;

    @Override // com.microsoft.graph.models.AuthenticationMethodConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("includeTargets")) {
            this.f35051h = (MicrosoftAuthenticatorAuthenticationMethodTargetCollectionPage) g0Var.b(kVar.s("includeTargets"), MicrosoftAuthenticatorAuthenticationMethodTargetCollectionPage.class);
        }
    }
}
