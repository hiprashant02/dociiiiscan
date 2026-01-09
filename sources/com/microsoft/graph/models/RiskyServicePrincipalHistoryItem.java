package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RiskyServicePrincipalHistoryItem extends RiskyServicePrincipal {
    @a
    @c(alternate = {"Activity"}, value = "activity")

    /* renamed from: n  reason: collision with root package name */
    public RiskServicePrincipalActivity f36547n;
    @a
    @c(alternate = {"InitiatedBy"}, value = "initiatedBy")

    /* renamed from: o  reason: collision with root package name */
    public String f36548o;

    @Override // com.microsoft.graph.models.RiskyServicePrincipal, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
