package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UsedInsight extends Entity {
    @a
    @c(alternate = {"LastUsed"}, value = "lastUsed")

    /* renamed from: d  reason: collision with root package name */
    public UsageDetails f38081d;
    @a
    @c(alternate = {"ResourceReference"}, value = "resourceReference")

    /* renamed from: e  reason: collision with root package name */
    public ResourceReference f38082e;
    @a
    @c(alternate = {"ResourceVisualization"}, value = "resourceVisualization")

    /* renamed from: f  reason: collision with root package name */
    public ResourceVisualization f38083f;
    @a
    @c(alternate = {"Resource"}, value = "resource")

    /* renamed from: g  reason: collision with root package name */
    public Entity f38084g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
