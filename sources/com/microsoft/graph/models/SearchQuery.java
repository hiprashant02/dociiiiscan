package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SearchQuery implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36725a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36726b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"QueryString"}, value = "queryString")

    /* renamed from: c  reason: collision with root package name */
    public String f36727c;
    @a
    @c(alternate = {"QueryTemplate"}, value = "queryTemplate")

    /* renamed from: d  reason: collision with root package name */
    public String f36728d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36726b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
