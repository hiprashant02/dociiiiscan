package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FileHash implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39592a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39593b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Algorithm"}, value = "algorithm")

    /* renamed from: c  reason: collision with root package name */
    public FileHashAlgorithm f39594c;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: d  reason: collision with root package name */
    public String f39595d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39593b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
