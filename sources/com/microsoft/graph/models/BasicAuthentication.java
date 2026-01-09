package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BasicAuthentication extends ApiAuthenticationConfigurationBase {
    @a
    @c(alternate = {"Password"}, value = "password")

    /* renamed from: c  reason: collision with root package name */
    public String f31757c;
    @a
    @c(alternate = {"Username"}, value = "username")

    /* renamed from: d  reason: collision with root package name */
    public String f31758d;

    @Override // com.microsoft.graph.models.ApiAuthenticationConfigurationBase, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
