package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.requests.ExtensionCollectionPage;
import com.microsoft.graph.requests.ScopedRoleMembershipCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AdministrativeUnit extends DirectoryObject {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f31084e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f31085f;
    @a
    @c(alternate = {"Visibility"}, value = "visibility")

    /* renamed from: g  reason: collision with root package name */
    public String f31086g;

    /* renamed from: h  reason: collision with root package name */
    public DirectoryObjectCollectionPage f31087h;
    @a
    @c(alternate = {"ScopedRoleMembers"}, value = "scopedRoleMembers")

    /* renamed from: i  reason: collision with root package name */
    public ScopedRoleMembershipCollectionPage f31088i;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")

    /* renamed from: j  reason: collision with root package name */
    public ExtensionCollectionPage f31089j;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("members")) {
            this.f31087h = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("members"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("scopedRoleMembers")) {
            this.f31088i = (ScopedRoleMembershipCollectionPage) g0Var.b(kVar.s("scopedRoleMembers"), ScopedRoleMembershipCollectionPage.class);
        }
        if (kVar.v("extensions")) {
            this.f31089j = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
    }
}
