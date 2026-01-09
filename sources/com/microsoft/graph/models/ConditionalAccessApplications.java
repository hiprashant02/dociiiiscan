package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessApplications implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32369a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32370b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ApplicationFilter"}, value = "applicationFilter")

    /* renamed from: c  reason: collision with root package name */
    public ConditionalAccessFilter f32371c;
    @a
    @c(alternate = {"ExcludeApplications"}, value = "excludeApplications")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f32372d;
    @a
    @c(alternate = {"IncludeApplications"}, value = "includeApplications")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f32373e;
    @a
    @c(alternate = {"IncludeAuthenticationContextClassReferences"}, value = "includeAuthenticationContextClassReferences")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f32374f;
    @a
    @c(alternate = {"IncludeUserActions"}, value = "includeUserActions")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<String> f32375g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32370b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
