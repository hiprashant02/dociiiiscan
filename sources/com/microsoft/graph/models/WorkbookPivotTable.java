package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookPivotTable extends Entity {
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f39212d;
    @a
    @c(alternate = {"Worksheet"}, value = "worksheet")

    /* renamed from: e  reason: collision with root package name */
    public WorkbookWorksheet f39213e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
