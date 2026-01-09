package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PrintTaskCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrintTaskDefinition extends Entity {
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: d  reason: collision with root package name */
    public AppIdentity f35971d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f35972e;
    @a
    @c(alternate = {"Tasks"}, value = "tasks")

    /* renamed from: f  reason: collision with root package name */
    public PrintTaskCollectionPage f35973f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("tasks")) {
            this.f35973f = (PrintTaskCollectionPage) g0Var.b(kVar.s("tasks"), PrintTaskCollectionPage.class);
        }
    }
}
