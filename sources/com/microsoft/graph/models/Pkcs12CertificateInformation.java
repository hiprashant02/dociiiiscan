package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Pkcs12CertificateInformation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35714a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35715b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsActive"}, value = "isActive")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f35716c;
    @a
    @c(alternate = {"NotAfter"}, value = "notAfter")

    /* renamed from: d  reason: collision with root package name */
    public Long f35717d;
    @a
    @c(alternate = {"NotBefore"}, value = "notBefore")

    /* renamed from: e  reason: collision with root package name */
    public Long f35718e;
    @a
    @c(alternate = {"Thumbprint"}, value = "thumbprint")

    /* renamed from: f  reason: collision with root package name */
    public String f35719f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35715b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
