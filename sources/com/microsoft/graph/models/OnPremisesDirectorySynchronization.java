package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OnPremisesDirectorySynchronization extends Entity {
    @a
    @c(alternate = {"Configuration"}, value = "configuration")

    /* renamed from: d  reason: collision with root package name */
    public OnPremisesDirectorySynchronizationConfiguration f35262d;
    @a
    @c(alternate = {"Features"}, value = "features")

    /* renamed from: e  reason: collision with root package name */
    public OnPremisesDirectorySynchronizationFeature f35263e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
