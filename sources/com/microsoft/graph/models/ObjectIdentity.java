package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfiguration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ObjectIdentity implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35214a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35215b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Issuer"}, value = OpenIdProviderConfiguration.SerializedNames.ISSUER)

    /* renamed from: c  reason: collision with root package name */
    public String f35216c;
    @a
    @c(alternate = {"IssuerAssignedId"}, value = "issuerAssignedId")

    /* renamed from: d  reason: collision with root package name */
    public String f35217d;
    @a
    @c(alternate = {"SignInType"}, value = "signInType")

    /* renamed from: e  reason: collision with root package name */
    public String f35218e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35215b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
