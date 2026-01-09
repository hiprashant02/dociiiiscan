package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ExternalDomainFederation extends IdentitySource {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: c  reason: collision with root package name */
    public String f33749c;
    @a
    @c(alternate = {"DomainName"}, value = "domainName")

    /* renamed from: d  reason: collision with root package name */
    public String f33750d;
    @a
    @c(alternate = {"IssuerUri"}, value = "issuerUri")

    /* renamed from: e  reason: collision with root package name */
    public String f33751e;

    @Override // com.microsoft.graph.models.IdentitySource, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
