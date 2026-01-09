package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ExternalItemContent implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30513a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30514b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: c  reason: collision with root package name */
    public ExternalItemContentType f30515c;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: d  reason: collision with root package name */
    public String f30516d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30514b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
