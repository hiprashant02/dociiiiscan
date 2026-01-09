package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SharedInsight extends Entity {
    @a
    @c(alternate = {"LastShared"}, value = "lastShared")

    /* renamed from: d  reason: collision with root package name */
    public SharingDetail f37001d;
    @a
    @c(alternate = {"ResourceReference"}, value = "resourceReference")

    /* renamed from: e  reason: collision with root package name */
    public ResourceReference f37002e;
    @a
    @c(alternate = {"ResourceVisualization"}, value = "resourceVisualization")

    /* renamed from: f  reason: collision with root package name */
    public ResourceVisualization f37003f;
    @a
    @c(alternate = {"SharingHistory"}, value = "sharingHistory")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<SharingDetail> f37004g;
    @a
    @c(alternate = {"LastSharedMethod"}, value = "lastSharedMethod")

    /* renamed from: h  reason: collision with root package name */
    public Entity f37005h;
    @a
    @c(alternate = {"Resource"}, value = "resource")

    /* renamed from: i  reason: collision with root package name */
    public Entity f37006i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
