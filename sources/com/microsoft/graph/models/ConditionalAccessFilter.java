package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessFilter implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32400a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32401b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Mode"}, value = b9.a.f23519t)

    /* renamed from: c  reason: collision with root package name */
    public FilterMode f32402c;
    @a
    @c(alternate = {"Rule"}, value = "rule")

    /* renamed from: d  reason: collision with root package name */
    public String f32403d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32401b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
