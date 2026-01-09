package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AlternativeSecurityId implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31184a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31185b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IdentityProvider"}, value = "identityProvider")

    /* renamed from: c  reason: collision with root package name */
    public String f31186c;
    @a
    @c(alternate = {"Key"}, value = b9.h.W)

    /* renamed from: d  reason: collision with root package name */
    public byte[] f31187d;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: e  reason: collision with root package name */
    public Integer f31188e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31185b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
