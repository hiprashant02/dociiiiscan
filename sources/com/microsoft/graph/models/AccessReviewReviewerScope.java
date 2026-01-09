package com.microsoft.graph.models;

import com.google.android.gms.actions.SearchIntents;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewReviewerScope implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30996a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30997b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Query"}, value = SearchIntents.EXTRA_QUERY)

    /* renamed from: c  reason: collision with root package name */
    public String f30998c;
    @a
    @c(alternate = {"QueryRoot"}, value = "queryRoot")

    /* renamed from: d  reason: collision with root package name */
    public String f30999d;
    @a
    @c(alternate = {"QueryType"}, value = "queryType")

    /* renamed from: e  reason: collision with root package name */
    public String f31000e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30997b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
