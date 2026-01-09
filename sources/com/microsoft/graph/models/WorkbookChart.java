package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.WorkbookChartSeriesCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookChart extends Entity {
    @a
    @c(alternate = {"Height"}, value = "height")

    /* renamed from: d  reason: collision with root package name */
    public Double f39097d;
    @a
    @c(alternate = {"Left"}, value = "left")

    /* renamed from: e  reason: collision with root package name */
    public Double f39098e;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: f  reason: collision with root package name */
    public String f39099f;
    @a
    @c(alternate = {"Top"}, value = "top")

    /* renamed from: g  reason: collision with root package name */
    public Double f39100g;
    @a
    @c(alternate = {"Width"}, value = "width")

    /* renamed from: h  reason: collision with root package name */
    public Double f39101h;
    @a
    @c(alternate = {"Axes"}, value = "axes")

    /* renamed from: i  reason: collision with root package name */
    public WorkbookChartAxes f39102i;
    @a
    @c(alternate = {"DataLabels"}, value = "dataLabels")

    /* renamed from: j  reason: collision with root package name */
    public WorkbookChartDataLabels f39103j;
    @a
    @c(alternate = {"Format"}, value = "format")

    /* renamed from: k  reason: collision with root package name */
    public WorkbookChartAreaFormat f39104k;
    @a
    @c(alternate = {"Legend"}, value = "legend")

    /* renamed from: l  reason: collision with root package name */
    public WorkbookChartLegend f39105l;
    @a
    @c(alternate = {"Series"}, value = "series")

    /* renamed from: m  reason: collision with root package name */
    public WorkbookChartSeriesCollectionPage f39106m;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: n  reason: collision with root package name */
    public WorkbookChartTitle f39107n;
    @a
    @c(alternate = {"Worksheet"}, value = "worksheet")

    /* renamed from: o  reason: collision with root package name */
    public WorkbookWorksheet f39108o;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("series")) {
            this.f39106m = (WorkbookChartSeriesCollectionPage) g0Var.b(kVar.s("series"), WorkbookChartSeriesCollectionPage.class);
        }
    }
}
