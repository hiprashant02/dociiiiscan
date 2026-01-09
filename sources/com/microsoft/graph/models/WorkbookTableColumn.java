package com.microsoft.graph.models;

import com.google.gson.i;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookTableColumn extends Entity {
    @a
    @c(alternate = {"Index"}, value = "index")

    /* renamed from: d  reason: collision with root package name */
    public Integer f39295d;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: e  reason: collision with root package name */
    public String f39296e;
    @a
    @c(alternate = {"Values"}, value = "values")

    /* renamed from: f  reason: collision with root package name */
    public i f39297f;
    @a
    @c(alternate = {"Filter"}, value = "filter")

    /* renamed from: g  reason: collision with root package name */
    public WorkbookFilter f39298g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
