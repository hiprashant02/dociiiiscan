package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SearchResponse implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36746a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36747b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"HitsContainers"}, value = "hitsContainers")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<SearchHitsContainer> f36748c;
    @a
    @c(alternate = {"QueryAlterationResponse"}, value = "queryAlterationResponse")

    /* renamed from: d  reason: collision with root package name */
    public AlterationResponse f36749d;
    @a
    @c(alternate = {"ResultTemplates"}, value = "resultTemplates")

    /* renamed from: e  reason: collision with root package name */
    public ResultTemplateDictionary f36750e;
    @a
    @c(alternate = {"SearchTerms"}, value = "searchTerms")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f36751f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36747b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
