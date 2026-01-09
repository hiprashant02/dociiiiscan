package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PrintDocumentCollectionPage;
import com.microsoft.graph.requests.PrintTaskCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrintJob extends Entity {
    @a
    @c(alternate = {"Configuration"}, value = "configuration")

    /* renamed from: d  reason: collision with root package name */
    public PrintJobConfiguration f35913d;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: e  reason: collision with root package name */
    public UserIdentity f35914e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f35915f;
    @a
    @c(alternate = {"IsFetchable"}, value = "isFetchable")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f35916g;
    @a
    @c(alternate = {"RedirectedFrom"}, value = "redirectedFrom")

    /* renamed from: h  reason: collision with root package name */
    public String f35917h;
    @a
    @c(alternate = {"RedirectedTo"}, value = "redirectedTo")

    /* renamed from: i  reason: collision with root package name */
    public String f35918i;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: j  reason: collision with root package name */
    public PrintJobStatus f35919j;
    @a
    @c(alternate = {"Documents"}, value = "documents")

    /* renamed from: k  reason: collision with root package name */
    public PrintDocumentCollectionPage f35920k;
    @a
    @c(alternate = {"Tasks"}, value = "tasks")

    /* renamed from: l  reason: collision with root package name */
    public PrintTaskCollectionPage f35921l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("documents")) {
            this.f35920k = (PrintDocumentCollectionPage) g0Var.b(kVar.s("documents"), PrintDocumentCollectionPage.class);
        }
        if (kVar.v("tasks")) {
            this.f35921l = (PrintTaskCollectionPage) g0Var.b(kVar.s("tasks"), PrintTaskCollectionPage.class);
        }
    }
}
