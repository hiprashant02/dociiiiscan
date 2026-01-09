package com.microsoft.graph.models;

import com.google.gson.i;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.WorkbookRangeViewCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookRangeView extends Entity {
    @a
    @c(alternate = {"CellAddresses"}, value = "cellAddresses")

    /* renamed from: d  reason: collision with root package name */
    public i f39257d;
    @a
    @c(alternate = {"ColumnCount"}, value = "columnCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f39258e;
    @a
    @c(alternate = {"Formulas"}, value = "formulas")

    /* renamed from: f  reason: collision with root package name */
    public i f39259f;
    @a
    @c(alternate = {"FormulasLocal"}, value = "formulasLocal")

    /* renamed from: g  reason: collision with root package name */
    public i f39260g;
    @a
    @c(alternate = {"FormulasR1C1"}, value = "formulasR1C1")

    /* renamed from: h  reason: collision with root package name */
    public i f39261h;
    @a
    @c(alternate = {"Index"}, value = "index")

    /* renamed from: i  reason: collision with root package name */
    public Integer f39262i;
    @a
    @c(alternate = {"NumberFormat"}, value = "numberFormat")

    /* renamed from: j  reason: collision with root package name */
    public i f39263j;
    @a
    @c(alternate = {"RowCount"}, value = "rowCount")

    /* renamed from: k  reason: collision with root package name */
    public Integer f39264k;
    @a
    @c(alternate = {"Text"}, value = b9.h.K0)

    /* renamed from: l  reason: collision with root package name */
    public i f39265l;
    @a
    @c(alternate = {"Values"}, value = "values")

    /* renamed from: m  reason: collision with root package name */
    public i f39266m;
    @a
    @c(alternate = {"ValueTypes"}, value = "valueTypes")

    /* renamed from: n  reason: collision with root package name */
    public i f39267n;
    @a
    @c(alternate = {"Rows"}, value = "rows")

    /* renamed from: o  reason: collision with root package name */
    public WorkbookRangeViewCollectionPage f39268o;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("rows")) {
            this.f39268o = (WorkbookRangeViewCollectionPage) g0Var.b(kVar.s("rows"), WorkbookRangeViewCollectionPage.class);
        }
    }
}
