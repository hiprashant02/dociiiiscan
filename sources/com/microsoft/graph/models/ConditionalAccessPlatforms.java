package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessPlatforms implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32419a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32420b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExcludePlatforms"}, value = "excludePlatforms")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<ConditionalAccessDevicePlatform> f32421c;
    @a
    @c(alternate = {"IncludePlatforms"}, value = "includePlatforms")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<ConditionalAccessDevicePlatform> f32422d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32420b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
