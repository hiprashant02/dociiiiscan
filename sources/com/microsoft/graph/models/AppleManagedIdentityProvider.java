package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppleManagedIdentityProvider extends IdentityProviderBase {
    @a
    @c(alternate = {"CertificateData"}, value = "certificateData")

    /* renamed from: e  reason: collision with root package name */
    public String f31344e;
    @a
    @c(alternate = {"DeveloperId"}, value = "developerId")

    /* renamed from: f  reason: collision with root package name */
    public String f31345f;
    @a
    @c(alternate = {"KeyId"}, value = "keyId")

    /* renamed from: g  reason: collision with root package name */
    public String f31346g;
    @a
    @c(alternate = {"ServiceId"}, value = "serviceId")

    /* renamed from: h  reason: collision with root package name */
    public String f31347h;

    @Override // com.microsoft.graph.models.IdentityProviderBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
