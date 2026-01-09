package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TimeBasedAttributeTrigger extends WorkflowExecutionTrigger {
    @a
    @c(alternate = {"OffsetInDays"}, value = "offsetInDays")

    /* renamed from: c  reason: collision with root package name */
    public Integer f30657c;
    @a
    @c(alternate = {"TimeBasedAttribute"}, value = "timeBasedAttribute")

    /* renamed from: d  reason: collision with root package name */
    public WorkflowTriggerTimeBasedAttribute f30658d;

    @Override // com.microsoft.graph.identitygovernance.models.WorkflowExecutionTrigger, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
