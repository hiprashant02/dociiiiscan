package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PrintUsageByPrinterCollectionPage;
import com.microsoft.graph.requests.PrintUsageByUserCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ReportRoot implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36400a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36401b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AuthenticationMethods"}, value = "authenticationMethods")

    /* renamed from: c  reason: collision with root package name */
    public AuthenticationMethodsRoot f36402c;
    @a
    @c(alternate = {"DailyPrintUsageByPrinter"}, value = "dailyPrintUsageByPrinter")

    /* renamed from: d  reason: collision with root package name */
    public PrintUsageByPrinterCollectionPage f36403d;
    @a
    @c(alternate = {"DailyPrintUsageByUser"}, value = "dailyPrintUsageByUser")

    /* renamed from: e  reason: collision with root package name */
    public PrintUsageByUserCollectionPage f36404e;
    @a
    @c(alternate = {"MonthlyPrintUsageByPrinter"}, value = "monthlyPrintUsageByPrinter")

    /* renamed from: f  reason: collision with root package name */
    public PrintUsageByPrinterCollectionPage f36405f;
    @a
    @c(alternate = {"MonthlyPrintUsageByUser"}, value = "monthlyPrintUsageByUser")

    /* renamed from: g  reason: collision with root package name */
    public PrintUsageByUserCollectionPage f36406g;
    @a
    @c(alternate = {"Security"}, value = "security")

    /* renamed from: h  reason: collision with root package name */
    public SecurityReportsRoot f36407h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36401b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("dailyPrintUsageByPrinter")) {
            this.f36403d = (PrintUsageByPrinterCollectionPage) g0Var.b(kVar.s("dailyPrintUsageByPrinter"), PrintUsageByPrinterCollectionPage.class);
        }
        if (kVar.v("dailyPrintUsageByUser")) {
            this.f36404e = (PrintUsageByUserCollectionPage) g0Var.b(kVar.s("dailyPrintUsageByUser"), PrintUsageByUserCollectionPage.class);
        }
        if (kVar.v("monthlyPrintUsageByPrinter")) {
            this.f36405f = (PrintUsageByPrinterCollectionPage) g0Var.b(kVar.s("monthlyPrintUsageByPrinter"), PrintUsageByPrinterCollectionPage.class);
        }
        if (kVar.v("monthlyPrintUsageByUser")) {
            this.f36406g = (PrintUsageByUserCollectionPage) g0Var.b(kVar.s("monthlyPrintUsageByUser"), PrintUsageByUserCollectionPage.class);
        }
    }
}
