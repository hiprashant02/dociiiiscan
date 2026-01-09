package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.RoleAssignmentCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RoleDefinition extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f36565d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f36566e;
    @a
    @c(alternate = {"IsBuiltIn"}, value = "isBuiltIn")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f36567f;
    @a
    @c(alternate = {"RolePermissions"}, value = "rolePermissions")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<RolePermission> f36568g;
    @a
    @c(alternate = {"RoleAssignments"}, value = "roleAssignments")

    /* renamed from: h  reason: collision with root package name */
    public RoleAssignmentCollectionPage f36569h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("roleAssignments")) {
            this.f36569h = (RoleAssignmentCollectionPage) g0Var.b(kVar.s("roleAssignments"), RoleAssignmentCollectionPage.class);
        }
    }
}
