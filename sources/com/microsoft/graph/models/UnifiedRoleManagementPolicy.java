package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.UnifiedRoleManagementPolicyRuleCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleManagementPolicy extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f37991d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f37992e;
    @a
    @c(alternate = {"IsOrganizationDefault"}, value = "isOrganizationDefault")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f37993f;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: g  reason: collision with root package name */
    public Identity f37994g;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f37995h;
    @a
    @c(alternate = {"ScopeId"}, value = "scopeId")

    /* renamed from: i  reason: collision with root package name */
    public String f37996i;
    @a
    @c(alternate = {"ScopeType"}, value = "scopeType")

    /* renamed from: j  reason: collision with root package name */
    public String f37997j;
    @a
    @c(alternate = {"EffectiveRules"}, value = "effectiveRules")

    /* renamed from: k  reason: collision with root package name */
    public UnifiedRoleManagementPolicyRuleCollectionPage f37998k;
    @a
    @c(alternate = {"Rules"}, value = "rules")

    /* renamed from: l  reason: collision with root package name */
    public UnifiedRoleManagementPolicyRuleCollectionPage f37999l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("effectiveRules")) {
            this.f37998k = (UnifiedRoleManagementPolicyRuleCollectionPage) g0Var.b(kVar.s("effectiveRules"), UnifiedRoleManagementPolicyRuleCollectionPage.class);
        }
        if (kVar.v("rules")) {
            this.f37999l = (UnifiedRoleManagementPolicyRuleCollectionPage) g0Var.b(kVar.s("rules"), UnifiedRoleManagementPolicyRuleCollectionPage.class);
        }
    }
}
