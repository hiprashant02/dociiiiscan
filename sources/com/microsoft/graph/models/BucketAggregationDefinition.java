package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BucketAggregationDefinition implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31958a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31959b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsDescending"}, value = "isDescending")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f31960c;
    @a
    @c(alternate = {"MinimumCount"}, value = "minimumCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f31961d;
    @a
    @c(alternate = {"PrefixFilter"}, value = "prefixFilter")

    /* renamed from: e  reason: collision with root package name */
    public String f31962e;
    @a
    @c(alternate = {"Ranges"}, value = "ranges")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<BucketAggregationRange> f31963f;
    @a
    @c(alternate = {"SortBy"}, value = "sortBy")

    /* renamed from: g  reason: collision with root package name */
    public BucketAggregationSortProperty f31964g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31959b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
