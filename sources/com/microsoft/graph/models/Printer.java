package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PrintConnectorCollectionPage;
import com.microsoft.graph.requests.PrintTaskTriggerCollectionPage;
import com.microsoft.graph.requests.PrinterShareCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Printer extends PrinterBase {
    @a
    @c(alternate = {"HasPhysicalDevice"}, value = "hasPhysicalDevice")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f35994m;
    @a
    @c(alternate = {"IsShared"}, value = "isShared")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f35995n;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: o  reason: collision with root package name */
    public OffsetDateTime f35996o;
    @a
    @c(alternate = {"RegisteredDateTime"}, value = "registeredDateTime")

    /* renamed from: p  reason: collision with root package name */
    public OffsetDateTime f35997p;

    /* renamed from: q  reason: collision with root package name */
    public PrintConnectorCollectionPage f35998q;

    /* renamed from: r  reason: collision with root package name */
    public PrinterShareCollectionPage f35999r;
    @a
    @c(alternate = {"TaskTriggers"}, value = "taskTriggers")

    /* renamed from: s  reason: collision with root package name */
    public PrintTaskTriggerCollectionPage f36000s;

    @Override // com.microsoft.graph.models.PrinterBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("connectors")) {
            this.f35998q = (PrintConnectorCollectionPage) g0Var.b(kVar.s("connectors"), PrintConnectorCollectionPage.class);
        }
        if (kVar.v("shares")) {
            this.f35999r = (PrinterShareCollectionPage) g0Var.b(kVar.s("shares"), PrinterShareCollectionPage.class);
        }
        if (kVar.v("taskTriggers")) {
            this.f36000s = (PrintTaskTriggerCollectionPage) g0Var.b(kVar.s("taskTriggers"), PrintTaskTriggerCollectionPage.class);
        }
    }
}
