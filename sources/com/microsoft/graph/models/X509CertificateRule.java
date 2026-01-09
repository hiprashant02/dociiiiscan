package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class X509CertificateRule implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39350a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39351b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Identifier"}, value = "identifier")

    /* renamed from: c  reason: collision with root package name */
    public String f39352c;
    @a
    @c(alternate = {"X509CertificateAuthenticationMode"}, value = "x509CertificateAuthenticationMode")

    /* renamed from: d  reason: collision with root package name */
    public X509CertificateAuthenticationMode f39353d;
    @a
    @c(alternate = {"X509CertificateRuleType"}, value = "x509CertificateRuleType")

    /* renamed from: e  reason: collision with root package name */
    public X509CertificateRuleType f39354e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39351b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
