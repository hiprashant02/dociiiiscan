package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AuthenticationMethodTargetCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class X509CertificateAuthenticationMethodConfiguration extends AuthenticationMethodConfiguration {
    @a
    @c(alternate = {"AuthenticationModeConfiguration"}, value = "authenticationModeConfiguration")

    /* renamed from: f  reason: collision with root package name */
    public X509CertificateAuthenticationModeConfiguration f39343f;
    @a
    @c(alternate = {"CertificateUserBindings"}, value = "certificateUserBindings")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<X509CertificateUserBinding> f39344g;
    @a
    @c(alternate = {"IncludeTargets"}, value = "includeTargets")

    /* renamed from: h  reason: collision with root package name */
    public AuthenticationMethodTargetCollectionPage f39345h;

    @Override // com.microsoft.graph.models.AuthenticationMethodConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("includeTargets")) {
            this.f39345h = (AuthenticationMethodTargetCollectionPage) g0Var.b(kVar.s("includeTargets"), AuthenticationMethodTargetCollectionPage.class);
        }
    }
}
