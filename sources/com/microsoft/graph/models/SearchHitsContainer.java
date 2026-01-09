package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SearchHitsContainer implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36719a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36720b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Aggregations"}, value = "aggregations")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<SearchAggregation> f36721c;
    @a
    @c(alternate = {"Hits"}, value = "hits")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<SearchHit> f36722d;
    @a
    @c(alternate = {"MoreResultsAvailable"}, value = "moreResultsAvailable")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f36723e;
    @a
    @c(alternate = {"Total"}, value = b9.h.f23630l)

    /* renamed from: f  reason: collision with root package name */
    public Integer f36724f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36720b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
