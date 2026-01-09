package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IdentityUserFlowAttributeAssignment extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f34000d;
    @a
    @c(alternate = {"IsOptional"}, value = "isOptional")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f34001e;
    @a
    @c(alternate = {"RequiresVerification"}, value = "requiresVerification")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f34002f;
    @a
    @c(alternate = {"UserAttributeValues"}, value = "userAttributeValues")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<UserAttributeValuesItem> f34003g;
    @a
    @c(alternate = {"UserInputType"}, value = "userInputType")

    /* renamed from: h  reason: collision with root package name */
    public IdentityUserFlowAttributeInputType f34004h;
    @a
    @c(alternate = {"UserAttribute"}, value = "userAttribute")

    /* renamed from: i  reason: collision with root package name */
    public IdentityUserFlowAttribute f34005i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
