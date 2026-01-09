package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ExtensionCollectionPage;
import com.microsoft.graph.requests.TodoTaskCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TodoTaskList extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f37857d;
    @a
    @c(alternate = {"IsOwner"}, value = "isOwner")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f37858e;
    @a
    @c(alternate = {"IsShared"}, value = "isShared")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f37859f;
    @a
    @c(alternate = {"WellknownListName"}, value = "wellknownListName")

    /* renamed from: g  reason: collision with root package name */
    public WellknownListName f37860g;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")

    /* renamed from: h  reason: collision with root package name */
    public ExtensionCollectionPage f37861h;
    @a
    @c(alternate = {"Tasks"}, value = "tasks")

    /* renamed from: i  reason: collision with root package name */
    public TodoTaskCollectionPage f37862i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("extensions")) {
            this.f37861h = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
        if (kVar.v("tasks")) {
            this.f37862i = (TodoTaskCollectionPage) g0Var.b(kVar.s("tasks"), TodoTaskCollectionPage.class);
        }
    }
}
