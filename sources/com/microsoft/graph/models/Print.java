package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PrintConnectorCollectionPage;
import com.microsoft.graph.requests.PrintOperationCollectionPage;
import com.microsoft.graph.requests.PrintServiceCollectionPage;
import com.microsoft.graph.requests.PrintTaskDefinitionCollectionPage;
import com.microsoft.graph.requests.PrinterCollectionPage;
import com.microsoft.graph.requests.PrinterShareCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Print implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35886a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35887b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Settings"}, value = "settings")

    /* renamed from: c  reason: collision with root package name */
    public PrintSettings f35888c;
    @a
    @c(alternate = {"Connectors"}, value = "connectors")

    /* renamed from: d  reason: collision with root package name */
    public PrintConnectorCollectionPage f35889d;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: e  reason: collision with root package name */
    public PrintOperationCollectionPage f35890e;
    @a
    @c(alternate = {"Printers"}, value = "printers")

    /* renamed from: f  reason: collision with root package name */
    public PrinterCollectionPage f35891f;
    @a
    @c(alternate = {"Services"}, value = "services")

    /* renamed from: g  reason: collision with root package name */
    public PrintServiceCollectionPage f35892g;
    @a
    @c(alternate = {"Shares"}, value = "shares")

    /* renamed from: h  reason: collision with root package name */
    public PrinterShareCollectionPage f35893h;
    @a
    @c(alternate = {"TaskDefinitions"}, value = "taskDefinitions")

    /* renamed from: i  reason: collision with root package name */
    public PrintTaskDefinitionCollectionPage f35894i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35887b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("connectors")) {
            this.f35889d = (PrintConnectorCollectionPage) g0Var.b(kVar.s("connectors"), PrintConnectorCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f35890e = (PrintOperationCollectionPage) g0Var.b(kVar.s("operations"), PrintOperationCollectionPage.class);
        }
        if (kVar.v("printers")) {
            this.f35891f = (PrinterCollectionPage) g0Var.b(kVar.s("printers"), PrinterCollectionPage.class);
        }
        if (kVar.v("services")) {
            this.f35892g = (PrintServiceCollectionPage) g0Var.b(kVar.s("services"), PrintServiceCollectionPage.class);
        }
        if (kVar.v("shares")) {
            this.f35893h = (PrinterShareCollectionPage) g0Var.b(kVar.s("shares"), PrinterShareCollectionPage.class);
        }
        if (kVar.v("taskDefinitions")) {
            this.f35894i = (PrintTaskDefinitionCollectionPage) g0Var.b(kVar.s("taskDefinitions"), PrintTaskDefinitionCollectionPage.class);
        }
    }
}
