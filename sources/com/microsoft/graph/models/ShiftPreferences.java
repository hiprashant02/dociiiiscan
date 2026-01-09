package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ShiftPreferences extends ChangeTrackedEntity {
    @a
    @c(alternate = {"Availability"}, value = "availability")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<ShiftAvailability> f37101g;

    @Override // com.microsoft.graph.models.ChangeTrackedEntity, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
