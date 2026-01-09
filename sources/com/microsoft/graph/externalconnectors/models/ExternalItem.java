package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.externalconnectors.requests.ExternalActivityCollectionPage;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ExternalItem extends Entity {
    @a
    @c(alternate = {"Acl"}, value = "acl")

    /* renamed from: d  reason: collision with root package name */
    public List<Acl> f30509d;
    @a
    @c(alternate = {"Content"}, value = "content")

    /* renamed from: e  reason: collision with root package name */
    public ExternalItemContent f30510e;
    @a
    @c(alternate = {"Properties"}, value = "properties")

    /* renamed from: f  reason: collision with root package name */
    public Properties f30511f;
    @a
    @c(alternate = {"Activities"}, value = "activities")

    /* renamed from: g  reason: collision with root package name */
    public ExternalActivityCollectionPage f30512g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("activities")) {
            this.f30512g = (ExternalActivityCollectionPage) g0Var.b(kVar.s("activities"), ExternalActivityCollectionPage.class);
        }
    }
}
