package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Image implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34011a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34012b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Height"}, value = "height")

    /* renamed from: c  reason: collision with root package name */
    public Integer f34013c;
    @a
    @c(alternate = {"Width"}, value = "width")

    /* renamed from: d  reason: collision with root package name */
    public Integer f34014d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34012b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
