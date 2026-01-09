package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CvssSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39474a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39475b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Score"}, value = "score")

    /* renamed from: c  reason: collision with root package name */
    public Double f39476c;
    @a
    @c(alternate = {"Severity"}, value = "severity")

    /* renamed from: d  reason: collision with root package name */
    public VulnerabilitySeverity f39477d;
    @a
    @c(alternate = {"VectorString"}, value = "vectorString")

    /* renamed from: e  reason: collision with root package name */
    public String f39478e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39475b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
