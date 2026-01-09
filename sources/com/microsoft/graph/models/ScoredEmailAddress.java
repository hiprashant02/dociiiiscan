package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ScoredEmailAddress implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36686a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36687b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Address"}, value = "address")

    /* renamed from: c  reason: collision with root package name */
    public String f36688c;
    @a
    @c(alternate = {"ItemId"}, value = "itemId")

    /* renamed from: d  reason: collision with root package name */
    public String f36689d;
    @a
    @c(alternate = {"RelevanceScore"}, value = "relevanceScore")

    /* renamed from: e  reason: collision with root package name */
    public Double f36690e;
    @a
    @c(alternate = {"SelectionLikelihood"}, value = "selectionLikelihood")

    /* renamed from: f  reason: collision with root package name */
    public SelectionLikelihoodInfo f36691f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36687b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
