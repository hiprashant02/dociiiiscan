package com.microsoft.graph.identitygovernance.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.identitygovernance.requests.TaskCollectionPage;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkflowTemplate extends Entity {
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: d  reason: collision with root package name */
    public LifecycleWorkflowCategory f30712d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f30713e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f30714f;
    @a
    @c(alternate = {"ExecutionConditions"}, value = "executionConditions")

    /* renamed from: g  reason: collision with root package name */
    public WorkflowExecutionConditions f30715g;
    @a
    @c(alternate = {"Tasks"}, value = "tasks")

    /* renamed from: h  reason: collision with root package name */
    public TaskCollectionPage f30716h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("tasks")) {
            this.f30716h = (TaskCollectionPage) g0Var.b(kVar.s("tasks"), TaskCollectionPage.class);
        }
    }
}
