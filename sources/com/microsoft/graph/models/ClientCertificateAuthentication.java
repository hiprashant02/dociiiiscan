package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ClientCertificateAuthentication extends ApiAuthenticationConfigurationBase {
    @a
    @c(alternate = {"CertificateList"}, value = "certificateList")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<Pkcs12CertificateInformation> f32270c;

    @Override // com.microsoft.graph.models.ApiAuthenticationConfigurationBase, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
