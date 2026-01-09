package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ApplicationServicePrincipal implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31378a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31379b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Application"}, value = "application")

    /* renamed from: c  reason: collision with root package name */
    public Application f31380c;
    @a
    @c(alternate = {"ServicePrincipal"}, value = "servicePrincipal")

    /* renamed from: d  reason: collision with root package name */
    public ServicePrincipal f31381d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31379b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
