package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleManagementPolicyExpirationRule extends UnifiedRoleManagementPolicyRule {
    @a
    @c(alternate = {"IsExpirationRequired"}, value = "isExpirationRequired")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f38009e;
    @a
    @c(alternate = {"MaximumDuration"}, value = "maximumDuration")

    /* renamed from: f  reason: collision with root package name */
    public Duration f38010f;

    @Override // com.microsoft.graph.models.UnifiedRoleManagementPolicyRule, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
