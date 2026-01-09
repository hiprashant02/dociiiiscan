package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UrlMatchInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30543a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30544b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BaseUrls"}, value = "baseUrls")

    /* renamed from: c  reason: collision with root package name */
    public List<String> f30545c;
    @a
    @c(alternate = {"UrlPattern"}, value = "urlPattern")

    /* renamed from: d  reason: collision with root package name */
    public String f30546d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30544b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
