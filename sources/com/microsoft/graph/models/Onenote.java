package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.NotebookCollectionPage;
import com.microsoft.graph.requests.OnenoteOperationCollectionPage;
import com.microsoft.graph.requests.OnenotePageCollectionPage;
import com.microsoft.graph.requests.OnenoteResourceCollectionPage;
import com.microsoft.graph.requests.OnenoteSectionCollectionPage;
import com.microsoft.graph.requests.SectionGroupCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Onenote extends Entity {
    @a
    @c(alternate = {"Notebooks"}, value = "notebooks")

    /* renamed from: d  reason: collision with root package name */
    public NotebookCollectionPage f35311d;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: e  reason: collision with root package name */
    public OnenoteOperationCollectionPage f35312e;
    @a
    @c(alternate = {"Pages"}, value = "pages")

    /* renamed from: f  reason: collision with root package name */
    public OnenotePageCollectionPage f35313f;
    @a
    @c(alternate = {"Resources"}, value = "resources")

    /* renamed from: g  reason: collision with root package name */
    public OnenoteResourceCollectionPage f35314g;
    @a
    @c(alternate = {"SectionGroups"}, value = "sectionGroups")

    /* renamed from: h  reason: collision with root package name */
    public SectionGroupCollectionPage f35315h;
    @a
    @c(alternate = {"Sections"}, value = "sections")

    /* renamed from: i  reason: collision with root package name */
    public OnenoteSectionCollectionPage f35316i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("notebooks")) {
            this.f35311d = (NotebookCollectionPage) g0Var.b(kVar.s("notebooks"), NotebookCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f35312e = (OnenoteOperationCollectionPage) g0Var.b(kVar.s("operations"), OnenoteOperationCollectionPage.class);
        }
        if (kVar.v("pages")) {
            this.f35313f = (OnenotePageCollectionPage) g0Var.b(kVar.s("pages"), OnenotePageCollectionPage.class);
        }
        if (kVar.v("resources")) {
            this.f35314g = (OnenoteResourceCollectionPage) g0Var.b(kVar.s("resources"), OnenoteResourceCollectionPage.class);
        }
        if (kVar.v("sectionGroups")) {
            this.f35315h = (SectionGroupCollectionPage) g0Var.b(kVar.s("sectionGroups"), SectionGroupCollectionPage.class);
        }
        if (kVar.v("sections")) {
            this.f35316i = (OnenoteSectionCollectionPage) g0Var.b(kVar.s("sections"), OnenoteSectionCollectionPage.class);
        }
    }
}
