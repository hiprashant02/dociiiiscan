package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.requests.ScopedRoleMembershipCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DirectoryRole extends DirectoryObject {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f33277e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f33278f;
    @a
    @c(alternate = {"RoleTemplateId"}, value = "roleTemplateId")

    /* renamed from: g  reason: collision with root package name */
    public String f33279g;

    /* renamed from: h  reason: collision with root package name */
    public DirectoryObjectCollectionPage f33280h;
    @a
    @c(alternate = {"ScopedMembers"}, value = "scopedMembers")

    /* renamed from: i  reason: collision with root package name */
    public ScopedRoleMembershipCollectionPage f33281i;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("members")) {
            this.f33280h = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("members"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("scopedMembers")) {
            this.f33281i = (ScopedRoleMembershipCollectionPage) g0Var.b(kVar.s("scopedMembers"), ScopedRoleMembershipCollectionPage.class);
        }
    }
}
