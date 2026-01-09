package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AuthenticationMethodTargetCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TemporaryAccessPassAuthenticationMethodConfiguration extends AuthenticationMethodConfiguration {
    @a
    @c(alternate = {"DefaultLength"}, value = "defaultLength")

    /* renamed from: f  reason: collision with root package name */
    public Integer f37726f;
    @a
    @c(alternate = {"DefaultLifetimeInMinutes"}, value = "defaultLifetimeInMinutes")

    /* renamed from: g  reason: collision with root package name */
    public Integer f37727g;
    @a
    @c(alternate = {"IsUsableOnce"}, value = "isUsableOnce")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f37728h;
    @a
    @c(alternate = {"MaximumLifetimeInMinutes"}, value = "maximumLifetimeInMinutes")

    /* renamed from: i  reason: collision with root package name */
    public Integer f37729i;
    @a
    @c(alternate = {"MinimumLifetimeInMinutes"}, value = "minimumLifetimeInMinutes")

    /* renamed from: j  reason: collision with root package name */
    public Integer f37730j;
    @a
    @c(alternate = {"IncludeTargets"}, value = "includeTargets")

    /* renamed from: k  reason: collision with root package name */
    public AuthenticationMethodTargetCollectionPage f37731k;

    @Override // com.microsoft.graph.models.AuthenticationMethodConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("includeTargets")) {
            this.f37731k = (AuthenticationMethodTargetCollectionPage) g0Var.b(kVar.s("includeTargets"), AuthenticationMethodTargetCollectionPage.class);
        }
    }
}
