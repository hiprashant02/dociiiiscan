package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookOperation extends Entity {
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: d  reason: collision with root package name */
    public WorkbookOperationError f39204d;
    @a
    @c(alternate = {"ResourceLocation"}, value = "resourceLocation")

    /* renamed from: e  reason: collision with root package name */
    public String f39205e;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: f  reason: collision with root package name */
    public WorkbookOperationStatus f39206f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
