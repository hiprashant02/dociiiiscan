package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CloudAppSecurityState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32272a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32273b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DestinationServiceIp"}, value = "destinationServiceIp")

    /* renamed from: c  reason: collision with root package name */
    public String f32274c;
    @a
    @c(alternate = {"DestinationServiceName"}, value = "destinationServiceName")

    /* renamed from: d  reason: collision with root package name */
    public String f32275d;
    @a
    @c(alternate = {"RiskScore"}, value = "riskScore")

    /* renamed from: e  reason: collision with root package name */
    public String f32276e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32273b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
