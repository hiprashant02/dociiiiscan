package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FilterOperatorSchema extends Entity {
    @a
    @c(alternate = {"Arity"}, value = "arity")

    /* renamed from: d  reason: collision with root package name */
    public ScopeOperatorType f33840d;
    @a
    @c(alternate = {"MultivaluedComparisonType"}, value = "multivaluedComparisonType")

    /* renamed from: e  reason: collision with root package name */
    public ScopeOperatorMultiValuedComparisonType f33841e;
    @a
    @c(alternate = {"SupportedAttributeTypes"}, value = "supportedAttributeTypes")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AttributeType> f33842f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
