package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrintCertificateSigningRequest implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35895a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35896b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Content"}, value = "content")

    /* renamed from: c  reason: collision with root package name */
    public String f35897c;
    @a
    @c(alternate = {"TransportKey"}, value = "transportKey")

    /* renamed from: d  reason: collision with root package name */
    public String f35898d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35896b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
