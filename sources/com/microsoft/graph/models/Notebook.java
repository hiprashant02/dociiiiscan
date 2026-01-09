package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.OnenoteSectionCollectionPage;
import com.microsoft.graph.requests.SectionGroupCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Notebook extends OnenoteEntityHierarchyModel {
    @a
    @c(alternate = {"IsDefault"}, value = "isDefault")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f35170j;
    @a
    @c(alternate = {"IsShared"}, value = "isShared")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f35171k;
    @a
    @c(alternate = {"Links"}, value = "links")

    /* renamed from: l  reason: collision with root package name */
    public NotebookLinks f35172l;
    @a
    @c(alternate = {"SectionGroupsUrl"}, value = "sectionGroupsUrl")

    /* renamed from: m  reason: collision with root package name */
    public String f35173m;
    @a
    @c(alternate = {"SectionsUrl"}, value = "sectionsUrl")

    /* renamed from: n  reason: collision with root package name */
    public String f35174n;
    @a
    @c(alternate = {"UserRole"}, value = "userRole")

    /* renamed from: o  reason: collision with root package name */
    public OnenoteUserRole f35175o;
    @a
    @c(alternate = {"SectionGroups"}, value = "sectionGroups")

    /* renamed from: p  reason: collision with root package name */
    public SectionGroupCollectionPage f35176p;
    @a
    @c(alternate = {"Sections"}, value = "sections")

    /* renamed from: q  reason: collision with root package name */
    public OnenoteSectionCollectionPage f35177q;

    @Override // com.microsoft.graph.models.OnenoteEntityHierarchyModel, com.microsoft.graph.models.OnenoteEntitySchemaObjectModel, com.microsoft.graph.models.OnenoteEntityBaseModel, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("sectionGroups")) {
            this.f35176p = (SectionGroupCollectionPage) g0Var.b(kVar.s("sectionGroups"), SectionGroupCollectionPage.class);
        }
        if (kVar.v("sections")) {
            this.f35177q = (OnenoteSectionCollectionPage) g0Var.b(kVar.s("sections"), OnenoteSectionCollectionPage.class);
        }
    }
}
