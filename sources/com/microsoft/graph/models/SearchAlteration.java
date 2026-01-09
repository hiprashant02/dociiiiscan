package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SearchAlteration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36696a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36697b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AlteredHighlightedQueryString"}, value = "alteredHighlightedQueryString")

    /* renamed from: c  reason: collision with root package name */
    public String f36698c;
    @a
    @c(alternate = {"AlteredQueryString"}, value = "alteredQueryString")

    /* renamed from: d  reason: collision with root package name */
    public String f36699d;
    @a
    @c(alternate = {"AlteredQueryTokens"}, value = "alteredQueryTokens")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AlteredQueryToken> f36700e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36697b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
