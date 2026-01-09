package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfiguration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CertificateAuthority implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32079a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32080b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Certificate"}, value = "certificate")

    /* renamed from: c  reason: collision with root package name */
    public byte[] f32081c;
    @a
    @c(alternate = {"CertificateRevocationListUrl"}, value = "certificateRevocationListUrl")

    /* renamed from: d  reason: collision with root package name */
    public String f32082d;
    @a
    @c(alternate = {"DeltaCertificateRevocationListUrl"}, value = "deltaCertificateRevocationListUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f32083e;
    @a
    @c(alternate = {"IsRootAuthority"}, value = "isRootAuthority")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f32084f;
    @a
    @c(alternate = {"Issuer"}, value = OpenIdProviderConfiguration.SerializedNames.ISSUER)

    /* renamed from: g  reason: collision with root package name */
    public String f32085g;
    @a
    @c(alternate = {"IssuerSki"}, value = "issuerSki")

    /* renamed from: h  reason: collision with root package name */
    public String f32086h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32080b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
