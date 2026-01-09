package com.microsoft.graph.identitygovernance.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.identitygovernance.requests.TaskCollectionPage;
import com.microsoft.graph.models.User;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkflowBase implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30695a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30696b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: c  reason: collision with root package name */
    public LifecycleWorkflowCategory f30697c;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30698d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f30699e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f30700f;
    @a
    @c(alternate = {"ExecutionConditions"}, value = "executionConditions")

    /* renamed from: g  reason: collision with root package name */
    public WorkflowExecutionConditions f30701g;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f30702h;
    @a
    @c(alternate = {"IsSchedulingEnabled"}, value = "isSchedulingEnabled")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f30703i;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f30704j;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: k  reason: collision with root package name */
    public User f30705k;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: l  reason: collision with root package name */
    public User f30706l;
    @a
    @c(alternate = {"Tasks"}, value = "tasks")

    /* renamed from: m  reason: collision with root package name */
    public TaskCollectionPage f30707m;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30696b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("tasks")) {
            this.f30707m = (TaskCollectionPage) g0Var.b(kVar.s("tasks"), TaskCollectionPage.class);
        }
    }
}
