package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HuntingQueryResults implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39708a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39709b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Results"}, value = "results")

    /* renamed from: c  reason: collision with root package name */
    public List<HuntingRowResult> f39710c;
    @a
    @c(alternate = {"Schema"}, value = "schema")

    /* renamed from: d  reason: collision with root package name */
    public List<SinglePropertySchema> f39711d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39709b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
