package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AudioRoutingGroup extends Entity {
    @a
    @c(alternate = {"Receivers"}, value = "receivers")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f31589d;
    @a
    @c(alternate = {"RoutingMode"}, value = "routingMode")

    /* renamed from: e  reason: collision with root package name */
    public RoutingMode f31590e;
    @a
    @c(alternate = {"Sources"}, value = "sources")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f31591f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
