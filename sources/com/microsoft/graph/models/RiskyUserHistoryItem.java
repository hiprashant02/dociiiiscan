package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RiskyUserHistoryItem extends RiskyUser {
    @a
    @c(alternate = {"Activity"}, value = "activity")

    /* renamed from: m  reason: collision with root package name */
    public RiskUserActivity f36558m;
    @a
    @c(alternate = {"InitiatedBy"}, value = "initiatedBy")

    /* renamed from: n  reason: collision with root package name */
    public String f36559n;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: o  reason: collision with root package name */
    public String f36560o;

    @Override // com.microsoft.graph.models.RiskyUser, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
