package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CommsOperation extends Entity {
    @a
    @c(alternate = {"ClientContext"}, value = "clientContext")

    /* renamed from: d  reason: collision with root package name */
    public String f32333d;
    @a
    @c(alternate = {"ResultInfo"}, value = "resultInfo")

    /* renamed from: e  reason: collision with root package name */
    public ResultInfo f32334e;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: f  reason: collision with root package name */
    public OperationStatus f32335f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
