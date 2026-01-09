package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppIdentity implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31298a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31299b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: c  reason: collision with root package name */
    public String f31300c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f31301d;
    @a
    @c(alternate = {"ServicePrincipalId"}, value = "servicePrincipalId")

    /* renamed from: e  reason: collision with root package name */
    public String f31302e;
    @a
    @c(alternate = {"ServicePrincipalName"}, value = "servicePrincipalName")

    /* renamed from: f  reason: collision with root package name */
    public String f31303f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31299b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
