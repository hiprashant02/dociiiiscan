package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SocialIdentityProvider extends IdentityProviderBase {
    @a
    @c(alternate = {"ClientId"}, value = "clientId")

    /* renamed from: e  reason: collision with root package name */
    public String f37237e;
    @a
    @c(alternate = {"ClientSecret"}, value = "clientSecret")

    /* renamed from: f  reason: collision with root package name */
    public String f37238f;
    @a
    @c(alternate = {"IdentityProviderType"}, value = "identityProviderType")

    /* renamed from: g  reason: collision with root package name */
    public String f37239g;

    @Override // com.microsoft.graph.models.IdentityProviderBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
