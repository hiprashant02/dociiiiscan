package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttackSimulationOperation extends LongRunningOperation {
    @a
    @c(alternate = {"PercentageCompleted"}, value = "percentageCompleted")

    /* renamed from: i  reason: collision with root package name */
    public Integer f31471i;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: j  reason: collision with root package name */
    public String f31472j;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: k  reason: collision with root package name */
    public AttackSimulationOperationType f31473k;

    @Override // com.microsoft.graph.models.LongRunningOperation, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
