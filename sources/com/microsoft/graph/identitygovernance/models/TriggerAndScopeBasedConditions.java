package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.models.SubjectSet;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TriggerAndScopeBasedConditions extends WorkflowExecutionConditions {
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: c  reason: collision with root package name */
    public SubjectSet f30659c;
    @a
    @c(alternate = {"Trigger"}, value = "trigger")

    /* renamed from: d  reason: collision with root package name */
    public WorkflowExecutionTrigger f30660d;

    @Override // com.microsoft.graph.identitygovernance.models.WorkflowExecutionConditions, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
