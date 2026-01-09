package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.UnifiedRbacResourceActionCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRbacResourceNamespace extends Entity {
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f37920d;
    @a
    @c(alternate = {"ResourceActions"}, value = "resourceActions")

    /* renamed from: e  reason: collision with root package name */
    public UnifiedRbacResourceActionCollectionPage f37921e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("resourceActions")) {
            this.f37921e = (UnifiedRbacResourceActionCollectionPage) g0Var.b(kVar.s("resourceActions"), UnifiedRbacResourceActionCollectionPage.class);
        }
    }
}
