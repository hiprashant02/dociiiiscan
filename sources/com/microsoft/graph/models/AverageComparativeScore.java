package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AverageComparativeScore implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31726a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31727b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AverageScore"}, value = "averageScore")

    /* renamed from: c  reason: collision with root package name */
    public Double f31728c;
    @a
    @c(alternate = {"Basis"}, value = "basis")

    /* renamed from: d  reason: collision with root package name */
    public String f31729d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31727b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
