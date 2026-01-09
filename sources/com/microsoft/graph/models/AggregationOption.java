package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AggregationOption implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31090a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31091b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BucketDefinition"}, value = "bucketDefinition")

    /* renamed from: c  reason: collision with root package name */
    public BucketAggregationDefinition f31092c;
    @a
    @c(alternate = {"Field"}, value = "field")

    /* renamed from: d  reason: collision with root package name */
    public String f31093d;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: e  reason: collision with root package name */
    public Integer f31094e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31091b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
