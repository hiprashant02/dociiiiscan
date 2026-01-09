package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PreAuthorizedApplication implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35872a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35873b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: c  reason: collision with root package name */
    public String f35874c;
    @a
    @c(alternate = {"DelegatedPermissionIds"}, value = "delegatedPermissionIds")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f35875d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35873b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
