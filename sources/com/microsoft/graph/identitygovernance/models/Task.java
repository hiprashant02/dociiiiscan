package com.microsoft.graph.identitygovernance.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.identitygovernance.requests.TaskProcessingResultCollectionPage;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.models.KeyValuePair;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Task extends Entity {
    @a
    @c(alternate = {"Arguments"}, value = "arguments")

    /* renamed from: d  reason: collision with root package name */
    public List<KeyValuePair> f30617d;
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: e  reason: collision with root package name */
    public EnumSet<LifecycleTaskCategory> f30618e;
    @a
    @c(alternate = {"ContinueOnError"}, value = "continueOnError")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f30619f;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: g  reason: collision with root package name */
    public String f30620g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f30621h;
    @a
    @c(alternate = {"ExecutionSequence"}, value = "executionSequence")

    /* renamed from: i  reason: collision with root package name */
    public Integer f30622i;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f30623j;
    @a
    @c(alternate = {"TaskDefinitionId"}, value = "taskDefinitionId")

    /* renamed from: k  reason: collision with root package name */
    public String f30624k;
    @a
    @c(alternate = {"TaskProcessingResults"}, value = "taskProcessingResults")

    /* renamed from: l  reason: collision with root package name */
    public TaskProcessingResultCollectionPage f30625l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("taskProcessingResults")) {
            this.f30625l = (TaskProcessingResultCollectionPage) g0Var.b(kVar.s("taskProcessingResults"), TaskProcessingResultCollectionPage.class);
        }
    }
}
