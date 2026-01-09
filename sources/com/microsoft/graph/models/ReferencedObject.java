package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ReferencedObject implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36326a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36327b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ReferencedObjectName"}, value = "referencedObjectName")

    /* renamed from: c  reason: collision with root package name */
    public String f36328c;
    @a
    @c(alternate = {"ReferencedProperty"}, value = "referencedProperty")

    /* renamed from: d  reason: collision with root package name */
    public String f36329d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36327b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
