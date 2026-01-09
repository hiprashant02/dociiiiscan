package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PermissionGrantConditionSetCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PermissionGrantPolicy extends PolicyBase {
    @a
    @c(alternate = {"Excludes"}, value = "excludes")

    /* renamed from: g  reason: collision with root package name */
    public PermissionGrantConditionSetCollectionPage f35634g;
    @a
    @c(alternate = {"Includes"}, value = "includes")

    /* renamed from: h  reason: collision with root package name */
    public PermissionGrantConditionSetCollectionPage f35635h;

    @Override // com.microsoft.graph.models.PolicyBase, com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("excludes")) {
            this.f35634g = (PermissionGrantConditionSetCollectionPage) g0Var.b(kVar.s("excludes"), PermissionGrantConditionSetCollectionPage.class);
        }
        if (kVar.v("includes")) {
            this.f35635h = (PermissionGrantConditionSetCollectionPage) g0Var.b(kVar.s("includes"), PermissionGrantConditionSetCollectionPage.class);
        }
    }
}
