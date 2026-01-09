package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ProvisionedPlan implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36192a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36193b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CapabilityStatus"}, value = "capabilityStatus")

    /* renamed from: c  reason: collision with root package name */
    public String f36194c;
    @a
    @c(alternate = {"ProvisioningStatus"}, value = "provisioningStatus")

    /* renamed from: d  reason: collision with root package name */
    public String f36195d;
    @a
    @c(alternate = {"Service"}, value = "service")

    /* renamed from: e  reason: collision with root package name */
    public String f36196e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36193b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
