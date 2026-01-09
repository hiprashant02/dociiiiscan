package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.WorkbookChartCollectionPage;
import com.microsoft.graph.requests.WorkbookNamedItemCollectionPage;
import com.microsoft.graph.requests.WorkbookPivotTableCollectionPage;
import com.microsoft.graph.requests.WorkbookTableCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookWorksheet extends Entity {
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f39304d;
    @a
    @c(alternate = {"Position"}, value = b9.h.L)

    /* renamed from: e  reason: collision with root package name */
    public Integer f39305e;
    @a
    @c(alternate = {"Visibility"}, value = "visibility")

    /* renamed from: f  reason: collision with root package name */
    public String f39306f;
    @a
    @c(alternate = {"Charts"}, value = "charts")

    /* renamed from: g  reason: collision with root package name */
    public WorkbookChartCollectionPage f39307g;
    @a
    @c(alternate = {"Names"}, value = "names")

    /* renamed from: h  reason: collision with root package name */
    public WorkbookNamedItemCollectionPage f39308h;
    @a
    @c(alternate = {"PivotTables"}, value = "pivotTables")

    /* renamed from: i  reason: collision with root package name */
    public WorkbookPivotTableCollectionPage f39309i;
    @a
    @c(alternate = {"Protection"}, value = "protection")

    /* renamed from: j  reason: collision with root package name */
    public WorkbookWorksheetProtection f39310j;
    @a
    @c(alternate = {"Tables"}, value = "tables")

    /* renamed from: k  reason: collision with root package name */
    public WorkbookTableCollectionPage f39311k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("charts")) {
            this.f39307g = (WorkbookChartCollectionPage) g0Var.b(kVar.s("charts"), WorkbookChartCollectionPage.class);
        }
        if (kVar.v("names")) {
            this.f39308h = (WorkbookNamedItemCollectionPage) g0Var.b(kVar.s("names"), WorkbookNamedItemCollectionPage.class);
        }
        if (kVar.v("pivotTables")) {
            this.f39309i = (WorkbookPivotTableCollectionPage) g0Var.b(kVar.s("pivotTables"), WorkbookPivotTableCollectionPage.class);
        }
        if (kVar.v("tables")) {
            this.f39311k = (WorkbookTableCollectionPage) g0Var.b(kVar.s("tables"), WorkbookTableCollectionPage.class);
        }
    }
}
