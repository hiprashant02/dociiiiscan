package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleManagementPolicyAuthenticationContextRule extends UnifiedRoleManagementPolicyRule {
    @a
    @c(alternate = {"ClaimValue"}, value = "claimValue")

    /* renamed from: e  reason: collision with root package name */
    public String f38006e;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f38007f;

    @Override // com.microsoft.graph.models.UnifiedRoleManagementPolicyRule, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
