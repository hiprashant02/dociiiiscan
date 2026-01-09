package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.WorkbookChartPointCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookChartSeries extends Entity {
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f39158d;
    @a
    @c(alternate = {"Format"}, value = "format")

    /* renamed from: e  reason: collision with root package name */
    public WorkbookChartSeriesFormat f39159e;
    @a
    @c(alternate = {"Points"}, value = "points")

    /* renamed from: f  reason: collision with root package name */
    public WorkbookChartPointCollectionPage f39160f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("points")) {
            this.f39160f = (WorkbookChartPointCollectionPage) g0Var.b(kVar.s("points"), WorkbookChartPointCollectionPage.class);
        }
    }
}
