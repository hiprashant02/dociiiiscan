package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class InternalDomainFederation extends SamlOrWsFedProvider {
    @a
    @c(alternate = {"ActiveSignInUri"}, value = "activeSignInUri")

    /* renamed from: j  reason: collision with root package name */
    public String f34085j;
    @a
    @c(alternate = {"FederatedIdpMfaBehavior"}, value = "federatedIdpMfaBehavior")

    /* renamed from: k  reason: collision with root package name */
    public FederatedIdpMfaBehavior f34086k;
    @a
    @c(alternate = {"IsSignedAuthenticationRequestRequired"}, value = "isSignedAuthenticationRequestRequired")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f34087l;
    @a
    @c(alternate = {"NextSigningCertificate"}, value = "nextSigningCertificate")

    /* renamed from: m  reason: collision with root package name */
    public String f34088m;
    @a
    @c(alternate = {"PromptLoginBehavior"}, value = "promptLoginBehavior")

    /* renamed from: n  reason: collision with root package name */
    public PromptLoginBehavior f34089n;
    @a
    @c(alternate = {"SigningCertificateUpdateStatus"}, value = "signingCertificateUpdateStatus")

    /* renamed from: o  reason: collision with root package name */
    public SigningCertificateUpdateStatus f34090o;
    @a
    @c(alternate = {"SignOutUri"}, value = "signOutUri")

    /* renamed from: p  reason: collision with root package name */
    public String f34091p;

    @Override // com.microsoft.graph.models.SamlOrWsFedProvider, com.microsoft.graph.models.IdentityProviderBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
