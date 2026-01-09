package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Schema extends Entity {
    @a
    @c(alternate = {"BaseType"}, value = "baseType")

    /* renamed from: d  reason: collision with root package name */
    public String f30538d;
    @a
    @c(alternate = {"Properties"}, value = "properties")

    /* renamed from: e  reason: collision with root package name */
    public List<Property> f30539e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
