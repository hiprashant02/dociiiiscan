package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AssignedLicense implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31428a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31429b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisabledPlans"}, value = "disabledPlans")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<UUID> f31430c;
    @a
    @c(alternate = {"SkuId"}, value = "skuId")

    /* renamed from: d  reason: collision with root package name */
    public UUID f31431d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31429b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
