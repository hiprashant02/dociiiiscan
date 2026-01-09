package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ProvisionedIdentity extends Identity {
    @a
    @c(alternate = {"Details"}, value = "details")

    /* renamed from: e  reason: collision with root package name */
    public DetailsInfo f36190e;
    @a
    @c(alternate = {"IdentityType"}, value = "identityType")

    /* renamed from: f  reason: collision with root package name */
    public String f36191f;

    @Override // com.microsoft.graph.models.Identity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
