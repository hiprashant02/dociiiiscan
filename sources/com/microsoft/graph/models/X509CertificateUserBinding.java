package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class X509CertificateUserBinding implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39355a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39356b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Priority"}, value = "priority")

    /* renamed from: c  reason: collision with root package name */
    public Integer f39357c;
    @a
    @c(alternate = {"UserProperty"}, value = "userProperty")

    /* renamed from: d  reason: collision with root package name */
    public String f39358d;
    @a
    @c(alternate = {"X509CertificateField"}, value = "x509CertificateField")

    /* renamed from: e  reason: collision with root package name */
    public String f39359e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39356b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
