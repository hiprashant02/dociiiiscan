package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class X509CertificateAuthenticationModeConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39346a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39347b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Rules"}, value = "rules")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<X509CertificateRule> f39348c;
    @a
    @c(alternate = {"X509CertificateAuthenticationDefaultMode"}, value = "x509CertificateAuthenticationDefaultMode")

    /* renamed from: d  reason: collision with root package name */
    public X509CertificateAuthenticationMode f39349d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39347b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
