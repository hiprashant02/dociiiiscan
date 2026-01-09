package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CrossTenantAccessPolicyTargetConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32640a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32641b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AccessType"}, value = "accessType")

    /* renamed from: c  reason: collision with root package name */
    public CrossTenantAccessPolicyTargetConfigurationAccessType f32642c;
    @a
    @c(alternate = {"Targets"}, value = "targets")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<CrossTenantAccessPolicyTarget> f32643d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32641b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
