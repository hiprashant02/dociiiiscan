package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttackSimulationUser implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31497a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31498b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: c  reason: collision with root package name */
    public String f31499c;
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: d  reason: collision with root package name */
    public String f31500d;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: e  reason: collision with root package name */
    public String f31501e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31498b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
