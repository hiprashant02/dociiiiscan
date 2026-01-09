package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PasswordProfile implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35560a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35561b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ForceChangePasswordNextSignIn"}, value = "forceChangePasswordNextSignIn")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f35562c;
    @a
    @c(alternate = {"ForceChangePasswordNextSignInWithMfa"}, value = "forceChangePasswordNextSignInWithMfa")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f35563d;
    @a
    @c(alternate = {"Password"}, value = "password")

    /* renamed from: e  reason: collision with root package name */
    public String f35564e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35561b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
