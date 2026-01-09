package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DelegatedPermissionClassification extends Entity {
    @a
    @c(alternate = {"Classification"}, value = "classification")

    /* renamed from: d  reason: collision with root package name */
    public PermissionClassificationType f32792d;
    @a
    @c(alternate = {"PermissionId"}, value = "permissionId")

    /* renamed from: e  reason: collision with root package name */
    public String f32793e;
    @a
    @c(alternate = {"PermissionName"}, value = "permissionName")

    /* renamed from: f  reason: collision with root package name */
    public String f32794f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
