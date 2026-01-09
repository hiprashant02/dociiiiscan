package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.OnenotePageCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OnenoteSection extends OnenoteEntityHierarchyModel {
    @a
    @c(alternate = {"IsDefault"}, value = "isDefault")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f35355j;
    @a
    @c(alternate = {"Links"}, value = "links")

    /* renamed from: k  reason: collision with root package name */
    public SectionLinks f35356k;
    @a
    @c(alternate = {"PagesUrl"}, value = "pagesUrl")

    /* renamed from: l  reason: collision with root package name */
    public String f35357l;
    @a
    @c(alternate = {"Pages"}, value = "pages")

    /* renamed from: m  reason: collision with root package name */
    public OnenotePageCollectionPage f35358m;
    @a
    @c(alternate = {"ParentNotebook"}, value = "parentNotebook")

    /* renamed from: n  reason: collision with root package name */
    public Notebook f35359n;
    @a
    @c(alternate = {"ParentSectionGroup"}, value = "parentSectionGroup")

    /* renamed from: o  reason: collision with root package name */
    public SectionGroup f35360o;

    @Override // com.microsoft.graph.models.OnenoteEntityHierarchyModel, com.microsoft.graph.models.OnenoteEntitySchemaObjectModel, com.microsoft.graph.models.OnenoteEntityBaseModel, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("pages")) {
            this.f35358m = (OnenotePageCollectionPage) g0Var.b(kVar.s("pages"), OnenotePageCollectionPage.class);
        }
    }
}
