package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.TodoTaskListCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Todo extends Entity {
    @a
    @c(alternate = {"Lists"}, value = "lists")

    /* renamed from: d  reason: collision with root package name */
    public TodoTaskListCollectionPage f37836d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("lists")) {
            this.f37836d = (TodoTaskListCollectionPage) g0Var.b(kVar.s("lists"), TodoTaskListCollectionPage.class);
        }
    }
}
