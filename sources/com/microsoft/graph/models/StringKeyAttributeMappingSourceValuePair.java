package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class StringKeyAttributeMappingSourceValuePair implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37288a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37289b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Key"}, value = b9.h.W)

    /* renamed from: c  reason: collision with root package name */
    public String f37290c;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: d  reason: collision with root package name */
    public AttributeMappingSource f37291d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37289b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
