package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OptionalClaims implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35415a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35416b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AccessToken"}, value = "accessToken")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<OptionalClaim> f35417c;
    @a
    @c(alternate = {"IdToken"}, value = "idToken")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<OptionalClaim> f35418d;
    @a
    @c(alternate = {"Saml2Token"}, value = "saml2Token")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<OptionalClaim> f35419e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35416b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
