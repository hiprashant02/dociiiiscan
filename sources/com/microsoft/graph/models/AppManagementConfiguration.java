package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppManagementConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31319a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31320b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"KeyCredentials"}, value = "keyCredentials")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<KeyCredentialConfiguration> f31321c;
    @a
    @c(alternate = {"PasswordCredentials"}, value = "passwordCredentials")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<PasswordCredentialConfiguration> f31322d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31320b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
