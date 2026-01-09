package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookSortField implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39273a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39274b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Ascending"}, value = "ascending")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f39275c;
    @a
    @c(alternate = {"Color"}, value = b9.h.S)

    /* renamed from: d  reason: collision with root package name */
    public String f39276d;
    @a
    @c(alternate = {"DataOption"}, value = "dataOption")

    /* renamed from: e  reason: collision with root package name */
    public String f39277e;
    @a
    @c(alternate = {"Icon"}, value = b9.h.H0)

    /* renamed from: f  reason: collision with root package name */
    public WorkbookIcon f39278f;
    @a
    @c(alternate = {"Key"}, value = b9.h.W)

    /* renamed from: g  reason: collision with root package name */
    public Integer f39279g;
    @a
    @c(alternate = {"SortOn"}, value = "sortOn")

    /* renamed from: h  reason: collision with root package name */
    public String f39280h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39274b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
