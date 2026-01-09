package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ContactCollectionPage;
import com.microsoft.graph.requests.ContactFolderCollectionPage;
import com.microsoft.graph.requests.MultiValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.requests.SingleValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ContactFolder extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f32507d;
    @a
    @c(alternate = {"ParentFolderId"}, value = "parentFolderId")

    /* renamed from: e  reason: collision with root package name */
    public String f32508e;
    @a
    @c(alternate = {"ChildFolders"}, value = "childFolders")

    /* renamed from: f  reason: collision with root package name */
    public ContactFolderCollectionPage f32509f;
    @a
    @c(alternate = {"Contacts"}, value = "contacts")

    /* renamed from: g  reason: collision with root package name */
    public ContactCollectionPage f32510g;
    @a
    @c(alternate = {"MultiValueExtendedProperties"}, value = "multiValueExtendedProperties")

    /* renamed from: h  reason: collision with root package name */
    public MultiValueLegacyExtendedPropertyCollectionPage f32511h;
    @a
    @c(alternate = {"SingleValueExtendedProperties"}, value = "singleValueExtendedProperties")

    /* renamed from: i  reason: collision with root package name */
    public SingleValueLegacyExtendedPropertyCollectionPage f32512i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("childFolders")) {
            this.f32509f = (ContactFolderCollectionPage) g0Var.b(kVar.s("childFolders"), ContactFolderCollectionPage.class);
        }
        if (kVar.v("contacts")) {
            this.f32510g = (ContactCollectionPage) g0Var.b(kVar.s("contacts"), ContactCollectionPage.class);
        }
        if (kVar.v("multiValueExtendedProperties")) {
            this.f32511h = (MultiValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("multiValueExtendedProperties"), MultiValueLegacyExtendedPropertyCollectionPage.class);
        }
        if (kVar.v("singleValueExtendedProperties")) {
            this.f32512i = (SingleValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("singleValueExtendedProperties"), SingleValueLegacyExtendedPropertyCollectionPage.class);
        }
    }
}
