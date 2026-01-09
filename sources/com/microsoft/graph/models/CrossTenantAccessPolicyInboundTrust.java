package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CrossTenantAccessPolicyInboundTrust implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32631a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32632b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsCompliantDeviceAccepted"}, value = "isCompliantDeviceAccepted")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f32633c;
    @a
    @c(alternate = {"IsHybridAzureADJoinedDeviceAccepted"}, value = "isHybridAzureADJoinedDeviceAccepted")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f32634d;
    @a
    @c(alternate = {"IsMfaAccepted"}, value = "isMfaAccepted")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f32635e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32632b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
