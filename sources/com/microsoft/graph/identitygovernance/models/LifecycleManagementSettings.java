package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.models.EmailSettings;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LifecycleManagementSettings extends Entity {
    @a
    @c(alternate = {"EmailSettings"}, value = "emailSettings")

    /* renamed from: d  reason: collision with root package name */
    public EmailSettings f30581d;
    @a
    @c(alternate = {"WorkflowScheduleIntervalInHours"}, value = "workflowScheduleIntervalInHours")

    /* renamed from: e  reason: collision with root package name */
    public Integer f30582e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
