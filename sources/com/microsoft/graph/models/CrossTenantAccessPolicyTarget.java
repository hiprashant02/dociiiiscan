package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CrossTenantAccessPolicyTarget implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32636a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32637b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Target"}, value = "target")

    /* renamed from: c  reason: collision with root package name */
    public String f32638c;
    @a
    @c(alternate = {"TargetType"}, value = "targetType")

    /* renamed from: d  reason: collision with root package name */
    public CrossTenantAccessPolicyTargetType f32639d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32637b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
