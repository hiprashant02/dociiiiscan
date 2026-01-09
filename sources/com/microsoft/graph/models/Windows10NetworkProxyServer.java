package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Windows10NetworkProxyServer implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38802a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38803b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Address"}, value = "address")

    /* renamed from: c  reason: collision with root package name */
    public String f38804c;
    @a
    @c(alternate = {"Exceptions"}, value = "exceptions")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f38805d;
    @a
    @c(alternate = {"UseForLocalAddresses"}, value = "useForLocalAddresses")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f38806e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38803b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
