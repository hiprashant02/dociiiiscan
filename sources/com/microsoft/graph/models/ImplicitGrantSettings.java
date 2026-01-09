package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ImplicitGrantSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34021a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34022b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"EnableAccessTokenIssuance"}, value = "enableAccessTokenIssuance")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34023c;
    @a
    @c(alternate = {"EnableIdTokenIssuance"}, value = "enableIdTokenIssuance")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34024d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34022b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
