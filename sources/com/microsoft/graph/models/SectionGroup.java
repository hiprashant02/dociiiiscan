package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.OnenoteSectionCollectionPage;
import com.microsoft.graph.requests.SectionGroupCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SectionGroup extends OnenoteEntityHierarchyModel {
    @a
    @c(alternate = {"SectionGroupsUrl"}, value = "sectionGroupsUrl")

    /* renamed from: j  reason: collision with root package name */
    public String f36755j;
    @a
    @c(alternate = {"SectionsUrl"}, value = "sectionsUrl")

    /* renamed from: k  reason: collision with root package name */
    public String f36756k;
    @a
    @c(alternate = {"ParentNotebook"}, value = "parentNotebook")

    /* renamed from: l  reason: collision with root package name */
    public Notebook f36757l;
    @a
    @c(alternate = {"ParentSectionGroup"}, value = "parentSectionGroup")

    /* renamed from: m  reason: collision with root package name */
    public SectionGroup f36758m;
    @a
    @c(alternate = {"SectionGroups"}, value = "sectionGroups")

    /* renamed from: n  reason: collision with root package name */
    public SectionGroupCollectionPage f36759n;
    @a
    @c(alternate = {"Sections"}, value = "sections")

    /* renamed from: o  reason: collision with root package name */
    public OnenoteSectionCollectionPage f36760o;

    @Override // com.microsoft.graph.models.OnenoteEntityHierarchyModel, com.microsoft.graph.models.OnenoteEntitySchemaObjectModel, com.microsoft.graph.models.OnenoteEntityBaseModel, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("sectionGroups")) {
            this.f36759n = (SectionGroupCollectionPage) g0Var.b(kVar.s("sectionGroups"), SectionGroupCollectionPage.class);
        }
        if (kVar.v("sections")) {
            this.f36760o = (OnenoteSectionCollectionPage) g0Var.b(kVar.s("sections"), OnenoteSectionCollectionPage.class);
        }
    }
}
