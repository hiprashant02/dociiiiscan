package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationCombinationConfiguration extends Entity {
    @a
    @c(alternate = {"AppliesToCombinations"}, value = "appliesToCombinations")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<EnumSet<AuthenticationMethodModes>> f31641d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
