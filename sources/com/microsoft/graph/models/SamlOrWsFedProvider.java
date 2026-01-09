package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SamlOrWsFedProvider extends IdentityProviderBase {
    @a
    @c(alternate = {"IssuerUri"}, value = "issuerUri")

    /* renamed from: e  reason: collision with root package name */
    public String f36620e;
    @a
    @c(alternate = {"MetadataExchangeUri"}, value = "metadataExchangeUri")

    /* renamed from: f  reason: collision with root package name */
    public String f36621f;
    @a
    @c(alternate = {"PassiveSignInUri"}, value = "passiveSignInUri")

    /* renamed from: g  reason: collision with root package name */
    public String f36622g;
    @a
    @c(alternate = {"PreferredAuthenticationProtocol"}, value = "preferredAuthenticationProtocol")

    /* renamed from: h  reason: collision with root package name */
    public AuthenticationProtocol f36623h;
    @a
    @c(alternate = {"SigningCertificate"}, value = "signingCertificate")

    /* renamed from: i  reason: collision with root package name */
    public String f36624i;

    @Override // com.microsoft.graph.models.IdentityProviderBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
