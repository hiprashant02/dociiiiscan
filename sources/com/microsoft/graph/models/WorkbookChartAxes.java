package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookChartAxes extends Entity {
    @a
    @c(alternate = {"CategoryAxis"}, value = "categoryAxis")

    /* renamed from: d  reason: collision with root package name */
    public WorkbookChartAxis f39111d;
    @a
    @c(alternate = {"SeriesAxis"}, value = "seriesAxis")

    /* renamed from: e  reason: collision with root package name */
    public WorkbookChartAxis f39112e;
    @a
    @c(alternate = {"ValueAxis"}, value = "valueAxis")

    /* renamed from: f  reason: collision with root package name */
    public WorkbookChartAxis f39113f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
