package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.security.requests.EdiscoveryReviewTagCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EdiscoveryReviewTag extends Tag {
    @a
    @c(alternate = {"ChildSelectability"}, value = "childSelectability")

    /* renamed from: h  reason: collision with root package name */
    public ChildSelectability f39550h;

    /* renamed from: i  reason: collision with root package name */
    public EdiscoveryReviewTagCollectionPage f39551i;
    @a
    @c(alternate = {"Parent"}, value = "parent")

    /* renamed from: j  reason: collision with root package name */
    public EdiscoveryReviewTag f39552j;

    @Override // com.microsoft.graph.security.models.Tag, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("childTags")) {
            this.f39551i = (EdiscoveryReviewTagCollectionPage) g0Var.b(kVar.s("childTags"), EdiscoveryReviewTagCollectionPage.class);
        }
    }
}
