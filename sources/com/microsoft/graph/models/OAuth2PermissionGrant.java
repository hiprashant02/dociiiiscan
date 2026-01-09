package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OAuth2PermissionGrant extends Entity {
    @a
    @c(alternate = {"ClientId"}, value = "clientId")

    /* renamed from: d  reason: collision with root package name */
    public String f35194d;
    @a
    @c(alternate = {"ConsentType"}, value = "consentType")

    /* renamed from: e  reason: collision with root package name */
    public String f35195e;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: f  reason: collision with root package name */
    public String f35196f;
    @a
    @c(alternate = {"ResourceId"}, value = "resourceId")

    /* renamed from: g  reason: collision with root package name */
    public String f35197g;
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: h  reason: collision with root package name */
    public String f35198h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
