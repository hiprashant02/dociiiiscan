package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CallRoute implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32060a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32061b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Final"}, value = "final")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f32062c;
    @a
    @c(alternate = {"Original"}, value = "original")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f32063d;
    @a
    @c(alternate = {"RoutingType"}, value = "routingType")

    /* renamed from: e  reason: collision with root package name */
    public RoutingType f32064e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32061b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
