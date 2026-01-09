package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.UnifiedRoleDefinitionCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleDefinition extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f37961d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f37962e;
    @a
    @c(alternate = {"IsBuiltIn"}, value = "isBuiltIn")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f37963f;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f37964g;
    @a
    @c(alternate = {"ResourceScopes"}, value = "resourceScopes")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<String> f37965h;
    @a
    @c(alternate = {"RolePermissions"}, value = "rolePermissions")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<UnifiedRolePermission> f37966i;
    @a
    @c(alternate = {"TemplateId"}, value = "templateId")

    /* renamed from: j  reason: collision with root package name */
    public String f37967j;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: k  reason: collision with root package name */
    public String f37968k;
    @a
    @c(alternate = {"InheritsPermissionsFrom"}, value = "inheritsPermissionsFrom")

    /* renamed from: l  reason: collision with root package name */
    public UnifiedRoleDefinitionCollectionPage f37969l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("inheritsPermissionsFrom")) {
            this.f37969l = (UnifiedRoleDefinitionCollectionPage) g0Var.b(kVar.s("inheritsPermissionsFrom"), UnifiedRoleDefinitionCollectionPage.class);
        }
    }
}
