package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ProxiedDomain implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36232a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36233b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IpAddressOrFQDN"}, value = "ipAddressOrFQDN")

    /* renamed from: c  reason: collision with root package name */
    public String f36234c;
    @a
    @c(alternate = {"Proxy"}, value = "proxy")

    /* renamed from: d  reason: collision with root package name */
    public String f36235d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36233b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
