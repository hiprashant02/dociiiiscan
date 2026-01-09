package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IdentityApiConnector extends Entity {
    @a
    @c(alternate = {"AuthenticationConfiguration"}, value = "authenticationConfiguration")

    /* renamed from: d  reason: collision with root package name */
    public ApiAuthenticationConfigurationBase f33959d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f33960e;
    @a
    @c(alternate = {"TargetUrl"}, value = "targetUrl")

    /* renamed from: f  reason: collision with root package name */
    public String f33961f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
