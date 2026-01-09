package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CalculatedColumn implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31974a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31975b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Format"}, value = "format")

    /* renamed from: c  reason: collision with root package name */
    public String f31976c;
    @a
    @c(alternate = {"Formula"}, value = "formula")

    /* renamed from: d  reason: collision with root package name */
    public String f31977d;
    @a
    @c(alternate = {"OutputType"}, value = "outputType")

    /* renamed from: e  reason: collision with root package name */
    public String f31978e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31975b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
