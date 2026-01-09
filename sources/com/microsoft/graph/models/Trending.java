package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Trending extends Entity {
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f37901d;
    @a
    @c(alternate = {"ResourceReference"}, value = "resourceReference")

    /* renamed from: e  reason: collision with root package name */
    public ResourceReference f37902e;
    @a
    @c(alternate = {"ResourceVisualization"}, value = "resourceVisualization")

    /* renamed from: f  reason: collision with root package name */
    public ResourceVisualization f37903f;
    @a
    @c(alternate = {"Weight"}, value = "weight")

    /* renamed from: g  reason: collision with root package name */
    public Double f37904g;
    @a
    @c(alternate = {"Resource"}, value = "resource")

    /* renamed from: h  reason: collision with root package name */
    public Entity f37905h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
