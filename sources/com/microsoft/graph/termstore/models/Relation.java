package com.microsoft.graph.termstore.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Relation extends Entity {
    @a
    @c(alternate = {"Relationship"}, value = "relationship")

    /* renamed from: d  reason: collision with root package name */
    public RelationType f40125d;
    @a
    @c(alternate = {"FromTerm"}, value = "fromTerm")

    /* renamed from: e  reason: collision with root package name */
    public Term f40126e;
    @a
    @c(alternate = {"Set"}, value = "set")

    /* renamed from: f  reason: collision with root package name */
    public Set f40127f;
    @a
    @c(alternate = {"ToTerm"}, value = "toTerm")

    /* renamed from: g  reason: collision with root package name */
    public Term f40128g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
