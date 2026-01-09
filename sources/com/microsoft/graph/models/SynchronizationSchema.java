package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DirectoryDefinitionCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationSchema extends Entity {
    @a
    @c(alternate = {"SynchronizationRules"}, value = "synchronizationRules")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<SynchronizationRule> f37448d;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: e  reason: collision with root package name */
    public String f37449e;
    @a
    @c(alternate = {"Directories"}, value = "directories")

    /* renamed from: f  reason: collision with root package name */
    public DirectoryDefinitionCollectionPage f37450f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("directories")) {
            this.f37450f = (DirectoryDefinitionCollectionPage) g0Var.b(kVar.s("directories"), DirectoryDefinitionCollectionPage.class);
        }
    }
}
