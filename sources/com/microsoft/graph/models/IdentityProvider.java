package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
@Deprecated
/* loaded from: classes4.dex */
public class IdentityProvider extends Entity {
    @a
    @c(alternate = {"ClientId"}, value = "clientId")

    /* renamed from: d  reason: collision with root package name */
    public String f33981d;
    @a
    @c(alternate = {"ClientSecret"}, value = "clientSecret")

    /* renamed from: e  reason: collision with root package name */
    public String f33982e;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: f  reason: collision with root package name */
    public String f33983f;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: g  reason: collision with root package name */
    public String f33984g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
