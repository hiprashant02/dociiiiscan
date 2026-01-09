package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.WorkbookTableColumnCollectionPage;
import com.microsoft.graph.requests.WorkbookTableRowCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookTable extends Entity {
    @a
    @c(alternate = {"HighlightFirstColumn"}, value = "highlightFirstColumn")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f39281d;
    @a
    @c(alternate = {"HighlightLastColumn"}, value = "highlightLastColumn")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f39282e;
    @a
    @c(alternate = {"LegacyId"}, value = "legacyId")

    /* renamed from: f  reason: collision with root package name */
    public String f39283f;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: g  reason: collision with root package name */
    public String f39284g;
    @a
    @c(alternate = {"ShowBandedColumns"}, value = "showBandedColumns")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f39285h;
    @a
    @c(alternate = {"ShowBandedRows"}, value = "showBandedRows")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f39286i;
    @a
    @c(alternate = {"ShowFilterButton"}, value = "showFilterButton")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f39287j;
    @a
    @c(alternate = {"ShowHeaders"}, value = "showHeaders")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f39288k;
    @a
    @c(alternate = {"ShowTotals"}, value = "showTotals")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f39289l;
    @a
    @c(alternate = {"Style"}, value = "style")

    /* renamed from: m  reason: collision with root package name */
    public String f39290m;
    @a
    @c(alternate = {"Columns"}, value = "columns")

    /* renamed from: n  reason: collision with root package name */
    public WorkbookTableColumnCollectionPage f39291n;
    @a
    @c(alternate = {"Rows"}, value = "rows")

    /* renamed from: o  reason: collision with root package name */
    public WorkbookTableRowCollectionPage f39292o;
    @a
    @c(alternate = {"Sort"}, value = "sort")

    /* renamed from: p  reason: collision with root package name */
    public WorkbookTableSort f39293p;
    @a
    @c(alternate = {"Worksheet"}, value = "worksheet")

    /* renamed from: q  reason: collision with root package name */
    public WorkbookWorksheet f39294q;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("columns")) {
            this.f39291n = (WorkbookTableColumnCollectionPage) g0Var.b(kVar.s("columns"), WorkbookTableColumnCollectionPage.class);
        }
        if (kVar.v("rows")) {
            this.f39292o = (WorkbookTableRowCollectionPage) g0Var.b(kVar.s("rows"), WorkbookTableRowCollectionPage.class);
        }
    }
}
