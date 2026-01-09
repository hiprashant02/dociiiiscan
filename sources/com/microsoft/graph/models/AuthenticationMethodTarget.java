package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationMethodTarget extends Entity {
    @a
    @c(alternate = {"IsRegistrationRequired"}, value = "isRegistrationRequired")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f31657d;
    @a
    @c(alternate = {"TargetType"}, value = "targetType")

    /* renamed from: e  reason: collision with root package name */
    public AuthenticationMethodTargetType f31658e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
