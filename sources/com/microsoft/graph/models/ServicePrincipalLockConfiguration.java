package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServicePrincipalLockConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36905a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36906b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllProperties"}, value = "allProperties")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f36907c;
    @a
    @c(alternate = {"CredentialsWithUsageSign"}, value = "credentialsWithUsageSign")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f36908d;
    @a
    @c(alternate = {"CredentialsWithUsageVerify"}, value = "credentialsWithUsageVerify")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f36909e;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f36910f;
    @a
    @c(alternate = {"TokenEncryptionKeyId"}, value = "tokenEncryptionKeyId")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f36911g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36906b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
