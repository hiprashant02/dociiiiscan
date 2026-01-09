package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class NumberColumn implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35188a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35189b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DecimalPlaces"}, value = "decimalPlaces")

    /* renamed from: c  reason: collision with root package name */
    public String f35190c;
    @a
    @c(alternate = {"DisplayAs"}, value = "displayAs")

    /* renamed from: d  reason: collision with root package name */
    public String f35191d;
    @a
    @c(alternate = {"Maximum"}, value = "maximum")

    /* renamed from: e  reason: collision with root package name */
    public Double f35192e;
    @a
    @c(alternate = {"Minimum"}, value = "minimum")

    /* renamed from: f  reason: collision with root package name */
    public Double f35193f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35189b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
