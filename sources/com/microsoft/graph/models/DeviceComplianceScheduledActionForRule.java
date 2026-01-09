package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DeviceComplianceActionItemCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceComplianceScheduledActionForRule extends Entity {
    @a
    @c(alternate = {"RuleName"}, value = "ruleName")

    /* renamed from: d  reason: collision with root package name */
    public String f32940d;
    @a
    @c(alternate = {"ScheduledActionConfigurations"}, value = "scheduledActionConfigurations")

    /* renamed from: e  reason: collision with root package name */
    public DeviceComplianceActionItemCollectionPage f32941e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("scheduledActionConfigurations")) {
            this.f32941e = (DeviceComplianceActionItemCollectionPage) g0Var.b(kVar.s("scheduledActionConfigurations"), DeviceComplianceActionItemCollectionPage.class);
        }
    }
}
