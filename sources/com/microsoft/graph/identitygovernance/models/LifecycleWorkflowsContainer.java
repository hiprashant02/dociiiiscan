package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.identitygovernance.requests.CustomTaskExtensionCollectionPage;
import com.microsoft.graph.identitygovernance.requests.TaskDefinitionCollectionPage;
import com.microsoft.graph.identitygovernance.requests.WorkflowCollectionPage;
import com.microsoft.graph.identitygovernance.requests.WorkflowTemplateCollectionPage;
import com.microsoft.graph.models.DeletedItemContainer;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LifecycleWorkflowsContainer extends Entity {
    @a
    @c(alternate = {"CustomTaskExtensions"}, value = "customTaskExtensions")

    /* renamed from: d  reason: collision with root package name */
    public CustomTaskExtensionCollectionPage f30583d;
    @a
    @c(alternate = {"DeletedItems"}, value = "deletedItems")

    /* renamed from: e  reason: collision with root package name */
    public DeletedItemContainer f30584e;
    @a
    @c(alternate = {"Settings"}, value = "settings")

    /* renamed from: f  reason: collision with root package name */
    public LifecycleManagementSettings f30585f;
    @a
    @c(alternate = {"TaskDefinitions"}, value = "taskDefinitions")

    /* renamed from: g  reason: collision with root package name */
    public TaskDefinitionCollectionPage f30586g;
    @a
    @c(alternate = {"Workflows"}, value = "workflows")

    /* renamed from: h  reason: collision with root package name */
    public WorkflowCollectionPage f30587h;
    @a
    @c(alternate = {"WorkflowTemplates"}, value = "workflowTemplates")

    /* renamed from: i  reason: collision with root package name */
    public WorkflowTemplateCollectionPage f30588i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("customTaskExtensions")) {
            this.f30583d = (CustomTaskExtensionCollectionPage) g0Var.b(kVar.s("customTaskExtensions"), CustomTaskExtensionCollectionPage.class);
        }
        if (kVar.v("taskDefinitions")) {
            this.f30586g = (TaskDefinitionCollectionPage) g0Var.b(kVar.s("taskDefinitions"), TaskDefinitionCollectionPage.class);
        }
        if (kVar.v("workflows")) {
            this.f30587h = (WorkflowCollectionPage) g0Var.b(kVar.s("workflows"), WorkflowCollectionPage.class);
        }
        if (kVar.v("workflowTemplates")) {
            this.f30588i = (WorkflowTemplateCollectionPage) g0Var.b(kVar.s("workflowTemplates"), WorkflowTemplateCollectionPage.class);
        }
    }
}
