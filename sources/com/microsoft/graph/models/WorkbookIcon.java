package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookIcon implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39193a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39194b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Index"}, value = "index")

    /* renamed from: c  reason: collision with root package name */
    public Integer f39195c;
    @a
    @c(alternate = {"Set"}, value = "set")

    /* renamed from: d  reason: collision with root package name */
    public String f39196d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39194b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
