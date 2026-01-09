package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ActivitySettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30474a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30475b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"UrlToItemResolvers"}, value = "urlToItemResolvers")

    /* renamed from: c  reason: collision with root package name */
    public List<UrlToItemResolverBase> f30476c;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30475b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
