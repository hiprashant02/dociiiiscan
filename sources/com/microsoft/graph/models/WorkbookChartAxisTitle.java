package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookChartAxisTitle extends Entity {
    @a
    @c(alternate = {"Text"}, value = b9.h.K0)

    /* renamed from: d  reason: collision with root package name */
    public String f39124d;
    @a
    @c(alternate = {"Visible"}, value = "visible")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f39125e;
    @a
    @c(alternate = {"Format"}, value = "format")

    /* renamed from: f  reason: collision with root package name */
    public WorkbookChartAxisTitleFormat f39126f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
