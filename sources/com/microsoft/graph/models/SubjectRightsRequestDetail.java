package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SubjectRightsRequestDetail implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37329a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37330b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExcludedItemCount"}, value = "excludedItemCount")

    /* renamed from: c  reason: collision with root package name */
    public Long f37331c;
    @a
    @c(alternate = {"InsightCounts"}, value = "insightCounts")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<KeyValuePair> f37332d;
    @a
    @c(alternate = {"ItemCount"}, value = "itemCount")

    /* renamed from: e  reason: collision with root package name */
    public Long f37333e;
    @a
    @c(alternate = {"ItemNeedReview"}, value = "itemNeedReview")

    /* renamed from: f  reason: collision with root package name */
    public Long f37334f;
    @a
    @c(alternate = {"ProductItemCounts"}, value = "productItemCounts")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<KeyValuePair> f37335g;
    @a
    @c(alternate = {"SignedOffItemCount"}, value = "signedOffItemCount")

    /* renamed from: h  reason: collision with root package name */
    public Long f37336h;
    @a
    @c(alternate = {"TotalItemSize"}, value = "totalItemSize")

    /* renamed from: i  reason: collision with root package name */
    public Long f37337i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37330b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
