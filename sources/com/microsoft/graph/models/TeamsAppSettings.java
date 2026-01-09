package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamsAppSettings extends Entity {
    @a
    @c(alternate = {"AllowUserRequestsForAppAccess"}, value = "allowUserRequestsForAppAccess")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f37624d;
    @a
    @c(alternate = {"IsUserPersonalScopeResourceSpecificConsentEnabled"}, value = "isUserPersonalScopeResourceSpecificConsentEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f37625e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
