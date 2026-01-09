package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationMethodConfiguration extends Entity {
    @a
    @c(alternate = {"ExcludeTargets"}, value = "excludeTargets")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<ExcludeTarget> f31648d;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: e  reason: collision with root package name */
    public AuthenticationMethodState f31649e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
