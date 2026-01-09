package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class StsPolicy extends PolicyBase {
    @a
    @c(alternate = {"Definition"}, value = "definition")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<String> f37303g;
    @a
    @c(alternate = {"IsOrganizationDefault"}, value = "isOrganizationDefault")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f37304h;

    /* renamed from: i  reason: collision with root package name */
    public DirectoryObjectCollectionPage f37305i;

    @Override // com.microsoft.graph.models.PolicyBase, com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appliesTo")) {
            this.f37305i = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("appliesTo"), DirectoryObjectCollectionPage.class);
        }
    }
}
