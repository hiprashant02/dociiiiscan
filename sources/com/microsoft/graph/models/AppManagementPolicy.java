package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppManagementPolicy extends PolicyBase {
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f31323g;
    @a
    @c(alternate = {"Restrictions"}, value = "restrictions")

    /* renamed from: h  reason: collision with root package name */
    public AppManagementConfiguration f31324h;

    /* renamed from: i  reason: collision with root package name */
    public DirectoryObjectCollectionPage f31325i;

    @Override // com.microsoft.graph.models.PolicyBase, com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appliesTo")) {
            this.f31325i = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("appliesTo"), DirectoryObjectCollectionPage.class);
        }
    }
}
