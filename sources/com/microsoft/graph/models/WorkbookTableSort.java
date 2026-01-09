package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookTableSort extends Entity {
    @a
    @c(alternate = {"Fields"}, value = "fields")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<WorkbookSortField> f39301d;
    @a
    @c(alternate = {"MatchCase"}, value = "matchCase")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f39302e;
    @a
    @c(alternate = {"Method"}, value = "method")

    /* renamed from: f  reason: collision with root package name */
    public String f39303f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
